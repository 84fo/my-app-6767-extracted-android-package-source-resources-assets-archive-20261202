package p372q0;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC10213d implements Executor {

    /* JADX INFO: renamed from: a */
    public static volatile ExecutorC10213d f38482a;

    /* JADX INFO: renamed from: b */
    public static Executor m40921b() {
        if (f38482a != null) {
            return f38482a;
        }
        synchronized (ExecutorC10213d.class) {
            try {
                if (f38482a == null) {
                    f38482a = new ExecutorC10213d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38482a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
