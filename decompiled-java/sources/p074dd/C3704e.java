package p074dd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import p089e.BackEventCompat;
import p163h4.C6094b;
import p217jc.C6835d;
import p245kc.C7098a;

/* JADX INFO: renamed from: dd.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3704e extends AbstractC3700a<View> {

    /* JADX INFO: renamed from: g */
    public final float f15805g;

    /* JADX INFO: renamed from: h */
    public final float f15806h;

    /* JADX INFO: renamed from: dd.e$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3704e.this.f15793b.setTranslationY(0.0f);
            C3704e.this.m19243k(0.0f);
        }
    }

    public C3704e(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f15805g = resources.getDimension(C6835d.f26386h);
        this.f15806h = resources.getDimension(C6835d.f26388i);
    }

    /* JADX INFO: renamed from: f */
    public void m19238f() {
        if (super.m19226b() == null) {
            return;
        }
        Animator animatorM19239g = m19239g();
        animatorM19239g.setDuration(this.f15796e);
        animatorM19239g.start();
    }

    /* JADX INFO: renamed from: g */
    public final Animator m19239g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f15793b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f15793b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v8 = this.f15793b;
        if (v8 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v8;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C6094b());
        return animatorSet;
    }

    /* JADX INFO: renamed from: h */
    public void m19240h(@NonNull BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f15793b, (Property<V, Float>) View.TRANSLATION_Y, this.f15793b.getHeight() * this.f15793b.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new C6094b());
        objectAnimatorOfFloat.setDuration(C7098a.m29607c(this.f15794c, this.f15795d, backEventCompat.getProgress()));
        objectAnimatorOfFloat.addListener(new a());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: i */
    public void m19241i(@NonNull BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        Animator animatorM19239g = m19239g();
        animatorM19239g.setDuration(C7098a.m29607c(this.f15794c, this.f15795d, backEventCompat.getProgress()));
        if (animatorListener != null) {
            animatorM19239g.addListener(animatorListener);
        }
        animatorM19239g.start();
    }

    /* JADX INFO: renamed from: j */
    public void m19242j(@NonNull BackEventCompat backEventCompat) {
        super.m19228d(backEventCompat);
    }

    /* JADX INFO: renamed from: k */
    public void m19243k(float f10) {
        float fM19225a = m19225a(f10);
        float width = this.f15793b.getWidth();
        float height = this.f15793b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f11 = this.f15805g / width;
        float f12 = this.f15806h / height;
        float fM29605a = 1.0f - C7098a.m29605a(0.0f, f11, fM19225a);
        float fM29605a2 = 1.0f - C7098a.m29605a(0.0f, f12, fM19225a);
        this.f15793b.setScaleX(fM29605a);
        this.f15793b.setPivotY(height);
        this.f15793b.setScaleY(fM29605a2);
        V v8 = this.f15793b;
        if (v8 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v8;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM29605a2 != 0.0f ? fM29605a / fM29605a2 : 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m19244l(@NonNull BackEventCompat backEventCompat) {
        if (super.m19229e(backEventCompat) == null) {
            return;
        }
        m19243k(backEventCompat.getProgress());
    }
}
