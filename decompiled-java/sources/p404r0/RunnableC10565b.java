package p404r0;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p372q0.C10212c;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r0.b */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC10565b<I, O> extends C10567d<O> implements Runnable {

    /* JADX INFO: renamed from: c */
    public InterfaceC10564a<? super I, ? extends O> f39483c;

    /* JADX INFO: renamed from: d */
    public final BlockingQueue<Boolean> f39484d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e */
    public final CountDownLatch f39485e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<? extends I> f39486f;

    /* JADX INFO: renamed from: g */
    public volatile InterfaceFutureC10017x<? extends O> f39487g;

    /* JADX INFO: renamed from: r0.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC10017x f39488a;

        public a(InterfaceFutureC10017x interfaceFutureC10017x) {
            this.f39488a = interfaceFutureC10017x;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        RunnableC10565b.this.m41826d(C10577n.m41842m(this.f39488a));
                    } catch (CancellationException unused) {
                        RunnableC10565b.this.cancel(false);
                    }
                } catch (ExecutionException e10) {
                    RunnableC10565b.this.m41827e(e10.getCause());
                }
            } finally {
                RunnableC10565b.this.f39487g = null;
            }
        }
    }

    public RunnableC10565b(InterfaceC10564a<? super I, ? extends O> interfaceC10564a, InterfaceFutureC10017x<? extends I> interfaceFutureC10017x) {
        this.f39483c = (InterfaceC10564a) C12778g.m48587g(interfaceC10564a);
        this.f39486f = (InterfaceFutureC10017x) C12778g.m48587g(interfaceFutureC10017x);
    }

    @Override // p404r0.C10567d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        m41823i(this.f39484d, Boolean.valueOf(z10));
        m41822h(this.f39486f, z10);
        m41822h(this.f39487g, z10);
        return true;
    }

    @Override // p404r0.C10567d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            InterfaceFutureC10017x<? extends I> interfaceFutureC10017x = this.f39486f;
            if (interfaceFutureC10017x != null) {
                interfaceFutureC10017x.get();
            }
            this.f39485e.await();
            InterfaceFutureC10017x<? extends O> interfaceFutureC10017x2 = this.f39487g;
            if (interfaceFutureC10017x2 != null) {
                interfaceFutureC10017x2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX INFO: renamed from: h */
    public final void m41822h(Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final <E> void m41823i(BlockingQueue<E> blockingQueue, E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: j */
    public final <E> E m41824j(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z10 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [pe.x<? extends I>, r0.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [pe.x<? extends I>, r0.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [pe.x<? extends I>, r0.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r10;
        ?? r11 = (InterfaceC10564a<? super I, ? extends O>) null;
        try {
            try {
                InterfaceFutureC10017x<? extends O> interfaceFutureC10017xApply = this.f39483c.apply(C10577n.m41842m(this.f39486f));
                this.f39487g = interfaceFutureC10017xApply;
                if (isCancelled()) {
                    interfaceFutureC10017xApply.cancel(((Boolean) m41824j(this.f39484d)).booleanValue());
                    this.f39487g = null;
                } else {
                    interfaceFutureC10017xApply.mo39979a(new a(interfaceFutureC10017xApply), C10212c.m40915b());
                }
            } catch (UndeclaredThrowableException e10) {
                m41827e(e10.getCause());
                r10 = r11;
            } catch (Exception e11) {
                m41827e(e11);
                r10 = r11;
            } catch (Error e12) {
                m41827e(e12);
                r10 = r11;
            } finally {
                this.f39483c = (InterfaceC10564a<? super I, ? extends O>) r11;
                this.f39486f = (InterfaceFutureC10017x<? extends I>) r11;
                this.f39485e.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e13) {
            m41827e(e13.getCause());
        }
    }

    @Override // p404r0.C10567d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC10017x<? extends I> interfaceFutureC10017x = this.f39486f;
            if (interfaceFutureC10017x != null) {
                long jNanoTime = System.nanoTime();
                interfaceFutureC10017x.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f39485e.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                InterfaceFutureC10017x<? extends O> interfaceFutureC10017x2 = this.f39487g;
                if (interfaceFutureC10017x2 != null) {
                    interfaceFutureC10017x2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j10, timeUnit);
    }
}
