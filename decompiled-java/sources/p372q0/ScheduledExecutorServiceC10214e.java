package p372q0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p089e.C3975k0;
import p404r0.C10577n;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: q0.e */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledExecutorServiceC10214e extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b */
    public static ThreadLocal<ScheduledExecutorService> f38483b = new a();

    /* JADX INFO: renamed from: a */
    public final Handler f38484a;

    /* JADX INFO: renamed from: q0.e$a */
    public class a extends ThreadLocal<ScheduledExecutorService> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return C10212c.m40918e();
            }
            if (Looper.myLooper() != null) {
                return new ScheduledExecutorServiceC10214e(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: q0.e$b */
    public class b implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f38485a;

        public b(Runnable runnable) {
            this.f38485a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f38485a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: q0.e$c */
    public static class c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a */
        public final AtomicReference<C13018c.a<V>> f38487a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b */
        public final long f38488b;

        /* JADX INFO: renamed from: c */
        public final Callable<V> f38489c;

        /* JADX INFO: renamed from: d */
        public final InterfaceFutureC10017x<V> f38490d;

        /* JADX INFO: renamed from: q0.e$c$a */
        public class a implements C13018c.c<V> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Handler f38491a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Callable f38492b;

            /* JADX INFO: renamed from: q0.e$c$a$a, reason: collision with other inner class name */
            public class RunnableC14206a implements Runnable {
                public RunnableC14206a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f38487a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f38491a.removeCallbacks(c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.f38491a = handler;
                this.f38492b = callable;
            }

            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public Object mo18588a(C13018c.a<V> aVar) {
                aVar.m49678a(new RunnableC14206a(), C10212c.m40915b());
                c.this.f38487a.set(aVar);
                return "HandlerScheduledFuture-" + this.f38492b.toString();
            }
        }

        public c(Handler handler, long j10, Callable<V> callable) {
            this.f38488b = j10;
            this.f38489c = callable;
            this.f38490d = C13018c.m49677a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f38490d.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public V get() {
            return this.f38490d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f38488b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f38490d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f38490d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            C13018c.a andSet = this.f38487a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.m49680c(this.f38489c.call());
                } catch (Exception e10) {
                    andSet.m49683f(e10);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j10, TimeUnit timeUnit) {
            return this.f38490d.get(j10, timeUnit);
        }
    }

    public ScheduledExecutorServiceC10214e(Handler handler) {
        this.f38484a = handler;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC10214e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    /* JADX INFO: renamed from: b */
    public final RejectedExecutionException m40922b() {
        return new RejectedExecutionException(this.f38484a + " is shutting down");
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C3975k0.m20141a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f38484a.post(runnable)) {
            throw m40922b();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC10214e.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC10214e.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC10214e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC10214e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        c cVar = new c(this.f38484a, jUptimeMillis, callable);
        return this.f38484a.postAtTime(cVar, jUptimeMillis) ? cVar : C10577n.m41844o(m40922b());
    }
}
