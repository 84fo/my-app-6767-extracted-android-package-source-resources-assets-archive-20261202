package p297n0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p404r0.C10577n;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8526p1<T> implements InterfaceC8443a3<T> {

    /* JADX INFO: renamed from: b */
    public static final C8526p1<Object> f32593b = new C8526p1<>(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC10017x<T> f32594a;

    public C8526p1(T t8) {
        this.f32594a = C10577n.m41845p(t8);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35084a(C8526p1 c8526p1, InterfaceC8443a3.a aVar) {
        c8526p1.getClass();
        try {
            aVar.mo1613a(c8526p1.f32594a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static <U> InterfaceC8443a3<U> m35085f(U u8) {
        return u8 == null ? f32593b : new C8526p1(u8);
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC10017x<T> mo32253b() {
        return this.f32594a;
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: c */
    public void mo32254c(Executor executor, final InterfaceC8443a3.a<? super T> aVar) {
        this.f32594a.mo39979a(new Runnable() { // from class: n0.o1
            @Override // java.lang.Runnable
            public final void run() {
                C8526p1.m35084a(this.f32546a, aVar);
            }
        }, executor);
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: d */
    public void mo32255d(InterfaceC8443a3.a<? super T> aVar) {
    }
}
