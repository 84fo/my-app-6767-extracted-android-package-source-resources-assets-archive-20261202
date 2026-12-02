package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import p207j2.C6721e;

/* JADX INFO: renamed from: androidx.core.view.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0410t0 {

    /* JADX INFO: renamed from: a */
    public static final WindowInsets f2169a = WindowInsetsCompat.CONSUMED.toWindowInsets();

    /* JADX INFO: renamed from: b */
    public static boolean f2170b = false;

    /* JADX INFO: renamed from: androidx.core.view.t0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m2422a(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WindowInsets m2419a(WindowInsets[] windowInsetsArr, View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
        windowInsetsArr[0] = onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets) : view.onApplyWindowInsets(windowInsets);
        return f2169a;
    }

    /* JADX INFO: renamed from: b */
    public static WindowInsets m2420b(View view, WindowInsets windowInsets) {
        Object tag = view.getTag(C6721e.f25912M);
        Object tag2 = view.getTag(C6721e.f25920U);
        final View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = tag instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag : tag2 instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag2 : null;
        final WindowInsets[] windowInsetsArr = {f2169a};
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.s0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets2) {
                return C0410t0.m2419a(windowInsetsArr, onApplyWindowInsetsListener, view2, windowInsets2);
            }
        });
        view.dispatchApplyWindowInsets(windowInsets);
        Object tag3 = view.getTag(C6721e.f25911L);
        if (tag3 instanceof View.OnApplyWindowInsetsListener) {
            onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) tag3;
        }
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        WindowInsets windowInsets2 = windowInsetsArr[0];
        if (windowInsets2 != null && !windowInsets2.isConsumed() && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                m2420b(viewGroup.getChildAt(i10), windowInsetsArr[0]);
            }
        }
        WindowInsets windowInsets3 = windowInsetsArr[0];
        return windowInsets3 != null ? windowInsets3 : f2169a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2421c(ViewGroup viewGroup) {
        return a.m2422a(viewGroup);
    }
}
