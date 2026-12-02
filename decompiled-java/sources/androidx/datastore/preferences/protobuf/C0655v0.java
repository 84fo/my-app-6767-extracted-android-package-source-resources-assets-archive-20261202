package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0655v0<T> implements InterfaceC0612g1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0644r0 f2817a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0633n1<?, ?> f2818b;

    /* JADX INFO: renamed from: c */
    public final boolean f2819c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0637p<?> f2820d;

    public C0655v0(AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0644r0 interfaceC0644r0) {
        this.f2818b = abstractC0633n1;
        this.f2819c = abstractC0637p.mo3177e(interfaceC0644r0);
        this.f2820d = abstractC0637p;
        this.f2817a = interfaceC0644r0;
    }

    /* JADX INFO: renamed from: j */
    private <UT, UB> int m3404j(AbstractC0633n1<UT, UB> abstractC0633n1, T t8) {
        return abstractC0633n1.mo3138i(abstractC0633n1.mo3136g(t8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    private <UT, UB, ET extends C0649t.b<ET>> void m3405k(AbstractC0633n1<UT, UB> abstractC0633n1, AbstractC0637p<ET> abstractC0637p, T t8, InterfaceC0609f1 interfaceC0609f1, C0634o c0634o) throws Throwable {
        AbstractC0633n1<UT, UB> abstractC0633n2;
        UB ubMo3135f = abstractC0633n1.mo3135f(t8);
        Object objMo3176d = abstractC0637p.mo3176d(t8);
        while (interfaceC0609f1.mo2635A() != Integer.MAX_VALUE) {
            try {
                abstractC0633n2 = abstractC0633n1;
                AbstractC0637p<ET> abstractC0637p2 = abstractC0637p;
                InterfaceC0609f1 interfaceC0609f2 = interfaceC0609f1;
                C0634o c0634o2 = c0634o;
                try {
                    if (!m3407m(interfaceC0609f2, c0634o2, abstractC0637p2, objMo3176d, abstractC0633n2, ubMo3135f)) {
                        abstractC0633n2.mo3144o(t8, ubMo3135f);
                        return;
                    }
                    interfaceC0609f1 = interfaceC0609f2;
                    c0634o = c0634o2;
                    abstractC0637p = abstractC0637p2;
                    abstractC0633n1 = abstractC0633n2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    abstractC0633n2.mo3144o(t8, ubMo3135f);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                abstractC0633n2 = abstractC0633n1;
            }
        }
        abstractC0633n1.mo3144o(t8, ubMo3135f);
    }

    /* JADX INFO: renamed from: l */
    public static <T> C0655v0<T> m3406l(AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0644r0 interfaceC0644r0) {
        return new C0655v0<>(abstractC0633n1, abstractC0637p, interfaceC0644r0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: a */
    public void mo2707a(T t8, T t10) {
        C0618i1.m2815G(this.f2818b, t8, t10);
        if (this.f2819c) {
            C0618i1.m2813E(this.f2820d, t8, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: b */
    public void mo2708b(T t8) {
        this.f2818b.mo3139j(t8);
        this.f2820d.mo3178f(t8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: c */
    public final boolean mo2709c(T t8) {
        return this.f2820d.mo3175c(t8).m3323p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: d */
    public int mo2710d(T t8) {
        int iM3404j = m3404j(this.f2818b, t8);
        return this.f2819c ? iM3404j + this.f2820d.mo3175c(t8).m3318j() : iM3404j;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: e */
    public T mo2711e() {
        InterfaceC0644r0 interfaceC0644r0 = this.f2817a;
        return interfaceC0644r0 instanceof AbstractC0658x ? (T) ((AbstractC0658x) interfaceC0644r0).m3428O() : (T) interfaceC0644r0.mo3266e().mo3270d();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: f */
    public int mo2712f(T t8) {
        int iHashCode = this.f2818b.mo3136g(t8).hashCode();
        return this.f2819c ? (iHashCode * 53) + this.f2820d.mo3175c(t8).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: g */
    public boolean mo2713g(T t8, T t10) {
        if (!this.f2818b.mo3136g(t8).equals(this.f2818b.mo3136g(t10))) {
            return false;
        }
        if (this.f2819c) {
            return this.f2820d.mo3175c(t8).equals(this.f2820d.mo3175c(t10));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: h */
    public void mo2714h(T t8, InterfaceC0609f1 interfaceC0609f1, C0634o c0634o) throws Throwable {
        m3405k(this.f2818b, this.f2820d, t8, interfaceC0609f1, c0634o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: i */
    public void mo2715i(T t8, InterfaceC0651t1 interfaceC0651t1) {
        Iterator itM3324t = this.f2820d.mo3175c(t8).m3324t();
        while (itM3324t.hasNext()) {
            Map.Entry entry = (Map.Entry) itM3324t.next();
            C0649t.b bVar = (C0649t.b) entry.getKey();
            if (bVar.mo3332j() != C0648s1.c.MESSAGE || bVar.mo3330f() || bVar.mo3333l()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C0599c0.b) {
                interfaceC0651t1.mo3044b(bVar.getNumber(), ((C0599c0.b) entry).m2601a().m2614e());
            } else {
                interfaceC0651t1.mo3044b(bVar.getNumber(), entry.getValue());
            }
        }
        m3408n(this.f2818b, t8, interfaceC0651t1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final <UT, UB, ET extends C0649t.b<ET>> boolean m3407m(InterfaceC0609f1 interfaceC0609f1, C0634o c0634o, AbstractC0637p<ET> abstractC0637p, C0649t<ET> c0649t, AbstractC0633n1<UT, UB> abstractC0633n1, UB ub) throws C0593a0 {
        int iMo2651a = interfaceC0609f1.mo2651a();
        int iMo2658h = 0;
        if (iMo2651a != C0648s1.f2685a) {
            if (C0648s1.m3298b(iMo2651a) != 2) {
                return interfaceC0609f1.mo2638D();
            }
            Object objMo3174b = abstractC0637p.mo3174b(c0634o, this.f2817a, C0648s1.m3297a(iMo2651a));
            if (objMo3174b == null) {
                return abstractC0633n1.m3142m(ub, interfaceC0609f1, 0);
            }
            abstractC0637p.mo3180h(interfaceC0609f1, objMo3174b, c0634o, c0649t);
            return true;
        }
        Object objMo3174b2 = null;
        AbstractC0610g abstractC0610gMo2665o = null;
        while (interfaceC0609f1.mo2635A() != Integer.MAX_VALUE) {
            int iMo2651a2 = interfaceC0609f1.mo2651a();
            if (iMo2651a2 == C0648s1.f2687c) {
                iMo2658h = interfaceC0609f1.mo2658h();
                objMo3174b2 = abstractC0637p.mo3174b(c0634o, this.f2817a, iMo2658h);
            } else if (iMo2651a2 == C0648s1.f2688d) {
                if (objMo3174b2 != null) {
                    abstractC0637p.mo3180h(interfaceC0609f1, objMo3174b2, c0634o, c0649t);
                } else {
                    abstractC0610gMo2665o = interfaceC0609f1.mo2665o();
                }
            } else if (!interfaceC0609f1.mo2638D()) {
                break;
            }
        }
        if (interfaceC0609f1.mo2651a() != C0648s1.f2686b) {
            throw C0593a0.m2578b();
        }
        if (abstractC0610gMo2665o != null) {
            if (objMo3174b2 != null) {
                abstractC0637p.mo3181i(abstractC0610gMo2665o, objMo3174b2, c0634o, c0649t);
            } else {
                abstractC0633n1.mo3133d(ub, iMo2658h, abstractC0610gMo2665o);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final <UT, UB> void m3408n(AbstractC0633n1<UT, UB> abstractC0633n1, T t8, InterfaceC0651t1 interfaceC0651t1) {
        abstractC0633n1.mo3148s(abstractC0633n1.mo3136g(t8), interfaceC0651t1);
    }
}
