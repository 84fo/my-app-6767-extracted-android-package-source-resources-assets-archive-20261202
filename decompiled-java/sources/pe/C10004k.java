package pe;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import je.C6866n;
import ke.AbstractC7144r;

/* JADX INFO: renamed from: pe.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10004k<V> extends AbstractC9998g<Object, V> {

    /* JADX INFO: renamed from: p */
    public C10004k<V>.b<?> f37702p;

    /* JADX INFO: renamed from: pe.k$a */
    public final class a extends C10004k<V>.b<V> {

        /* JADX INFO: renamed from: e */
        public final Callable<V> f37703e;

        public a(Callable<V> callable, Executor executor) {
            super(executor);
            this.f37703e = (Callable) C6866n.m28866l(callable);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: e */
        public V mo40038e() {
            return this.f37703e.call();
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: f */
        public String mo40039f() {
            return this.f37703e.toString();
        }

        @Override // pe.C10004k.b
        /* JADX INFO: renamed from: i */
        public void mo40052i(V v8) {
            C10004k.this.mo39975D(v8);
        }
    }

    /* JADX INFO: renamed from: pe.k$b */
    public abstract class b<T> extends AbstractRunnableC10016w<T> {

        /* JADX INFO: renamed from: c */
        public final Executor f37705c;

        public b(Executor executor) {
            this.f37705c = (Executor) C6866n.m28866l(executor);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: a */
        public final void mo40035a(Throwable th2) {
            C10004k.this.f37702p = null;
            if (th2 instanceof ExecutionException) {
                C10004k.this.mo39976E(((ExecutionException) th2).getCause());
            } else if (th2 instanceof CancellationException) {
                C10004k.this.cancel(false);
            } else {
                C10004k.this.mo39976E(th2);
            }
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: b */
        public final void mo40036b(T t8) {
            C10004k.this.f37702p = null;
            mo40052i(t8);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: d */
        public final boolean mo40037d() {
            return C10004k.this.isDone();
        }

        /* JADX INFO: renamed from: h */
        public final void m40053h() {
            try {
                this.f37705c.execute(this);
            } catch (RejectedExecutionException e10) {
                C10004k.this.mo39976E(e10);
            }
        }

        /* JADX INFO: renamed from: i */
        public abstract void mo40052i(T t8);
    }

    public C10004k(AbstractC7144r<? extends InterfaceFutureC10017x<?>> abstractC7144r, boolean z10, Executor executor, Callable<V> callable) {
        super(abstractC7144r, z10, false);
        this.f37702p = new a(callable, executor);
        m40029W();
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: R */
    public void mo40024R(int i10, Object obj) {
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: U */
    public void mo40027U() {
        C10004k<V>.b<?> bVar = this.f37702p;
        if (bVar != null) {
            bVar.m40053h();
        }
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: Z */
    public void mo40031Z(AbstractC9998g.a aVar) {
        super.mo40031Z(aVar);
        if (aVar == AbstractC9998g.a.OUTPUT_FUTURE_DONE) {
            this.f37702p = null;
        }
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: y */
    public void mo39987y() {
        C10004k<V>.b<?> bVar = this.f37702p;
        if (bVar != null) {
            bVar.m40078c();
        }
    }
}
