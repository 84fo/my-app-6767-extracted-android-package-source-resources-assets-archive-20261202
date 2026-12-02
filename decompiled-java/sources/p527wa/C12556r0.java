package p527wa;

import android.annotation.SuppressLint;
import android.util.Log;

/* JADX INFO: renamed from: wa.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12556r0 {
    @SuppressLint({"LogTagMismatch"})
    /* JADX INFO: renamed from: a */
    public static int m48112a(String str) {
        if (m48113b(3)) {
            return Log.d("AppIndex", str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48113b(int i10) {
        if (Log.isLoggable("AppIndex", i10)) {
            return true;
        }
        return Log.isLoggable("AppIndex", i10);
    }
}
