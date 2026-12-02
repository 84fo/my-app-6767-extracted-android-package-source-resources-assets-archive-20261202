package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: androidx.core.view.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0363b0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    private final View f2047a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f2048b;

    /* JADX INFO: renamed from: c */
    private final Runnable f2049c;

    public ViewTreeObserverOnPreDrawListenerC0363b0(View view, Runnable runnable) {
        this.f2047a = view;
        this.f2048b = view.getViewTreeObserver();
        this.f2049c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC0363b0 m2057a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC0363b0 viewTreeObserverOnPreDrawListenerC0363b0 = new ViewTreeObserverOnPreDrawListenerC0363b0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0363b0);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0363b0);
        return viewTreeObserverOnPreDrawListenerC0363b0;
    }

    /* JADX INFO: renamed from: b */
    public void m2058b() {
        if (this.f2048b.isAlive()) {
            this.f2048b.removeOnPreDrawListener(this);
        } else {
            this.f2047a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f2047a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m2058b();
        this.f2049c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f2048b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m2058b();
    }
}
