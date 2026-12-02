package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2829w0<T> implements InterfaceC2784g1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2819s0 f11199a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2805n1<?, ?> f11200b;

    /* JADX INFO: renamed from: c */
    public final boolean f11201c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2812q<?> f11202d;

    public C2829w0(AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2819s0 interfaceC2819s0) {
        this.f11200b = abstractC2805n1;
        this.f11201c = abstractC2812q.mo14417e(interfaceC2819s0);
        this.f11202d = abstractC2812q;
        this.f11199a = interfaceC2819s0;
    }

    /* JADX INFO: renamed from: k */
    private <UT, UB> int m14657k(AbstractC2805n1<UT, UB> abstractC2805n1, T t8) {
        return abstractC2805n1.mo14357i(abstractC2805n1.mo14355g(t8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    private <UT, UB, ET extends C2824u.b<ET>> void m14658l(AbstractC2805n1<UT, UB> abstractC2805n1, AbstractC2812q<ET> abstractC2812q, T t8, InterfaceC2781f1 interfaceC2781f1, C2809p c2809p) throws Throwable {
        AbstractC2805n1<UT, UB> abstractC2805n2;
        UB ubMo14354f = abstractC2805n1.mo14354f(t8);
        Object objMo14416d = abstractC2812q.mo14416d(t8);
        while (interfaceC2781f1.mo13851A() != Integer.MAX_VALUE) {
            try {
                abstractC2805n2 = abstractC2805n1;
                AbstractC2812q<ET> abstractC2812q2 = abstractC2812q;
                InterfaceC2781f1 interfaceC2781f2 = interfaceC2781f1;
                C2809p c2809p2 = c2809p;
                try {
                    if (!m14660n(interfaceC2781f2, c2809p2, abstractC2812q2, objMo14416d, abstractC2805n2, ubMo14354f)) {
                        abstractC2805n2.mo14363o(t8, ubMo14354f);
                        return;
                    }
                    interfaceC2781f1 = interfaceC2781f2;
                    c2809p = c2809p2;
                    abstractC2812q = abstractC2812q2;
                    abstractC2805n1 = abstractC2805n2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    abstractC2805n2.mo14363o(t8, ubMo14354f);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                abstractC2805n2 = abstractC2805n1;
            }
        }
        abstractC2805n1.mo14363o(t8, ubMo14354f);
    }

    /* JADX INFO: renamed from: m */
    public static <T> C2829w0<T> m14659m(AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2819s0 interfaceC2819s0) {
        return new C2829w0<>(abstractC2805n1, abstractC2812q, interfaceC2819s0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: a */
    public void mo13897a(T t8, T t10) {
        C2790i1.m14013G(this.f11200b, t8, t10);
        if (this.f11201c) {
            C2790i1.m14011E(this.f11202d, t8, t10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: b */
    public void mo13898b(T t8) {
        this.f11200b.mo14358j(t8);
        this.f11202d.mo14418f(t8);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: c */
    public final boolean mo13899c(T t8) {
        return this.f11202d.mo14415c(t8).m14558o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: d */
    public int mo13900d(T t8) {
        int iM14657k = m14657k(this.f11200b, t8);
        return this.f11201c ? iM14657k + this.f11202d.mo14415c(t8).m14553j() : iM14657k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: e */
    public T mo13901e() {
        InterfaceC2819s0 interfaceC2819s0 = this.f11199a;
        return interfaceC2819s0 instanceof AbstractC2832y ? (T) ((AbstractC2832y) interfaceC2819s0).m14685P() : (T) interfaceC2819s0.mo8354e().mo8364d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: f */
    public int mo13902f(T t8) {
        int iHashCode = this.f11200b.mo14355g(t8).hashCode();
        return this.f11201c ? (iHashCode * 53) + this.f11202d.mo14415c(t8).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: g */
    public boolean mo13903g(T t8, T t10) {
        if (!this.f11200b.mo14355g(t8).equals(this.f11200b.mo14355g(t10))) {
            return false;
        }
        if (this.f11201c) {
            return this.f11202d.mo14415c(t8).equals(this.f11202d.mo14415c(t10));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: h */
    public void mo13904h(T t8, byte[] bArr, int i10, int i11, C2776e.b bVar) throws C2768b0 {
        int iM13793J;
        AbstractC2832y abstractC2832y = (AbstractC2832y) t8;
        C2808o1 c2808o1M14378k = abstractC2832y.unknownFields;
        if (c2808o1M14378k == C2808o1.m14374c()) {
            c2808o1M14378k = C2808o1.m14378k();
            abstractC2832y.unknownFields = c2808o1M14378k;
        }
        C2808o1 c2808o1 = c2808o1M14378k;
        C2824u<AbstractC2832y.d> c2824uM14709Z = ((AbstractC2832y.c) t8).m14709Z();
        AbstractC2832y.e eVar = null;
        while (i10 < i11) {
            int iM13793J2 = C2776e.m13793J(bArr, i10, bVar);
            int i12 = bVar.f10909a;
            if (i12 == C2820s1.f11064a) {
                int i13 = i11;
                C2776e.b bVar2 = bVar;
                int i14 = 0;
                AbstractC2785h abstractC2785h = null;
                while (true) {
                    if (iM13793J2 >= i13) {
                        iM13793J = iM13793J2;
                        break;
                    }
                    iM13793J = C2776e.m13793J(bArr, iM13793J2, bVar2);
                    int i15 = bVar2.f10909a;
                    int iM14536a = C2820s1.m14536a(i15);
                    int iM14537b = C2820s1.m14537b(i15);
                    if (iM14536a != 2) {
                        if (iM14536a == 3) {
                            if (eVar != null) {
                                iM13793J2 = C2776e.m13817q(C2772c1.m13769a().m13771c(eVar.m14713b().getClass()), bArr, iM13793J, i13, bVar2);
                                c2824uM14709Z.m14563x(eVar.f11213b, bVar2.f10911c);
                            } else if (iM14537b == 2) {
                                iM13793J2 = C2776e.m13803c(bArr, iM13793J, bVar2);
                                abstractC2785h = (AbstractC2785h) bVar2.f10911c;
                            }
                        }
                        if (i15 == C2820s1.f11065b) {
                            break;
                        } else {
                            iM13793J2 = C2776e.m13800Q(i15, bArr, iM13793J, i13, bVar2);
                        }
                    } else if (iM14537b == 0) {
                        iM13793J2 = C2776e.m13793J(bArr, iM13793J, bVar2);
                        i14 = bVar2.f10909a;
                        eVar = (AbstractC2832y.e) this.f11202d.mo14414b(bVar2.f10912d, this.f11199a, i14);
                    } else {
                        if (i15 == C2820s1.f11065b) {
                            break;
                            break;
                        }
                        iM13793J2 = C2776e.m13800Q(i15, bArr, iM13793J, i13, bVar2);
                    }
                }
                if (abstractC2785h != null) {
                    c2808o1.m14389n(C2820s1.m14538c(i14, 2), abstractC2785h);
                }
                i10 = iM13793J;
                i11 = i13;
                bVar = bVar2;
            } else if (C2820s1.m14537b(i12) == 2) {
                eVar = (AbstractC2832y.e) this.f11202d.mo14414b(bVar.f10912d, this.f11199a, C2820s1.m14536a(i12));
                if (eVar != null) {
                    i10 = C2776e.m13817q(C2772c1.m13769a().m13771c(eVar.m14713b().getClass()), bArr, iM13793J2, i11, bVar);
                    c2824uM14709Z.m14563x(eVar.f11213b, bVar.f10911c);
                } else {
                    i10 = C2776e.m13791H(i12, bArr, iM13793J2, i11, c2808o1, bVar);
                }
            } else {
                i10 = C2776e.m13800Q(i12, bArr, iM13793J2, i11, bVar);
            }
        }
        if (i10 != i11) {
            throw C2768b0.m13760h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: i */
    public void mo13905i(T t8, InterfaceC2781f1 interfaceC2781f1, C2809p c2809p) throws Throwable {
        m14658l(this.f11200b, this.f11202d, t8, interfaceC2781f1, c2809p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: j */
    public void mo13906j(T t8, InterfaceC2823t1 interfaceC2823t1) {
        Iterator itM14559s = this.f11202d.mo14415c(t8).m14559s();
        while (itM14559s.hasNext()) {
            Map.Entry entry = (Map.Entry) itM14559s.next();
            C2824u.b bVar = (C2824u.b) entry.getKey();
            if (bVar.mo14568j() != C2820s1.c.MESSAGE || bVar.mo14565f() || bVar.mo14569l()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C2774d0.b) {
                interfaceC2823t1.mo14265b(bVar.getNumber(), ((C2774d0.b) entry).m13777a().m13831e());
            } else {
                interfaceC2823t1.mo14265b(bVar.getNumber(), entry.getValue());
            }
        }
        m14661o(this.f11200b, t8, interfaceC2823t1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final <UT, UB, ET extends C2824u.b<ET>> boolean m14660n(InterfaceC2781f1 interfaceC2781f1, C2809p c2809p, AbstractC2812q<ET> abstractC2812q, C2824u<ET> c2824u, AbstractC2805n1<UT, UB> abstractC2805n1, UB ub) throws C2768b0 {
        int iMo13867a = interfaceC2781f1.mo13867a();
        int iMo13874h = 0;
        if (iMo13867a != C2820s1.f11064a) {
            if (C2820s1.m14537b(iMo13867a) != 2) {
                return interfaceC2781f1.mo13854D();
            }
            Object objMo14414b = abstractC2812q.mo14414b(c2809p, this.f11199a, C2820s1.m14536a(iMo13867a));
            if (objMo14414b == null) {
                return abstractC2805n1.m14361m(ub, interfaceC2781f1, 0);
            }
            abstractC2812q.mo14420h(interfaceC2781f1, objMo14414b, c2809p, c2824u);
            return true;
        }
        Object objMo14414b2 = null;
        AbstractC2785h abstractC2785hMo13881o = null;
        while (interfaceC2781f1.mo13851A() != Integer.MAX_VALUE) {
            int iMo13867a2 = interfaceC2781f1.mo13867a();
            if (iMo13867a2 == C2820s1.f11066c) {
                iMo13874h = interfaceC2781f1.mo13874h();
                objMo14414b2 = abstractC2812q.mo14414b(c2809p, this.f11199a, iMo13874h);
            } else if (iMo13867a2 == C2820s1.f11067d) {
                if (objMo14414b2 != null) {
                    abstractC2812q.mo14420h(interfaceC2781f1, objMo14414b2, c2809p, c2824u);
                } else {
                    abstractC2785hMo13881o = interfaceC2781f1.mo13881o();
                }
            } else if (!interfaceC2781f1.mo13854D()) {
                break;
            }
        }
        if (interfaceC2781f1.mo13867a() != C2820s1.f11065b) {
            throw C2768b0.m13754b();
        }
        if (abstractC2785hMo13881o != null) {
            if (objMo14414b2 != null) {
                abstractC2812q.mo14421i(abstractC2785hMo13881o, objMo14414b2, c2809p, c2824u);
            } else {
                abstractC2805n1.mo14352d(ub, iMo13874h, abstractC2785hMo13881o);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final <UT, UB> void m14661o(AbstractC2805n1<UT, UB> abstractC2805n1, T t8, InterfaceC2823t1 interfaceC2823t1) {
        abstractC2805n1.mo14367s(abstractC2805n1.mo14355g(t8), interfaceC2823t1);
    }
}
