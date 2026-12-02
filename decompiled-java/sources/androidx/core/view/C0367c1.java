package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: renamed from: androidx.core.view.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0367c1 {

    /* JADX INFO: renamed from: androidx.core.view.c1$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m2064a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m2065a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-257) : systemUiVisibility | Barcode.FORMAT_QR_CODE);
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m2066a(Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0394l1 m2062a(Window window, View view) {
        return new C0394l1(window, view);
    }

    /* JADX INFO: renamed from: b */
    public static void m2063b(Window window, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            c.m2066a(window, z10);
        } else if (i10 >= 30) {
            b.m2065a(window, z10);
        } else {
            a.m2064a(window, z10);
        }
    }
}
