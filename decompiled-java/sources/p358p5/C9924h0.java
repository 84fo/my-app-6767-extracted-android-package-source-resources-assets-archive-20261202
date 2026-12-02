package p358p5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.h0 */
/* JADX INFO: loaded from: classes.dex */
public class C9924h0 {

    /* JADX INFO: renamed from: a */
    public static boolean f37329a = true;

    /* JADX INFO: renamed from: p5.h0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m39641a(ViewGroup viewGroup, int i10) {
            return viewGroup.getChildDrawingOrder(i10);
        }

        /* JADX INFO: renamed from: b */
        public static void m39642b(ViewGroup viewGroup, boolean z10) {
            viewGroup.suppressLayout(z10);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public static void m39639a(@NonNull ViewGroup viewGroup, boolean z10) {
        if (f37329a) {
            try {
                a.m39642b(viewGroup, z10);
            } catch (NoSuchMethodError unused) {
                f37329a = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m39640b(@NonNull ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m39642b(viewGroup, z10);
        } else {
            m39639a(viewGroup, z10);
        }
    }
}
