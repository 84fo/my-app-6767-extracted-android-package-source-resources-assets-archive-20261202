package p372q0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: q0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10217h {

    /* JADX INFO: renamed from: a */
    public static volatile ScheduledExecutorService f38502a;

    /* JADX INFO: renamed from: a */
    public static ScheduledExecutorService m40928a() {
        if (f38502a != null) {
            return f38502a;
        }
        synchronized (C10217h.class) {
            try {
                if (f38502a == null) {
                    f38502a = new ScheduledExecutorServiceC10214e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38502a;
    }
}
