package androidx.p637lifecycle;

import java.util.Iterator;
import java.util.Map;
import p432s.C10852b;

/* JADX INFO: renamed from: androidx.lifecycle.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C0679b0<T> extends C0685d0<T> {

    /* JADX INFO: renamed from: l */
    public C10852b<AbstractC0676a0<?>, a<?>> f2966l = new C10852b<>();

    /* JADX INFO: renamed from: androidx.lifecycle.b0$a */
    public static class a<V> implements InterfaceC0688e0<V> {

        /* JADX INFO: renamed from: a */
        public final AbstractC0676a0<V> f2967a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0688e0<? super V> f2968b;

        /* JADX INFO: renamed from: c */
        public int f2969c = -1;

        public a(AbstractC0676a0<V> abstractC0676a0, InterfaceC0688e0<? super V> interfaceC0688e0) {
            this.f2967a = abstractC0676a0;
            this.f2968b = interfaceC0688e0;
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: a */
        public void mo3623a(V v8) {
            if (this.f2969c != this.f2967a.m3593g()) {
                this.f2969c = this.f2967a.m3593g();
                this.f2968b.mo3623a(v8);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m3624b() {
            this.f2967a.m3596j(this);
        }

        /* JADX INFO: renamed from: c */
        public void m3625c() {
            this.f2967a.mo3600n(this);
        }
    }

    @Override // androidx.p637lifecycle.AbstractC0676a0
    /* JADX INFO: renamed from: k */
    public void mo3597k() {
        Iterator<Map.Entry<AbstractC0676a0<?>, a<?>>> it = this.f2966l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m3624b();
        }
    }

    @Override // androidx.p637lifecycle.AbstractC0676a0
    /* JADX INFO: renamed from: l */
    public void mo3598l() {
        Iterator<Map.Entry<AbstractC0676a0<?>, a<?>>> it = this.f2966l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m3625c();
        }
    }

    /* JADX INFO: renamed from: p */
    public <S> void m3621p(AbstractC0676a0<S> abstractC0676a0, InterfaceC0688e0<? super S> interfaceC0688e0) {
        if (abstractC0676a0 == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(abstractC0676a0, interfaceC0688e0);
        a<?> aVarMo42755f = this.f2966l.mo42755f(abstractC0676a0, aVar);
        if (aVarMo42755f != null && aVarMo42755f.f2968b != interfaceC0688e0) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarMo42755f == null && m3594h()) {
            aVar.m3624b();
        }
    }

    /* JADX INFO: renamed from: q */
    public <S> void m3622q(AbstractC0676a0<S> abstractC0676a0) {
        a<?> aVarMo42756g = this.f2966l.mo42756g(abstractC0676a0);
        if (aVarMo42756g != null) {
            aVarMo42756g.m3625c();
        }
    }
}
