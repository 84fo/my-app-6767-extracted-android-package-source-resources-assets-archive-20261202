package p495v2;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: v2.b */
/* JADX INFO: loaded from: classes.dex */
public class C11966b {
    /* JADX INFO: renamed from: a */
    public static Handler m46395a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
