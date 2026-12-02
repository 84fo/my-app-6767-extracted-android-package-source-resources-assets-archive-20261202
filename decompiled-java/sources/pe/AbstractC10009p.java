package pe;

import java.util.concurrent.Executor;
import je.C6866n;

/* JADX INFO: renamed from: pe.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10009p<V> extends AbstractFutureC10008o<V> implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: pe.p$a */
    public static abstract class a<V> extends AbstractC10009p<V> {

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC10017x<V> f37710a;

        public a(InterfaceFutureC10017x<V> interfaceFutureC10017x) {
            this.f37710a = (InterfaceFutureC10017x) C6866n.m28866l(interfaceFutureC10017x);
        }

        @Override // ke.AbstractC7138o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final InterfaceFutureC10017x<V> delegate() {
            return this.f37710a;
        }
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        mo40060c().mo39979a(runnable, executor);
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceFutureC10017x<? extends V> mo40060c();
}
