package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.e */
/* JADX INFO: loaded from: classes.dex */
public class C9917e extends AbstractC9938o0 {

    /* JADX INFO: renamed from: p5.e$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final View f37292a;

        /* JADX INFO: renamed from: b */
        public boolean f37293b = false;

        public a(View view) {
            this.f37292a = view;
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            this.f37292a.setTag(C9931l.f37343e, Float.valueOf(this.f37292a.getVisibility() == 0 ? C9926i0.m39645b(this.f37292a) : 0.0f));
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            this.f37292a.setTag(C9931l.f37343e, null);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: j */
        public void mo39625j(@NonNull AbstractC9941q abstractC9941q, boolean z10) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C9926i0.m39648e(this.f37292a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f37292a.hasOverlappingRendering() && this.f37292a.getLayerType() == 0) {
                this.f37293b = true;
                this.f37292a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z10) {
            if (this.f37293b) {
                this.f37292a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            C9926i0.m39648e(this.f37292a, 1.0f);
            C9926i0.m39644a(this.f37292a);
        }
    }

    public C9917e(int i10) {
        m39689L0(i10);
    }

    /* JADX INFO: renamed from: N0 */
    public static float m39621N0(C9916d0 c9916d0, float f10) {
        Float f11;
        return (c9916d0 == null || (f11 = (Float) c9916d0.f37289a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // p358p5.AbstractC9938o0
    /* JADX INFO: renamed from: H0 */
    public Animator mo39622H0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1) {
        C9926i0.m39646c(view);
        return m39624M0(view, m39621N0(c9916d0, 0.0f), 1.0f);
    }

    @Override // p358p5.AbstractC9938o0
    /* JADX INFO: renamed from: J0 */
    public Animator mo39623J0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1) {
        C9926i0.m39646c(view);
        Animator animatorM39624M0 = m39624M0(view, m39621N0(c9916d0, 1.0f), 0.0f);
        if (animatorM39624M0 == null) {
            C9926i0.m39648e(view, m39621N0(c9916d1, 1.0f));
        }
        return animatorM39624M0;
    }

    /* JADX INFO: renamed from: M0 */
    public final Animator m39624M0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        C9926i0.m39648e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C9926i0.f37332b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        m39718O().mo39587c(aVar);
        return objectAnimatorOfFloat;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return true;
    }

    @Override // p358p5.AbstractC9938o0, p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        super.mo39548q(c9916d0);
        Float fValueOf = (Float) c9916d0.f37290b.getTag(C9931l.f37343e);
        if (fValueOf == null) {
            fValueOf = c9916d0.f37290b.getVisibility() == 0 ? Float.valueOf(C9926i0.m39645b(c9916d0.f37290b)) : Float.valueOf(0.0f);
        }
        c9916d0.f37289a.put("android:fade:transitionAlpha", fValueOf);
    }

    public C9917e() {
    }
}
