package p404r0;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p144g0.C5555r1;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r0.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10578o<V> implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: r0.o$a */
    public static class a<V> extends AbstractC10578o<V> {

        /* JADX INFO: renamed from: a */
        public final Throwable f39520a;

        public a(Throwable th2) {
            this.f39520a = th2;
        }

        @Override // p404r0.AbstractC10578o, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f39520a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f39520a + "]]";
        }
    }

    /* JADX INFO: renamed from: r0.o$b */
    public static final class b<V> extends a<V> implements ScheduledFuture<V> {
        public b(Throwable th2) {
            super(th2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: r0.o$c */
    public static final class c<V> extends AbstractC10578o<V> {

        /* JADX INFO: renamed from: b */
        public static final AbstractC10578o<Object> f39521b = new c(null);

        /* JADX INFO: renamed from: a */
        public final V f39522a;

        public c(V v8) {
            this.f39522a = v8;
        }

        @Override // p404r0.AbstractC10578o, java.util.concurrent.Future
        public V get() {
            return this.f39522a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f39522a + "]]";
        }
    }

    /* JADX INFO: renamed from: c */
    public static <V> InterfaceFutureC10017x<V> m41856c() {
        return c.f39521b;
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        C12778g.m48587g(runnable);
        C12778g.m48587g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            C5555r1.m25292d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get();

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        C12778g.m48587g(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
