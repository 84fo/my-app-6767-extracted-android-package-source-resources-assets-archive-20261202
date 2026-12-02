package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.C2730a;
import p074dd.C3707h;
import p217jc.C6833b;
import p217jc.C6836e;
import p217jc.C6840i;
import p245kc.C7098a;

/* JADX INFO: renamed from: md.f */
/* JADX INFO: loaded from: classes2.dex */
public class C8024f extends AbstractC8036r {

    /* JADX INFO: renamed from: e */
    public final int f30092e;

    /* JADX INFO: renamed from: f */
    public final int f30093f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TimeInterpolator f30094g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TimeInterpolator f30095h;

    /* JADX INFO: renamed from: i */
    public EditText f30096i;

    /* JADX INFO: renamed from: j */
    public final View.OnClickListener f30097j;

    /* JADX INFO: renamed from: k */
    public final View.OnFocusChangeListener f30098k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f30099l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f30100m;

    /* JADX INFO: renamed from: md.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C8024f.this.f30129b.m13574a0(true);
        }
    }

    /* JADX INFO: renamed from: md.f$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C8024f.this.f30129b.m13574a0(false);
        }
    }

    public C8024f(@NonNull C2730a c2730a) {
        super(c2730a);
        this.f30097j = new View.OnClickListener() { // from class: md.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8024f.m32653v(this.f30087a, view);
            }
        };
        this.f30098k = new View.OnFocusChangeListener() { // from class: md.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C8024f c8024f = this.f30088a;
                c8024f.m32658A(c8024f.m32662E());
            }
        };
        this.f30092e = C3707h.m19257f(c2730a.getContext(), C6833b.f26286L, 100);
        this.f30093f = C3707h.m19257f(c2730a.getContext(), C6833b.f26286L, 150);
        this.f30094g = C3707h.m19258g(c2730a.getContext(), C6833b.f26291Q, C7098a.f27837a);
        this.f30095h = C3707h.m19258g(c2730a.getContext(), C6833b.f26290P, C7098a.f27840d);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m32653v(C8024f c8024f, View view) {
        EditText editText = c8024f.f30096i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c8024f.m32708r();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m32655x(C8024f c8024f, ValueAnimator valueAnimator) {
        c8024f.getClass();
        c8024f.f30131d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m32656y(C8024f c8024f, ValueAnimator valueAnimator) {
        c8024f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c8024f.f30131d.setScaleX(fFloatValue);
        c8024f.f30131d.setScaleY(fFloatValue);
    }

    /* JADX INFO: renamed from: A */
    public final void m32658A(boolean z10) {
        boolean z11 = this.f30129b.m13553F() == z10;
        if (z10 && !this.f30099l.isRunning()) {
            this.f30100m.cancel();
            this.f30099l.start();
            if (z11) {
                this.f30099l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f30099l.cancel();
        this.f30100m.start();
        if (z11) {
            this.f30100m.end();
        }
    }

    /* JADX INFO: renamed from: B */
    public final ValueAnimator m32659B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f30094g);
        valueAnimatorOfFloat.setDuration(this.f30092e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C8024f.m32655x(this.f30089a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: C */
    public final ValueAnimator m32660C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f30095h);
        valueAnimatorOfFloat.setDuration(this.f30093f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C8024f.m32656y(this.f30091a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    public final void m32661D() {
        ValueAnimator valueAnimatorM32660C = m32660C();
        ValueAnimator valueAnimatorM32659B = m32659B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f30099l = animatorSet;
        animatorSet.playTogether(valueAnimatorM32660C, valueAnimatorM32659B);
        this.f30099l.addListener(new a());
        ValueAnimator valueAnimatorM32659B2 = m32659B(1.0f, 0.0f);
        this.f30100m = valueAnimatorM32659B2;
        valueAnimatorM32659B2.addListener(new b());
    }

    /* JADX INFO: renamed from: E */
    public final boolean m32662E() {
        EditText editText = this.f30096i;
        if (editText != null) {
            return (editText.hasFocus() || this.f30131d.hasFocus()) && this.f30096i.getText().length() > 0;
        }
        return false;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: a */
    public void mo32663a(@NonNull Editable editable) {
        if (this.f30129b.m13612w() != null) {
            return;
        }
        m32658A(m32662E());
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: c */
    public int mo32664c() {
        return C6840i.f26502e;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: d */
    public int mo32665d() {
        return C6836e.f26421l;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo32666e() {
        return this.f30098k;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo32667f() {
        return this.f30097j;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo32668g() {
        return this.f30098k;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: n */
    public void mo32669n(EditText editText) {
        this.f30096i = editText;
        this.f30128a.setEndIconVisible(m32662E());
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: q */
    public void mo32670q(boolean z10) {
        if (this.f30129b.m13612w() == null) {
            return;
        }
        m32658A(z10);
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: s */
    public void mo32671s() {
        m32661D();
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: u */
    public void mo32672u() {
        EditText editText = this.f30096i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: md.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30090a.m32658A(true);
                }
            });
        }
    }
}
