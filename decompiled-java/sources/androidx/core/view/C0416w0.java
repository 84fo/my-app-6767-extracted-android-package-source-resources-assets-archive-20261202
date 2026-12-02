package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: androidx.core.view.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0416w0 {

    /* JADX INFO: renamed from: androidx.core.view.w0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m2455a(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
            return viewParent.onNestedFling(view, f10, f11, z10);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m2456b(ViewParent viewParent, View view, float f10, float f11) {
            return viewParent.onNestedPreFling(view, f10, f11);
        }

        /* JADX INFO: renamed from: c */
        public static void m2457c(ViewParent viewParent, View view, int i10, int i11, int[] iArr) {
            viewParent.onNestedPreScroll(view, i10, i11, iArr);
        }

        /* JADX INFO: renamed from: d */
        public static void m2458d(ViewParent viewParent, View view, int i10, int i11, int i12, int i13) {
            viewParent.onNestedScroll(view, i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: e */
        public static void m2459e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.onNestedScrollAccepted(view, view2, i10);
        }

        /* JADX INFO: renamed from: f */
        public static boolean m2460f(ViewParent viewParent, View view, View view2, int i10) {
            return viewParent.onStartNestedScroll(view, view2, i10);
        }

        /* JADX INFO: renamed from: g */
        public static void m2461g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2448a(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
        try {
            return a.m2455a(viewParent, view, f10, f11, z10);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2449b(ViewParent viewParent, View view, float f10, float f11) {
        try {
            return a.m2456b(viewParent, view, f10, f11);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2450c(ViewParent viewParent, View view, int i10, int i11, int[] iArr, int i12) {
        if (viewParent instanceof InterfaceC0413v) {
            ((InterfaceC0413v) viewParent).mo996k(view, i10, i11, iArr, i12);
            return;
        }
        if (i12 == 0) {
            try {
                a.m2457c(viewParent, view, i10, i11, iArr);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2451d(ViewParent viewParent, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (viewParent instanceof InterfaceC0415w) {
            ((InterfaceC0415w) viewParent).mo998m(view, i10, i11, i12, i13, i14, iArr);
            return;
        }
        iArr[0] = iArr[0] + i12;
        iArr[1] = iArr[1] + i13;
        if (viewParent instanceof InterfaceC0413v) {
            ((InterfaceC0413v) viewParent).mo999n(view, i10, i11, i12, i13, i14);
            return;
        }
        if (i14 == 0) {
            try {
                a.m2458d(viewParent, view, i10, i11, i12, i13);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2452e(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof InterfaceC0413v) {
            ((InterfaceC0413v) viewParent).mo994i(view, view2, i10, i11);
            return;
        }
        if (i11 == 0) {
            try {
                a.m2459e(viewParent, view, view2, i10);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e10);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2453f(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof InterfaceC0413v) {
            return ((InterfaceC0413v) viewParent).mo1000o(view, view2, i10, i11);
        }
        if (i11 != 0) {
            return false;
        }
        try {
            return a.m2460f(viewParent, view, view2, i10);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m2454g(ViewParent viewParent, View view, int i10) {
        if (viewParent instanceof InterfaceC0413v) {
            ((InterfaceC0413v) viewParent).mo995j(view, i10);
            return;
        }
        if (i10 == 0) {
            try {
                a.m2461g(viewParent, view);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e10);
            }
        }
    }
}
