package p358p5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C9934m0 extends C9932l0 {

    /* JADX INFO: renamed from: g */
    public static boolean f37347g = true;

    /* JADX INFO: renamed from: p5.m0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m39674a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    @Override // p358p5.C9928j0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public void mo39663f(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo39663f(view, i10);
        } else if (f37347g) {
            try {
                a.m39674a(view, i10);
            } catch (NoSuchMethodError unused) {
                f37347g = false;
            }
        }
    }
}
