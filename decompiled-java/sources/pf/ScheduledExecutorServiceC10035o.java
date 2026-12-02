package pf;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p089e.C3975k0;

/* JADX INFO: renamed from: pf.o */
/* JADX INFO: loaded from: classes2.dex */
public class ScheduledExecutorServiceC10035o implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f37769a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f37770b;

    public ScheduledExecutorServiceC10035o(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f37769a = executorService;
        this.f37770b = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m40088e(Callable callable, ScheduledFutureC10036p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e10) {
            bVar.mo40101a(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m40089f(Runnable runnable, ScheduledFutureC10036p.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e10) {
            bVar.mo40101a(e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m40092k(Runnable runnable, ScheduledFutureC10036p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e10) {
            bVar.mo40101a(e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m40094o(Runnable runnable, ScheduledFutureC10036p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e10) {
            bVar.mo40101a(e10);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f37769a.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C3975k0.m20141a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f37769a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f37769a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f37769a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f37769a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f37769a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(final Runnable runnable, final long j10, final TimeUnit timeUnit) {
        return new ScheduledFutureC10036p(new ScheduledFutureC10036p.c() { // from class: pf.c
            @Override // pf.ScheduledFutureC10036p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo40084a(ScheduledFutureC10036p.b bVar) {
                ScheduledExecutorServiceC10035o scheduledExecutorServiceC10035o = this.f37731a;
                return scheduledExecutorServiceC10035o.f37770b.schedule(new Runnable() { // from class: pf.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC10035o.f37769a.execute(new Runnable() { // from class: pf.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC10035o.m40094o(runnable, bVar);
                            }
                        });
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC10036p(new ScheduledFutureC10036p.c() { // from class: pf.f
            @Override // pf.ScheduledFutureC10036p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo40084a(ScheduledFutureC10036p.b bVar) {
                ScheduledExecutorServiceC10035o scheduledExecutorServiceC10035o = this.f37739a;
                return scheduledExecutorServiceC10035o.f37770b.scheduleAtFixedRate(new Runnable() { // from class: pf.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC10035o.f37769a.execute(new Runnable() { // from class: pf.d
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC10035o.m40089f(runnable, bVar);
                            }
                        });
                    }
                }, j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC10036p(new ScheduledFutureC10036p.c() { // from class: pf.g
            @Override // pf.ScheduledFutureC10036p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo40084a(ScheduledFutureC10036p.b bVar) {
                ScheduledExecutorServiceC10035o scheduledExecutorServiceC10035o = this.f37744a;
                return scheduledExecutorServiceC10035o.f37770b.scheduleWithFixedDelay(new Runnable() { // from class: pf.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC10035o.f37769a.execute(new Runnable() { // from class: pf.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC10035o.m40092k(runnable, bVar);
                            }
                        });
                    }
                }, j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f37769a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return this.f37769a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) this.f37769a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j10, final TimeUnit timeUnit) {
        return new ScheduledFutureC10036p(new ScheduledFutureC10036p.c() { // from class: pf.h
            @Override // pf.ScheduledFutureC10036p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo40084a(ScheduledFutureC10036p.b bVar) {
                ScheduledExecutorServiceC10035o scheduledExecutorServiceC10035o = this.f37749a;
                return scheduledExecutorServiceC10035o.f37770b.schedule(new Callable() { // from class: pf.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC10035o.f37769a.submit(new Runnable() { // from class: pf.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC10035o.m40088e(callable, bVar);
                            }
                        });
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t8) {
        return this.f37769a.submit(runnable, t8);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f37769a.submit(runnable);
    }
}
