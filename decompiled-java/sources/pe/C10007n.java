package pe;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import je.C6866n;

/* JADX INFO: renamed from: pe.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C10007n<V> extends AbstractC10006m<V> {

    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC10017x<V> f37709h;

    public C10007n(InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        this.f37709h = (InterfaceFutureC10017x) C6866n.m28866l(interfaceFutureC10017x);
    }

    @Override // pe.AbstractC9988b, pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        this.f37709h.mo39979a(runnable, executor);
    }

    @Override // pe.AbstractC9988b, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f37709h.cancel(z10);
    }

    @Override // pe.AbstractC9988b, java.util.concurrent.Future
    public V get() {
        return this.f37709h.get();
    }

    @Override // pe.AbstractC9988b, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f37709h.isCancelled();
    }

    @Override // pe.AbstractC9988b, java.util.concurrent.Future
    public boolean isDone() {
        return this.f37709h.isDone();
    }

    @Override // pe.AbstractC9988b
    public String toString() {
        return this.f37709h.toString();
    }

    @Override // pe.AbstractC9988b, java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f37709h.get(j10, timeUnit);
    }
}
