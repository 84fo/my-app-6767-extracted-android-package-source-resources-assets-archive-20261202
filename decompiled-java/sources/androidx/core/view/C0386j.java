package androidx.core.view;

import android.graphics.Insets;
import android.os.Build;
import android.view.DisplayCutout;
import p549x2.C12773b;

/* JADX INFO: renamed from: androidx.core.view.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0386j {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f2119a;

    /* JADX INFO: renamed from: androidx.core.view.j$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m2166a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* JADX INFO: renamed from: b */
        public static int m2167b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* JADX INFO: renamed from: c */
        public static int m2168c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* JADX INFO: renamed from: d */
        public static int m2169d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.j$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Insets m2170a(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    public C0386j(DisplayCutout displayCutout) {
        this.f2119a = displayCutout;
    }

    /* JADX INFO: renamed from: g */
    public static C0386j m2159g(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0386j(displayCutout);
    }

    /* JADX INFO: renamed from: a */
    public int m2160a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m2166a(this.f2119a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m2161b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m2167b(this.f2119a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m2162c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m2168c(this.f2119a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m2163d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m2169d(this.f2119a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public androidx.core.graphics.Insets m2164e() {
        return Build.VERSION.SDK_INT >= 30 ? androidx.core.graphics.Insets.toCompatInsets(b.m2170a(this.f2119a)) : androidx.core.graphics.Insets.NONE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0386j.class != obj.getClass()) {
            return false;
        }
        return C12773b.m48572a(this.f2119a, ((C0386j) obj).f2119a);
    }

    /* JADX INFO: renamed from: f */
    public DisplayCutout m2165f() {
        return this.f2119a;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f2119a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f2119a + "}";
    }
}
