package p372q0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC10215f implements Executor {

    /* JADX INFO: renamed from: b */
    public static volatile Executor f38495b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f38496a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: renamed from: q0.f$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Executor m40926b() {
        if (f38495b != null) {
            return f38495b;
        }
        synchronized (ExecutorC10215f.class) {
            try {
                if (f38495b == null) {
                    f38495b = new ExecutorC10215f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38495b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f38496a.execute(runnable);
    }
}
