package p169ha;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import gb.C5793d;
import gb.C5852t0;
import java.lang.ref.WeakReference;
import p501v9.C12007m;

/* JADX INFO: renamed from: ha.i */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC6157i implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, InterfaceC6160l {

    /* JADX INFO: renamed from: a */
    public final C6151c f23506a;

    /* JADX INFO: renamed from: b */
    public final C5793d f23507b;

    /* JADX INFO: renamed from: c */
    public WeakReference f23508c;

    /* JADX INFO: renamed from: d */
    public boolean f23509d = false;

    public ViewOnAttachStateChangeListenerC6157i(C6151c c6151c, int i10) {
        this.f23506a = c6151c;
        this.f23507b = new C5793d(i10, null);
    }

    /* JADX INFO: renamed from: b */
    public static ViewOnAttachStateChangeListenerC6157i m26754b(C6151c c6151c, int i10) {
        return new ViewOnAttachStateChangeListenerC6157i(c6151c, i10);
    }

    @Override // p169ha.InterfaceC6160l
    /* JADX INFO: renamed from: a */
    public final void mo26755a(Activity activity) {
        View decorView;
        try {
            decorView = activity.findViewById(R.id.content);
        } catch (IllegalStateException unused) {
            decorView = null;
        }
        if (decorView == null && (decorView = activity.getWindow().getDecorView()) == null) {
            C5852t0.m26055d("PopupManager", "Failed to bind to: ".concat(String.valueOf(activity)));
        } else {
            C5852t0.m26054c("PopupManager", "Binding to: ".concat(String.valueOf(activity)));
            m26759f(decorView);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m26756c() {
        return this.f23507b.m25998a();
    }

    /* JADX INFO: renamed from: d */
    public final IBinder m26757d() {
        return this.f23507b.f22844a;
    }

    /* JADX INFO: renamed from: e */
    public final C5793d m26758e() {
        return this.f23507b;
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: f */
    public final void m26759f(View view) {
        C6151c c6151c = this.f23506a;
        c6151c.m26745j();
        WeakReference weakReference = this.f23508c;
        if (weakReference != null) {
            View decorView = (View) weakReference.get();
            Context context = c6151c.getContext();
            if (decorView == null && (context instanceof Activity)) {
                decorView = ((Activity) context).getWindow().getDecorView();
            }
            if (decorView != null) {
                decorView.removeOnAttachStateChangeListener(this);
                ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
                if (C12007m.m46555b()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
        this.f23508c = null;
        Context context2 = c6151c.getContext();
        if (view == null && (context2 instanceof Activity)) {
            Activity activity = (Activity) context2;
            try {
                view = activity.findViewById(R.id.content);
            } catch (IllegalStateException unused) {
            }
            if (view == null) {
                view = activity.getWindow().getDecorView();
            }
            C5852t0.m26055d("PopupManager", "You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments");
        }
        if (view == null) {
            C5852t0.m26057f("PopupManager", "No content view usable to display popups. Popups will not be displayed in response to this client's calls. Use setViewForPopups() to set your content view.");
            return;
        }
        m26761h(view);
        this.f23508c = new WeakReference(view);
        view.addOnAttachStateChangeListener(this);
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    /* JADX INFO: renamed from: g */
    public final void m26760g() {
        boolean z10;
        C5793d c5793d = this.f23507b;
        IBinder iBinder = c5793d.f22844a;
        if (iBinder != null) {
            this.f23506a.m26744i(iBinder, c5793d.m25998a());
            z10 = false;
        } else {
            z10 = true;
        }
        this.f23509d = z10;
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: h */
    public final void m26761h(View view) {
        Display display;
        int displayId = -1;
        if (C12007m.m46556c() && (display = view.getDisplay()) != null) {
            displayId = display.getDisplayId();
        }
        IBinder windowToken = view.getWindowToken();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        C5793d c5793d = this.f23507b;
        c5793d.f22846c = displayId;
        c5793d.f22844a = windowToken;
        int i10 = iArr[0];
        c5793d.f22847d = i10;
        int i11 = iArr[1];
        c5793d.f22848e = i11;
        c5793d.f22849f = i10 + width;
        c5793d.f22850g = i11 + height;
        if (this.f23509d) {
            m26760g();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view;
        WeakReference weakReference = this.f23508c;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m26761h(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        m26761h(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f23506a.m26745j();
        view.removeOnAttachStateChangeListener(this);
    }
}
