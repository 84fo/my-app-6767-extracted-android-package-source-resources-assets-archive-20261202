package p404r0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p372q0.C10212c;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10577n {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC11160a<?, ?> f39513a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: renamed from: r0.n$a */
    public class a<I, O> implements InterfaceC10564a<I, O> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11160a f39514a;

        public a(InterfaceC11160a interfaceC11160a) {
            this.f39514a = interfaceC11160a;
        }

        @Override // p404r0.InterfaceC10564a
        public InterfaceFutureC10017x<O> apply(I i10) {
            return C10577n.m41845p(this.f39514a.apply(i10));
        }
    }

    /* JADX INFO: renamed from: r0.n$b */
    public class b implements InterfaceC11160a<Object, Object> {
        @Override // p446t.InterfaceC11160a
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: r0.n$c */
    public class c<I> implements InterfaceC10566c<I> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f39515a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC11160a f39516b;

        public c(C13018c.a aVar, InterfaceC11160a interfaceC11160a) {
            this.f39515a = aVar;
            this.f39516b = interfaceC11160a;
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            this.f39515a.m49683f(th2);
        }

        @Override // p404r0.InterfaceC10566c
        public void onSuccess(I i10) {
            try {
                this.f39515a.m49680c(this.f39516b.apply(i10));
            } catch (Throwable th2) {
                this.f39515a.m49683f(th2);
            }
        }
    }

    /* JADX INFO: renamed from: r0.n$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC10017x f39517a;

        public d(InterfaceFutureC10017x interfaceFutureC10017x) {
            this.f39517a = interfaceFutureC10017x;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39517a.cancel(true);
        }
    }

    /* JADX INFO: renamed from: r0.n$e */
    public static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Future<V> f39518a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC10566c<? super V> f39519b;

        public e(Future<V> future, InterfaceC10566c<? super V> interfaceC10566c) {
            this.f39518a = future;
            this.f39519b = interfaceC10566c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f39519b.onSuccess(C10577n.m41841l(this.f39518a));
            } catch (Error e10) {
                e = e10;
                this.f39519b.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f39519b.onFailure(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f39519b.onFailure(e12);
                } else {
                    this.f39519b.onFailure(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f39519b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m41830a(final InterfaceFutureC10017x interfaceFutureC10017x, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final C13018c.a aVar) {
        m41849t(interfaceFutureC10017x, aVar);
        if (!interfaceFutureC10017x.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: r0.j
                @Override // java.lang.Runnable
                public final void run() {
                    C10577n.m41837h(aVar, obj, z10, interfaceFutureC10017x);
                }
            }, j10, TimeUnit.MILLISECONDS);
            interfaceFutureC10017x.mo39979a(new Runnable() { // from class: r0.k
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, C10212c.m40915b());
        }
        return "TimeoutFuture[" + interfaceFutureC10017x + "]";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m41832c(InterfaceFutureC10017x interfaceFutureC10017x, C13018c.a aVar) {
        m41851v(false, interfaceFutureC10017x, f39513a, aVar, C10212c.m40915b());
        return "nonCancellationPropagating[" + interfaceFutureC10017x + "]";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m41833d(final InterfaceFutureC10017x interfaceFutureC10017x, ScheduledExecutorService scheduledExecutorService, final long j10, final C13018c.a aVar) {
        m41849t(interfaceFutureC10017x, aVar);
        if (!interfaceFutureC10017x.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: r0.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.m49683f(new TimeoutException("Future[" + interfaceFutureC10017x + "] is not done within " + j10 + " ms.")));
                }
            }, j10, TimeUnit.MILLISECONDS);
            interfaceFutureC10017x.mo39979a(new Runnable() { // from class: r0.h
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, C10212c.m40915b());
        }
        return "TimeoutFuture[" + interfaceFutureC10017x + "]";
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m41835f(InterfaceFutureC10017x interfaceFutureC10017x, final C13018c.a aVar) {
        interfaceFutureC10017x.mo39979a(new Runnable() { // from class: r0.e
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m49680c(null);
            }
        }, C10212c.m40915b());
        return "transformVoidFuture [" + interfaceFutureC10017x + "]";
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m41837h(C13018c.a aVar, Object obj, boolean z10, InterfaceFutureC10017x interfaceFutureC10017x) {
        aVar.m49680c(obj);
        if (z10) {
            interfaceFutureC10017x.cancel(true);
        }
    }

    /* JADX INFO: renamed from: j */
    public static <V> void m41839j(InterfaceFutureC10017x<V> interfaceFutureC10017x, InterfaceC10566c<? super V> interfaceC10566c, Executor executor) {
        C12778g.m48587g(interfaceC10566c);
        interfaceFutureC10017x.mo39979a(new e(interfaceFutureC10017x, interfaceC10566c), executor);
    }

    /* JADX INFO: renamed from: k */
    public static <V> InterfaceFutureC10017x<List<V>> m41840k(Collection<? extends InterfaceFutureC10017x<? extends V>> collection) {
        return new C10579p(new ArrayList(collection), true, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: l */
    public static <V> V m41841l(Future<V> future) {
        C12778g.m48590j(future.isDone(), "Future was expected to be done, " + future);
        return (V) m41842m(future);
    }

    /* JADX INFO: renamed from: m */
    public static <V> V m41842m(Future<V> future) {
        V v8;
        boolean z10 = false;
        while (true) {
            try {
                v8 = future.get();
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
        return v8;
    }

    /* JADX INFO: renamed from: n */
    public static <V> InterfaceFutureC10017x<V> m41843n(Throwable th2) {
        return new AbstractC10578o.a(th2);
    }

    /* JADX INFO: renamed from: o */
    public static <V> ScheduledFuture<V> m41844o(Throwable th2) {
        return new AbstractC10578o.b(th2);
    }

    /* JADX INFO: renamed from: p */
    public static <V> InterfaceFutureC10017x<V> m41845p(V v8) {
        return v8 == null ? AbstractC10578o.m41856c() : new AbstractC10578o.c(v8);
    }

    /* JADX INFO: renamed from: q */
    public static <V> InterfaceFutureC10017x<V> m41846q(final long j10, final ScheduledExecutorService scheduledExecutorService, final V v8, final boolean z10, final InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        return C13018c.m49677a(new C13018c.c() { // from class: r0.i
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C10577n.m41830a(interfaceFutureC10017x, scheduledExecutorService, v8, z10, j10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static <V> InterfaceFutureC10017x<V> m41847r(final long j10, final ScheduledExecutorService scheduledExecutorService, final InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        return C13018c.m49677a(new C13018c.c() { // from class: r0.f
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C10577n.m41833d(interfaceFutureC10017x, scheduledExecutorService, j10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static <V> InterfaceFutureC10017x<V> m41848s(final InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        C12778g.m48587g(interfaceFutureC10017x);
        return interfaceFutureC10017x.isDone() ? interfaceFutureC10017x : C13018c.m49677a(new C13018c.c() { // from class: r0.l
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C10577n.m41832c(interfaceFutureC10017x, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static <V> void m41849t(InterfaceFutureC10017x<V> interfaceFutureC10017x, C13018c.a<V> aVar) {
        m41850u(interfaceFutureC10017x, f39513a, aVar, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: u */
    public static <I, O> void m41850u(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC11160a<? super I, ? extends O> interfaceC11160a, C13018c.a<O> aVar, Executor executor) {
        m41851v(true, interfaceFutureC10017x, interfaceC11160a, aVar, executor);
    }

    /* JADX INFO: renamed from: v */
    public static <I, O> void m41851v(boolean z10, InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC11160a<? super I, ? extends O> interfaceC11160a, C13018c.a<O> aVar, Executor executor) {
        C12778g.m48587g(interfaceFutureC10017x);
        C12778g.m48587g(interfaceC11160a);
        C12778g.m48587g(aVar);
        C12778g.m48587g(executor);
        m41839j(interfaceFutureC10017x, new c(aVar, interfaceC11160a), executor);
        if (z10) {
            aVar.m49678a(new d(interfaceFutureC10017x), C10212c.m40915b());
        }
    }

    /* JADX INFO: renamed from: w */
    public static <V> InterfaceFutureC10017x<List<V>> m41852w(Collection<? extends InterfaceFutureC10017x<? extends V>> collection) {
        return new C10579p(new ArrayList(collection), false, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: x */
    public static <I, O> InterfaceFutureC10017x<O> m41853x(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC11160a<? super I, ? extends O> interfaceC11160a, Executor executor) {
        C12778g.m48587g(interfaceC11160a);
        return m41854y(interfaceFutureC10017x, new a(interfaceC11160a), executor);
    }

    /* JADX INFO: renamed from: y */
    public static <I, O> InterfaceFutureC10017x<O> m41854y(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC10564a<? super I, ? extends O> interfaceC10564a, Executor executor) {
        RunnableC10565b runnableC10565b = new RunnableC10565b(interfaceC10564a, interfaceFutureC10017x);
        interfaceFutureC10017x.mo39979a(runnableC10565b, executor);
        return runnableC10565b;
    }

    /* JADX INFO: renamed from: z */
    public static <V> InterfaceFutureC10017x<Void> m41855z(final InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        return C13018c.m49677a(new C13018c.c() { // from class: r0.m
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C10577n.m41835f(interfaceFutureC10017x, aVar);
            }
        });
    }
}
