package p372q0;

import android.os.Process;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: q0.b */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC10211b implements Executor {

    /* JADX INFO: renamed from: b */
    public static volatile Executor f38478b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f38479a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: renamed from: q0.b$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f38480a = new AtomicInteger(0);

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m40913a(Runnable runnable) {
            Process.setThreadPriority(-16);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: q0.a
                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorC10211b.a.m40913a(runnable);
                }
            });
            thread.setName(String.format(Locale.US, "CameraX-camerax_audio_%d", Integer.valueOf(this.f38480a.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Executor m40912b() {
        if (f38478b != null) {
            return f38478b;
        }
        synchronized (ExecutorC10211b.class) {
            try {
                if (f38478b == null) {
                    f38478b = new ExecutorC10211b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38478b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f38479a.execute(runnable);
    }
}
