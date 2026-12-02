package p358p5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C9930k0 extends C9928j0 {

    /* JADX INFO: renamed from: d */
    public static boolean f37337d = true;

    /* JADX INFO: renamed from: e */
    public static boolean f37338e = true;

    /* JADX INFO: renamed from: p5.k0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m39669a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        /* JADX INFO: renamed from: b */
        public static void m39670b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        /* JADX INFO: renamed from: c */
        public static void m39671c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    @Override // p358p5.C9928j0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public void mo39664g(@NonNull View view, @NonNull Matrix matrix) {
        if (f37337d) {
            try {
                a.m39670b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f37337d = false;
            }
        }
    }

    @Override // p358p5.C9928j0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: h */
    public void mo39665h(@NonNull View view, @NonNull Matrix matrix) {
        if (f37338e) {
            try {
                a.m39671c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f37338e = false;
            }
        }
    }
}
