package p403r;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: loaded from: classes.dex */
public class C10562d extends AbstractC10563e {

    /* JADX INFO: renamed from: a */
    public final Object f39478a = new Object();

    /* JADX INFO: renamed from: b */
    public final ExecutorService f39479b = Executors.newFixedThreadPool(4, new a());

    /* JADX INFO: renamed from: c */
    public volatile Handler f39480c;

    /* JADX INFO: renamed from: r.d$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f39481a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f39481a.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: renamed from: r.d$b */
    public static class b {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static Handler m41821a(@NonNull Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static Handler m41820d(@NonNull Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m41821a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: a */
    public void mo41817a(@NonNull Runnable runnable) {
        this.f39479b.execute(runnable);
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: b */
    public boolean mo41818b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: c */
    public void mo41819c(@NonNull Runnable runnable) {
        if (this.f39480c == null) {
            synchronized (this.f39478a) {
                try {
                    if (this.f39480c == null) {
                        this.f39480c = m41820d(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f39480c.post(runnable);
    }
}
