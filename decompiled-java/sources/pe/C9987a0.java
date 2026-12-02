package pe;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import je.C6866n;
import je.C6873u;

/* JADX INFO: renamed from: pe.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9987a0 {

    /* JADX INFO: renamed from: pe.a0$a */
    public class a implements Executor {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Executor f37627a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC9988b f37628b;

        public a(Executor executor, AbstractC9988b abstractC9988b) {
            this.f37627a = executor;
            this.f37628b = abstractC9988b;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f37627a.execute(runnable);
            } catch (RejectedExecutionException e10) {
                this.f37628b.mo39976E(e10);
            }
        }
    }

    /* JADX INFO: renamed from: pe.a0$b */
    public static class b extends AbstractC9990c {

        /* JADX INFO: renamed from: b */
        public final ExecutorService f37629b;

        public b(ExecutorService executorService) {
            this.f37629b = (ExecutorService) C6866n.m28866l(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f37629b.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f37629b.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f37629b.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f37629b.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f37629b.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f37629b.shutdownNow();
        }

        public final String toString() {
            String string = super.toString();
            String strValueOf = String.valueOf(this.f37629b);
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2 + strValueOf.length());
            sb2.append(string);
            sb2.append("[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: pe.a0$c */
    public static final class c extends b implements ScheduledExecutorService, InterfaceExecutorServiceC10019z {

        /* JADX INFO: renamed from: c */
        public final ScheduledExecutorService f37630c;

        /* JADX INFO: renamed from: pe.a0$c$a */
        public static final class a<V> extends AbstractC10009p.a<V> implements InterfaceScheduledFutureC10018y<V> {

            /* JADX INFO: renamed from: b */
            public final ScheduledFuture<?> f37631b;

            public a(InterfaceFutureC10017x<V> interfaceFutureC10017x, ScheduledFuture<?> scheduledFuture) {
                super(interfaceFutureC10017x);
                this.f37631b = scheduledFuture;
            }

            @Override // pe.AbstractFutureC10008o, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f37631b.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f37631b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f37631b.getDelay(timeUnit);
            }
        }

        /* JADX INFO: renamed from: pe.a0$c$b */
        public static final class b extends AbstractC9988b.j<Void> implements Runnable {

            /* JADX INFO: renamed from: h */
            public final Runnable f37632h;

            public b(Runnable runnable) {
                this.f37632h = (Runnable) C6866n.m28866l(runnable);
            }

            @Override // pe.AbstractC9988b
            /* JADX INFO: renamed from: A */
            public String mo39944A() {
                String strValueOf = String.valueOf(this.f37632h);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
                sb2.append("task=[");
                sb2.append(strValueOf);
                sb2.append("]");
                return sb2.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f37632h.run();
                } catch (Throwable th2) {
                    mo39976E(th2);
                    throw C6873u.m28903e(th2);
                }
            }
        }

        public c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f37630c = (ScheduledExecutorService) C6866n.m28866l(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC10018y<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            RunnableFutureC9999g0 runnableFutureC9999g0M40033M = RunnableFutureC9999g0.m40033M(runnable, null);
            return new a(runnableFutureC9999g0M40033M, this.f37630c.schedule(runnableFutureC9999g0M40033M, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public <V> InterfaceScheduledFutureC10018y<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
            RunnableFutureC9999g0 runnableFutureC9999g0M40034N = RunnableFutureC9999g0.m40034N(callable);
            return new a(runnableFutureC9999g0M40034N, this.f37630c.schedule(runnableFutureC9999g0M40034N, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC10018y<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f37630c.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC10018y<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f37630c.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m39951a() {
        return EnumC10005l.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceExecutorServiceC10019z m39952b(ExecutorService executorService) {
        if (executorService instanceof InterfaceExecutorServiceC10019z) {
            return (InterfaceExecutorServiceC10019z) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new c((ScheduledExecutorService) executorService) : new b(executorService);
    }

    /* JADX INFO: renamed from: c */
    public static Executor m39953c(Executor executor, AbstractC9988b<?> abstractC9988b) {
        C6866n.m28866l(executor);
        C6866n.m28866l(abstractC9988b);
        return executor == m39951a() ? executor : new a(executor, abstractC9988b);
    }
}
