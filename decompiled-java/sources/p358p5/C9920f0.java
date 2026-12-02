package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C9920f0 {
    /* JADX INFO: renamed from: a */
    public static Animator m39626a(@NonNull View view, @NonNull C9916d0 c9916d0, int i10, int i11, float f10, float f11, float f12, float f13, TimeInterpolator timeInterpolator, @NonNull AbstractC9941q abstractC9941q) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) c9916d0.f37290b.getTag(C9931l.f37344f);
        if (iArr != null) {
            f10 = (iArr[0] - i10) + translationX;
            f11 = (iArr[1] - i11) + translationY;
        }
        view.setTranslationX(f10);
        view.setTranslationY(f11);
        if (f10 == f12 && f11 == f13) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f12), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f11, f13));
        a aVar = new a(view, c9916d0.f37290b, translationX, translationY);
        abstractC9941q.mo39587c(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: p5.f0$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final View f37301a;

        /* JADX INFO: renamed from: b */
        public final View f37302b;

        /* JADX INFO: renamed from: c */
        public int[] f37303c;

        /* JADX INFO: renamed from: d */
        public float f37304d;

        /* JADX INFO: renamed from: e */
        public float f37305e;

        /* JADX INFO: renamed from: f */
        public final float f37306f;

        /* JADX INFO: renamed from: g */
        public final float f37307g;

        /* JADX INFO: renamed from: h */
        public boolean f37308h;

        public a(View view, View view2, float f10, float f11) {
            this.f37302b = view;
            this.f37301a = view2;
            this.f37306f = f10;
            this.f37307g = f11;
            int[] iArr = (int[]) view2.getTag(C9931l.f37344f);
            this.f37303c = iArr;
            if (iArr != null) {
                view2.setTag(C9931l.f37344f, null);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m39627a() {
            if (this.f37303c == null) {
                this.f37303c = new int[2];
            }
            this.f37302b.getLocationOnScreen(this.f37303c);
            this.f37301a.setTag(C9931l.f37344f, this.f37303c);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            mo39628g(abstractC9941q, false);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            m39627a();
            this.f37304d = this.f37302b.getTranslationX();
            this.f37305e = this.f37302b.getTranslationY();
            this.f37302b.setTranslationX(this.f37306f);
            this.f37302b.setTranslationY(this.f37307g);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: g */
        public void mo39628g(@NonNull AbstractC9941q abstractC9941q, boolean z10) {
            if (this.f37308h) {
                return;
            }
            this.f37301a.setTag(C9931l.f37344f, null);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            this.f37302b.setTranslationX(this.f37304d);
            this.f37302b.setTranslationY(this.f37305e);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            this.f37308h = true;
            this.f37302b.setTranslationX(this.f37306f);
            this.f37302b.setTranslationY(this.f37307g);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f37308h = true;
            this.f37302b.setTranslationX(this.f37306f);
            this.f37302b.setTranslationY(this.f37307g);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            this.f37302b.setTranslationX(this.f37306f);
            this.f37302b.setTranslationY(this.f37307g);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator) {
            onAnimationEnd(animator, false);
        }
    }
}
