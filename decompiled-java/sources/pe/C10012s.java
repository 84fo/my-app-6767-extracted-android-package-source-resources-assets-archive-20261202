package pe;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import je.C6860h;
import je.C6866n;
import je.InterfaceC6858f;
import ke.AbstractC7148t;
import p384qe.AbstractC10269a;
import p384qe.C10270b;

/* JADX INFO: renamed from: pe.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C10012s extends AbstractC10014u {

    /* JADX INFO: renamed from: pe.s$a */
    public static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Future<V> f37711a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC10010q<? super V> f37712b;

        public a(Future<V> future, InterfaceC10010q<? super V> interfaceC10010q) {
            this.f37711a = future;
            this.f37712b = interfaceC10010q;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM41142a;
            Future<V> future = this.f37711a;
            if ((future instanceof AbstractC10269a) && (thM41142a = C10270b.m41142a((AbstractC10269a) future)) != null) {
                this.f37712b.onFailure(thM41142a);
                return;
            }
            try {
                this.f37712b.onSuccess(C10012s.m40067f(this.f37711a));
            } catch (Error e10) {
                e = e10;
                this.f37712b.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f37712b.onFailure(e);
            } catch (ExecutionException e12) {
                this.f37712b.onFailure(e12.getCause());
            }
        }

        public String toString() {
            return C6860h.m28842b(this).m28846c(this.f37712b).toString();
        }
    }

    /* JADX INFO: renamed from: pe.s$b */
    public static final class b<V> {

        /* JADX INFO: renamed from: a */
        public final boolean f37713a;

        /* JADX INFO: renamed from: b */
        public final AbstractC7148t<InterfaceFutureC10017x<? extends V>> f37714b;

        public /* synthetic */ b(boolean z10, AbstractC7148t abstractC7148t, RunnableC10011r runnableC10011r) {
            this(z10, abstractC7148t);
        }

        /* JADX INFO: renamed from: a */
        public <C> InterfaceFutureC10017x<C> m40077a(Callable<C> callable, Executor executor) {
            return new C10004k(this.f37714b, this.f37713a, executor, callable);
        }

        public b(boolean z10, AbstractC7148t<InterfaceFutureC10017x<? extends V>> abstractC7148t) {
            this.f37713a = z10;
            this.f37714b = abstractC7148t;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <V> void m40062a(InterfaceFutureC10017x<V> interfaceFutureC10017x, InterfaceC10010q<? super V> interfaceC10010q, Executor executor) {
        C6866n.m28866l(interfaceC10010q);
        interfaceFutureC10017x.mo39979a(new a(interfaceFutureC10017x, interfaceC10010q), executor);
    }

    /* JADX INFO: renamed from: b */
    public static <V> InterfaceFutureC10017x<List<V>> m40063b(Iterable<? extends InterfaceFutureC10017x<? extends V>> iterable) {
        return new AbstractC10003j.a(AbstractC7148t.m29854m(iterable), true);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: c */
    public static <V> InterfaceFutureC10017x<List<V>> m40064c(InterfaceFutureC10017x<? extends V>... interfaceFutureC10017xArr) {
        return new AbstractC10003j.a(AbstractC7148t.m29857t(interfaceFutureC10017xArr), true);
    }

    /* JADX INFO: renamed from: d */
    public static <V, X extends Throwable> InterfaceFutureC10017x<V> m40065d(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC6858f<? super X, ? extends V> interfaceC6858f, Executor executor) {
        return AbstractRunnableC9986a.m39942M(interfaceFutureC10017x, cls, interfaceC6858f, executor);
    }

    /* JADX INFO: renamed from: e */
    public static <V, X extends Throwable> InterfaceFutureC10017x<V> m40066e(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC10002i<? super X, ? extends V> interfaceC10002i, Executor executor) {
        return AbstractRunnableC9986a.m39943N(interfaceFutureC10017x, cls, interfaceC10002i, executor);
    }

    /* JADX INFO: renamed from: f */
    public static <V> V m40067f(Future<V> future) {
        C6866n.m28874t(future.isDone(), "Future was expected to be done: %s", future);
        return (V) C10001h0.m40048a(future);
    }

    /* JADX INFO: renamed from: g */
    public static <V> InterfaceFutureC10017x<V> m40068g(Throwable th2) {
        C6866n.m28866l(th2);
        return new C10015v.a(th2);
    }

    /* JADX INFO: renamed from: h */
    public static <V> InterfaceFutureC10017x<V> m40069h(V v8) {
        return v8 == null ? (InterfaceFutureC10017x<V>) C10015v.f37715b : new C10015v(v8);
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceFutureC10017x<Void> m40070i() {
        return C10015v.f37715b;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceFutureC10017x<Void> m40071j(Runnable runnable, Executor executor) {
        RunnableFutureC9999g0 runnableFutureC9999g0M40033M = RunnableFutureC9999g0.m40033M(runnable, null);
        executor.execute(runnableFutureC9999g0M40033M);
        return runnableFutureC9999g0M40033M;
    }

    /* JADX INFO: renamed from: k */
    public static <O> InterfaceFutureC10017x<O> m40072k(Callable<O> callable, Executor executor) {
        RunnableFutureC9999g0 runnableFutureC9999g0M40034N = RunnableFutureC9999g0.m40034N(callable);
        executor.execute(runnableFutureC9999g0M40034N);
        return runnableFutureC9999g0M40034N;
    }

    /* JADX INFO: renamed from: l */
    public static <I, O> InterfaceFutureC10017x<O> m40073l(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC6858f<? super I, ? extends O> interfaceC6858f, Executor executor) {
        return AbstractRunnableC9992d.m40002M(interfaceFutureC10017x, interfaceC6858f, executor);
    }

    /* JADX INFO: renamed from: m */
    public static <I, O> InterfaceFutureC10017x<O> m40074m(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC10002i<? super I, ? extends O> interfaceC10002i, Executor executor) {
        return AbstractRunnableC9992d.m40003N(interfaceFutureC10017x, interfaceC10002i, executor);
    }

    /* JADX INFO: renamed from: n */
    public static <V> b<V> m40075n(Iterable<? extends InterfaceFutureC10017x<? extends V>> iterable) {
        return new b<>(false, AbstractC7148t.m29854m(iterable), null);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: o */
    public static <V> b<V> m40076o(InterfaceFutureC10017x<? extends V>... interfaceFutureC10017xArr) {
        return new b<>(false, AbstractC7148t.m29857t(interfaceFutureC10017xArr), null);
    }
}
