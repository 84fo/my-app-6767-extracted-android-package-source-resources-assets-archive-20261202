package p495v2;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: v2.h */
/* JADX INFO: loaded from: classes.dex */
public class C11972h {

    /* JADX INFO: renamed from: v2.h$a */
    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public String f43941a;

        /* JADX INFO: renamed from: b */
        public int f43942b;

        /* JADX INFO: renamed from: v2.h$a$a, reason: collision with other inner class name */
        public static class C14246a extends Thread {

            /* JADX INFO: renamed from: a */
            public final int f43943a;

            public C14246a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f43943a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f43943a);
                super.run();
            }
        }

        public a(String str, int i10) {
            this.f43941a = str;
            this.f43942b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C14246a(runnable, this.f43941a, this.f43942b);
        }
    }

    /* JADX INFO: renamed from: v2.h$b */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f43944a;

        public b(Handler handler) {
            this.f43944a = (Handler) C12778g.m48587g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f43944a.post((Runnable) C12778g.m48587g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f43944a + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: v2.h$c */
    public static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a */
        public Callable<T> f43945a;

        /* JADX INFO: renamed from: b */
        public InterfaceC12772a<T> f43946b;

        /* JADX INFO: renamed from: c */
        public Handler f43947c;

        /* JADX INFO: renamed from: v2.h$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC12772a f43948a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Object f43949b;

            public a(InterfaceC12772a interfaceC12772a, Object obj) {
                this.f43948a = interfaceC12772a;
                this.f43949b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f43948a.accept(this.f43949b);
            }
        }

        public c(Handler handler, Callable<T> callable, InterfaceC12772a<T> interfaceC12772a) {
            this.f43945a = callable;
            this.f43946b = interfaceC12772a;
            this.f43947c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f43945a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f43947c.post(new a(this.f43946b, tCall));
        }
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m46442a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m46443b(Handler handler) {
        return new b(handler);
    }

    /* JADX INFO: renamed from: c */
    public static <T> void m46444c(Executor executor, Callable<T> callable, InterfaceC12772a<T> interfaceC12772a) {
        executor.execute(new c(C11966b.m46395a(), callable, interfaceC12772a));
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m46445d(ExecutorService executorService, Callable<T> callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
