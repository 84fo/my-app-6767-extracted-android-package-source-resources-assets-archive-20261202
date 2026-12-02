package bd;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import androidx.core.view.C0367c1;
import com.google.mlkit.vision.barcode.common.Barcode;
import vc.C12025a;

/* JADX INFO: renamed from: bd.d */
/* JADX INFO: loaded from: classes2.dex */
public class C1189d {
    /* JADX INFO: renamed from: a */
    public static void m6538a(@NonNull Window window, boolean z10, Integer num, Integer num2) {
        boolean z11 = num == null || num.intValue() == 0;
        boolean z12 = num2 == null || num2.intValue() == 0;
        if (z11 || z12) {
            int iM46586b = C12025a.m46586b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z11) {
                num = Integer.valueOf(iM46586b);
            }
            if (z12) {
                num2 = Integer.valueOf(iM46586b);
            }
        }
        C0367c1.m2063b(window, !z10);
        int iM6540c = m6540c(window.getContext(), z10);
        int iM6539b = m6539b(window.getContext(), z10);
        window.setStatusBarColor(iM6540c);
        window.setNavigationBarColor(iM6539b);
        m6543f(window, m6541d(iM6540c, C12025a.m46592h(num.intValue())));
        m6542e(window, m6541d(iM6539b, C12025a.m46592h(num2.intValue())));
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    public static int m6539b(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return C0339c.m1924l(C12025a.m46586b(context, R.attr.navigationBarColor, -16777216), Barcode.FORMAT_ITF);
        }
        if (z10) {
            return 0;
        }
        return C12025a.m46586b(context, R.attr.navigationBarColor, -16777216);
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: c */
    public static int m6540c(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return C12025a.m46586b(context, R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6541d(int i10, boolean z10) {
        if (C12025a.m46592h(i10)) {
            return true;
        }
        return i10 == 0 && z10;
    }

    /* JADX INFO: renamed from: e */
    public static void m6542e(@NonNull Window window, boolean z10) {
        C0367c1.m2062a(window, window.getDecorView()).m2192c(z10);
    }

    /* JADX INFO: renamed from: f */
    public static void m6543f(@NonNull Window window, boolean z10) {
        C0367c1.m2062a(window, window.getDecorView()).m2193d(z10);
    }
}
