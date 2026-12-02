package p297n0;

import java.util.concurrent.Executor;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.a3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8443a3<T> {

    /* JADX INFO: renamed from: n0.a3$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo1613a(T t8);

        void onError(Throwable th2);
    }

    /* JADX INFO: renamed from: b */
    InterfaceFutureC10017x<T> mo32253b();

    /* JADX INFO: renamed from: c */
    void mo32254c(Executor executor, a<? super T> aVar);

    /* JADX INFO: renamed from: d */
    void mo32255d(a<? super T> aVar);
}
