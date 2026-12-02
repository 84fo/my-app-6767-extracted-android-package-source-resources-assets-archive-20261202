package p144g0;

import android.os.Process;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p297n0.InterfaceC8515n0;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.q */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC5549q implements Executor {

    /* JADX INFO: renamed from: c */
    public static final ThreadFactory f21707c = new a();

    /* JADX INFO: renamed from: a */
    public final Object f21708a = new Object();

    /* JADX INFO: renamed from: b */
    public ThreadPoolExecutor f21709b = m25283c();

    /* JADX INFO: renamed from: g0.q$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f21710a = new AtomicInteger(0);

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25286a(Runnable runnable) {
            Process.setThreadPriority(-3);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: g0.p
                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorC5549q.a.m25286a(runnable);
                }
            });
            thread.setPriority(7);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f21710a.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ThreadPoolExecutor m25283c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f21707c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: g0.o
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                C5555r1.m25291c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: d */
    public void m25284d() {
        synchronized (this.f21708a) {
            try {
                if (!this.f21709b.isShutdown()) {
                    this.f21709b.shutdown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m25285e(InterfaceC8515n0 interfaceC8515n0) {
        ThreadPoolExecutor threadPoolExecutor;
        C12778g.m48587g(interfaceC8515n0);
        synchronized (this.f21708a) {
            try {
                if (this.f21709b.isShutdown()) {
                    this.f21709b = m25283c();
                }
                threadPoolExecutor = this.f21709b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, interfaceC8515n0.mo34999d().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C12778g.m48587g(runnable);
        synchronized (this.f21708a) {
            this.f21709b.execute(runnable);
        }
    }
}
