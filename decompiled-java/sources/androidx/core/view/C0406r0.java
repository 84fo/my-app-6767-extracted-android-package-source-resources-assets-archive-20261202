package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.util.Objects;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: androidx.core.view.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0406r0 {

    /* JADX INFO: renamed from: androidx.core.view.r0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m2413a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* JADX INFO: renamed from: b */
        public static float m2414b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.r0$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static boolean m2415a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.r0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m2416a(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i10, i11, i12);
        }

        /* JADX INFO: renamed from: b */
        public static int m2417b(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m2403a(Resources resources, int i10, InterfaceC12779h<Integer> interfaceC12779h, int i11) {
        int dimensionPixelSize;
        if (i10 != -1) {
            return (i10 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i10)) < 0) ? i11 : dimensionPixelSize;
        }
        return interfaceC12779h.get().intValue();
    }

    /* JADX INFO: renamed from: b */
    public static int m2404b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    /* JADX INFO: renamed from: c */
    public static int m2405c(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m2404b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m2406d(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m2404b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static float m2407e(ViewConfiguration viewConfiguration, Context context) {
        return a.m2413a(viewConfiguration);
    }

    /* JADX INFO: renamed from: f */
    public static int m2408f(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m2416a(viewConfiguration, i10, i11, i12);
        }
        if (!m2411i(i10, i11, i12)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM2405c = m2405c(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m2403a(resources, iM2405c, new InterfaceC12779h() { // from class: androidx.core.view.p0
            @Override // p549x2.InterfaceC12779h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: g */
    public static int m2409g(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m2417b(viewConfiguration, i10, i11, i12);
        }
        if (!m2411i(i10, i11, i12)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iM2406d = m2406d(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m2403a(resources, iM2406d, new InterfaceC12779h() { // from class: androidx.core.view.q0
            @Override // p549x2.InterfaceC12779h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: h */
    public static float m2410h(ViewConfiguration viewConfiguration, Context context) {
        return a.m2414b(viewConfiguration);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m2411i(int i10, int i11, int i12) {
        InputDevice device = InputDevice.getDevice(i10);
        return (device == null || device.getMotionRange(i11, i12) == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2412j(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m2415a(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iM2404b = m2404b(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iM2404b != 0 && resources.getBoolean(iM2404b);
    }
}
