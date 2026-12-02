package p358p5;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C9932l0 extends C9930k0 {

    /* JADX INFO: renamed from: f */
    public static boolean f37345f = true;

    /* JADX INFO: renamed from: p5.l0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m39672a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    @Override // p358p5.C9928j0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public void mo39661d(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f37345f) {
            try {
                a.m39672a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f37345f = false;
            }
        }
    }
}
