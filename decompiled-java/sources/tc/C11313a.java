package tc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: tc.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11313a {

    /* JADX INFO: renamed from: tc.a$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11316d f41691a;

        public a(InterfaceC11316d interfaceC11316d) {
            this.f41691a = interfaceC11316d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f41691a.mo44301b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f41691a.mo44300a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: a */
    public static Animator m44298a(@NonNull InterfaceC11316d interfaceC11316d, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC11316d, (Property<InterfaceC11316d, V>) InterfaceC11316d.c.f41695a, (TypeEvaluator) InterfaceC11316d.b.f41693b, (Object[]) new InterfaceC11316d.e[]{new InterfaceC11316d.e(f10, f11, f12)});
        InterfaceC11316d.e revealInfo = interfaceC11316d.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC11316d, (int) f10, (int) f11, revealInfo.f41699c, f12);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static Animator.AnimatorListener m44299b(@NonNull InterfaceC11316d interfaceC11316d) {
        return new a(interfaceC11316d);
    }
}
