package p104eh;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: eh.j0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4249j0 {

    /* JADX INFO: renamed from: a */
    public static final int f17460a;

    /* JADX INFO: renamed from: b */
    public static final int f17461b;

    /* JADX INFO: renamed from: c */
    public static final ThreadFactory f17462c;

    /* JADX INFO: renamed from: d */
    public static final BlockingQueue<Runnable> f17463d;

    /* JADX INFO: renamed from: e */
    public static Executor f17464e;

    /* JADX INFO: renamed from: eh.j0$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f17465a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ReportingThread #" + this.f17465a.getAndIncrement());
        }
    }

    /* JADX INFO: renamed from: eh.j0$b */
    public static class b implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f17460a = iAvailableProcessors;
        f17461b = (iAvailableProcessors * 2) + 1;
        f17462c = new a();
        f17463d = new LinkedBlockingQueue(Barcode.FORMAT_ITF);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Executor m20890a() {
        try {
            if (f17464e == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, f17461b, 30L, TimeUnit.SECONDS, f17463d, f17462c);
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                threadPoolExecutor.setRejectedExecutionHandler(new b());
                f17464e = threadPoolExecutor;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f17464e;
    }
}
