package pe;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import je.C6866n;

/* JADX INFO: renamed from: pe.g0 */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableFutureC9999g0<V> extends AbstractC10006m.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: h */
    public volatile AbstractRunnableC10016w<?> f37691h;

    /* JADX INFO: renamed from: pe.g0$a */
    public final class a extends AbstractRunnableC10016w<V> {

        /* JADX INFO: renamed from: c */
        public final Callable<V> f37692c;

        public a(Callable<V> callable) {
            this.f37692c = (Callable) C6866n.m28866l(callable);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: a */
        public void mo40035a(Throwable th2) {
            RunnableFutureC9999g0.this.mo39976E(th2);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: b */
        public void mo40036b(V v8) {
            RunnableFutureC9999g0.this.mo39975D(v8);
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: d */
        public final boolean mo40037d() {
            return RunnableFutureC9999g0.this.isDone();
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: e */
        public V mo40038e() {
            return this.f37692c.call();
        }

        @Override // pe.AbstractRunnableC10016w
        /* JADX INFO: renamed from: f */
        public String mo40039f() {
            return this.f37692c.toString();
        }
    }

    public RunnableFutureC9999g0(Callable<V> callable) {
        this.f37691h = new a(callable);
    }

    /* JADX INFO: renamed from: M */
    public static <V> RunnableFutureC9999g0<V> m40033M(Runnable runnable, V v8) {
        return new RunnableFutureC9999g0<>(Executors.callable(runnable, v8));
    }

    /* JADX INFO: renamed from: N */
    public static <V> RunnableFutureC9999g0<V> m40034N(Callable<V> callable) {
        return new RunnableFutureC9999g0<>(callable);
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: A */
    public String mo39944A() {
        AbstractRunnableC10016w<?> abstractRunnableC10016w = this.f37691h;
        if (abstractRunnableC10016w == null) {
            return super.mo39944A();
        }
        String strValueOf = String.valueOf(abstractRunnableC10016w);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
        sb2.append("task=[");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: o */
    public void mo39947o() {
        AbstractRunnableC10016w<?> abstractRunnableC10016w;
        super.mo39947o();
        if (m39978G() && (abstractRunnableC10016w = this.f37691h) != null) {
            abstractRunnableC10016w.m40078c();
        }
        this.f37691h = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        AbstractRunnableC10016w<?> abstractRunnableC10016w = this.f37691h;
        if (abstractRunnableC10016w != null) {
            abstractRunnableC10016w.run();
        }
        this.f37691h = null;
    }
}
