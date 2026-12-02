package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.core.view.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0384i0 {

    /* JADX INFO: renamed from: a */
    public final c f2115a;

    /* JADX INFO: renamed from: androidx.core.view.i0$a */
    public static class a extends c {

        /* JADX INFO: renamed from: a */
        public final View f2116a;

        public a(View view) {
            this.f2116a = view;
        }

        @Override // androidx.core.view.C0384i0.c
        /* JADX INFO: renamed from: a */
        public void mo2155a() {
            View view = this.f2116a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f2116a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.C0384i0.c
        /* JADX INFO: renamed from: b */
        public void mo2156b() {
            final View viewFindViewById = this.f2116a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f2116a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.h0
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.i0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public void mo2155a() {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void mo2156b() {
            throw null;
        }
    }

    public C0384i0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f2115a = new b(view);
        } else {
            this.f2115a = new a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2152a() {
        this.f2115a.mo2155a();
    }

    /* JADX INFO: renamed from: b */
    public void m2153b() {
        this.f2115a.mo2156b();
    }

    /* JADX INFO: renamed from: androidx.core.view.i0$b */
    public static class b extends a {

        /* JADX INFO: renamed from: b */
        public View f2117b;

        /* JADX INFO: renamed from: c */
        public WindowInsetsController f2118c;

        public b(View view) {
            super(view);
            this.f2117b = view;
        }

        @Override // androidx.core.view.C0384i0.a, androidx.core.view.C0384i0.c
        /* JADX INFO: renamed from: a */
        public void mo2155a() {
            View view;
            WindowInsetsController windowInsetsController = this.f2118c;
            if (windowInsetsController == null) {
                View view2 = this.f2117b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo2155a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.j0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f2117b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f2117b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.C0384i0.a, androidx.core.view.C0384i0.c
        /* JADX INFO: renamed from: b */
        public void mo2156b() {
            View view = this.f2117b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f2118c;
            if (windowInsetsController == null) {
                View view2 = this.f2117b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo2156b();
        }

        public b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f2118c = windowInsetsController;
        }
    }

    @Deprecated
    public C0384i0(WindowInsetsController windowInsetsController) {
        this.f2115a = new b(windowInsetsController);
    }
}
