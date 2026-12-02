package p074dd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import p089e.BackEventCompat;
import p163h4.C6094b;
import p217jc.C6835d;
import p245kc.C7098a;

/* JADX INFO: renamed from: dd.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3706g extends AbstractC3700a<View> {

    /* JADX INFO: renamed from: g */
    public final float f15808g;

    /* JADX INFO: renamed from: h */
    public final float f15809h;

    /* JADX INFO: renamed from: i */
    public final float f15810i;

    /* JADX INFO: renamed from: dd.g$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f15811a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f15812b;

        public a(boolean z10, int i10) {
            this.f15811a = z10;
            this.f15812b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3706g.this.f15793b.setTranslationX(0.0f);
            C3706g.this.m19250k(0.0f, this.f15811a, this.f15812b);
        }
    }

    public C3706g(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f15808g = resources.getDimension(C6835d.f26392k);
        this.f15809h = resources.getDimension(C6835d.f26390j);
        this.f15810i = resources.getDimension(C6835d.f26394l);
    }

    /* JADX INFO: renamed from: f */
    public void m19245f() {
        if (super.m19226b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f15793b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f15793b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v8 = this.f15793b;
        if (v8 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v8;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f15796e);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m19246g(int i10, int i11) {
        return (C0389k.m2173b(i10, C0400o0.m2308z(this.f15793b)) & i11) == i11;
    }

    /* JADX INFO: renamed from: h */
    public void m19247h(@NonNull BackEventCompat backEventCompat, int i10, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z10 = backEventCompat.getSwipeEdge() == 0;
        boolean zM19246g = m19246g(i10, 3);
        float width = (this.f15793b.getWidth() * this.f15793b.getScaleX()) + m19248i(zM19246g);
        V v8 = this.f15793b;
        Property property = View.TRANSLATION_X;
        if (zM19246g) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v8, (Property<V, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C6094b());
        objectAnimatorOfFloat.setDuration(C7098a.m29607c(this.f15794c, this.f15795d, backEventCompat.getProgress()));
        objectAnimatorOfFloat.addListener(new a(z10, i10));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: i */
    public final int m19248i(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.f15793b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: j */
    public void m19249j(@NonNull BackEventCompat backEventCompat) {
        super.m19228d(backEventCompat);
    }

    /* JADX INFO: renamed from: k */
    public void m19250k(float f10, boolean z10, int i10) {
        float fM19225a = m19225a(f10);
        boolean zM19246g = m19246g(i10, 3);
        boolean z11 = z10 == zM19246g;
        int width = this.f15793b.getWidth();
        int height = this.f15793b.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.f15808g / f11;
            float f14 = this.f15809h / f11;
            float f15 = this.f15810i / f12;
            V v8 = this.f15793b;
            if (zM19246g) {
                f11 = 0.0f;
            }
            v8.setPivotX(f11);
            if (!z11) {
                f14 = -f13;
            }
            float fM29605a = C7098a.m29605a(0.0f, f14, fM19225a);
            float f16 = fM29605a + 1.0f;
            this.f15793b.setScaleX(f16);
            float fM29605a2 = 1.0f - C7098a.m29605a(0.0f, f15, fM19225a);
            this.f15793b.setScaleY(fM29605a2);
            V v10 = this.f15793b;
            if (v10 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v10;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(zM19246g ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z11 ? 1.0f - fM29605a : 1.0f;
                    float f18 = fM29605a2 != 0.0f ? (f16 / fM29605a2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m19251l(@NonNull BackEventCompat backEventCompat, int i10) {
        if (super.m19229e(backEventCompat) == null) {
            return;
        }
        m19250k(backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0, i10);
    }
}
