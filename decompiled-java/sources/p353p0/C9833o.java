package p353p0;

import android.os.Handler;
import android.os.Looper;
import p467u2.C11586i;

/* JADX INFO: renamed from: p0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C9833o {

    /* JADX INFO: renamed from: a */
    public static volatile Handler f37031a;

    /* JADX INFO: renamed from: a */
    public static Handler m39355a() {
        if (f37031a != null) {
            return f37031a;
        }
        synchronized (C9833o.class) {
            try {
                if (f37031a == null) {
                    f37031a = C11586i.m44985a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f37031a;
    }
}
