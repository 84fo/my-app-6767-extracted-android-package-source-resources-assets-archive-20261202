package pe;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: pe.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10006m<V> extends AbstractC10013t<V> {

    /* JADX INFO: renamed from: pe.m$a */
    public static abstract class a<V> extends AbstractC10006m<V> implements AbstractC9988b.i<V> {
        @Override // pe.AbstractC9988b, pe.InterfaceFutureC10017x
        /* JADX INFO: renamed from: a */
        public final void mo39979a(Runnable runnable, Executor executor) {
            super.mo39979a(runnable, executor);
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final V get() {
            return (V) super.get();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: J */
    public static <V> AbstractC10006m<V> m40055J(InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        return interfaceFutureC10017x instanceof AbstractC10006m ? (AbstractC10006m) interfaceFutureC10017x : new C10007n(interfaceFutureC10017x);
    }

    /* JADX INFO: renamed from: H */
    public final <X extends Throwable> AbstractC10006m<V> m40056H(Class<X> cls, InterfaceC6858f<? super X, ? extends V> interfaceC6858f, Executor executor) {
        return (AbstractC10006m) C10012s.m40065d(this, cls, interfaceC6858f, executor);
    }

    /* JADX INFO: renamed from: I */
    public final <X extends Throwable> AbstractC10006m<V> m40057I(Class<X> cls, InterfaceC10002i<? super X, ? extends V> interfaceC10002i, Executor executor) {
        return (AbstractC10006m) C10012s.m40066e(this, cls, interfaceC10002i, executor);
    }

    /* JADX INFO: renamed from: K */
    public final <T> AbstractC10006m<T> m40058K(InterfaceC6858f<? super V, T> interfaceC6858f, Executor executor) {
        return (AbstractC10006m) C10012s.m40073l(this, interfaceC6858f, executor);
    }

    /* JADX INFO: renamed from: L */
    public final <T> AbstractC10006m<T> m40059L(InterfaceC10002i<? super V, T> interfaceC10002i, Executor executor) {
        return (AbstractC10006m) C10012s.m40074m(this, interfaceC10002i, executor);
    }
}
