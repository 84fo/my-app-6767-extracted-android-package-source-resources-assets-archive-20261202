package p372q0;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: q0.g */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC10216g implements Executor {

    /* JADX INFO: renamed from: b */
    public static volatile Executor f38498b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f38499a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: renamed from: q0.g$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f38500a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f38500a.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Executor m40927b() {
        if (f38498b != null) {
            return f38498b;
        }
        synchronized (ExecutorC10216g.class) {
            try {
                if (f38498b == null) {
                    f38498b = new ExecutorC10216g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38498b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f38499a.execute(runnable);
    }
}
