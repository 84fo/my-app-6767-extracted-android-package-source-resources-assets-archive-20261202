package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0420y0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference<View> f2188a;

    /* JADX INFO: renamed from: androidx.core.view.y0$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0422z0 f2189a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f2190b;

        public a(InterfaceC0422z0 interfaceC0422z0, View view) {
            this.f2189a = interfaceC0422z0;
            this.f2190b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2189a.mo1273a(this.f2190b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2189a.mo1274b(this.f2190b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f2189a.mo1275c(this.f2190b);
        }
    }

    public C0420y0(View view) {
        this.f2188a = new WeakReference<>(view);
    }

    /* JADX INFO: renamed from: b */
    public C0420y0 m2468b(float f10) {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m2469c() {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public long m2470d() {
        View view = this.f2188a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public C0420y0 m2471e(long j10) {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C0420y0 m2472f(Interpolator interpolator) {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C0420y0 m2473g(InterfaceC0422z0 interfaceC0422z0) {
        View view = this.f2188a.get();
        if (view != null) {
            m2474h(view, interfaceC0422z0);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m2474h(View view, InterfaceC0422z0 interfaceC0422z0) {
        if (interfaceC0422z0 != null) {
            view.animate().setListener(new a(interfaceC0422z0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: i */
    public C0420y0 m2475i(long j10) {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C0420y0 m2476j(final InterfaceC0364b1 interfaceC0364b1) {
        final View view = this.f2188a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC0364b1 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.x0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC0364b1.mo2059a(view);
                }
            } : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public void m2477k() {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* JADX INFO: renamed from: l */
    public C0420y0 m2478l(float f10) {
        View view = this.f2188a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
