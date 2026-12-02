package p297n0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p144g0.C5555r1;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: n0.i3 */
/* JADX INFO: loaded from: classes.dex */
public final class C8491i3 {

    /* JADX INFO: renamed from: b */
    public static final C8485h3 f32454b = C8485h3.m34860b();

    /* JADX INFO: renamed from: c */
    public static final C8491i3 f32455c = new C8491i3();

    /* JADX INFO: renamed from: a */
    public final C8572y2<C8485h3> f32456a = C8572y2.m35264l(f32454b);

    /* JADX INFO: renamed from: n0.i3$a */
    public static class a<T> implements InterfaceC8443a3.a<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC12772a<T> f32457a;

        public a(InterfaceC12772a<T> interfaceC12772a) {
            this.f32457a = interfaceC12772a;
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: a */
        public void mo1613a(T t8) {
            this.f32457a.accept(t8);
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(Throwable th2) {
            C5555r1.m25292d("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8491i3 m34909b() {
        return f32455c;
    }

    /* JADX INFO: renamed from: a */
    public C8485h3 m34910a() {
        try {
            return this.f32456a.mo32253b().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34911c(Executor executor, InterfaceC12772a<C8485h3> interfaceC12772a) {
        this.f32456a.mo32254c(executor, new a(interfaceC12772a));
    }

    /* JADX INFO: renamed from: d */
    public void m34912d(C8485h3 c8485h3) {
        this.f32456a.m35266k(c8485h3);
    }
}
