package p372q0;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: q0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10212c {
    /* JADX INFO: renamed from: a */
    public static Executor m40914a() {
        return ExecutorC10211b.m40912b();
    }

    /* JADX INFO: renamed from: b */
    public static Executor m40915b() {
        return ExecutorC10213d.m40921b();
    }

    /* JADX INFO: renamed from: c */
    public static Executor m40916c() {
        return ExecutorC10215f.m40926b();
    }

    /* JADX INFO: renamed from: d */
    public static Executor m40917d() {
        return ExecutorC10216g.m40927b();
    }

    /* JADX INFO: renamed from: e */
    public static ScheduledExecutorService m40918e() {
        return C10217h.m40928a();
    }

    /* JADX INFO: renamed from: f */
    public static ScheduledExecutorService m40919f(Handler handler) {
        return new ScheduledExecutorServiceC10214e(handler);
    }

    /* JADX INFO: renamed from: g */
    public static Executor m40920g(Executor executor) {
        return new ExecutorC10218i(executor);
    }
}
