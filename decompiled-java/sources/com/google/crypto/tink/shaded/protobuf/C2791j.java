package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C2791j implements InterfaceC2781f1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2788i f10965a;

    /* JADX INFO: renamed from: b */
    public int f10966b;

    /* JADX INFO: renamed from: c */
    public int f10967c;

    /* JADX INFO: renamed from: d */
    public int f10968d = 0;

    public C2791j(AbstractC2788i abstractC2788i) {
        AbstractC2788i abstractC2788i2 = (AbstractC2788i) C2765a0.m13737b(abstractC2788i, "input");
        this.f10965a = abstractC2788i2;
        abstractC2788i2.f10941d = this;
    }

    /* JADX INFO: renamed from: Q */
    public static C2791j m14063Q(AbstractC2788i abstractC2788i) {
        C2791j c2791j = abstractC2788i.f10941d;
        return c2791j != null ? c2791j : new C2791j(abstractC2788i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: A */
    public int mo13851A() {
        int i10 = this.f10968d;
        if (i10 != 0) {
            this.f10966b = i10;
            this.f10968d = 0;
        } else {
            this.f10966b = this.f10965a.mo13947C();
        }
        int i11 = this.f10966b;
        if (i11 == 0 || i11 == this.f10967c) {
            return Integer.MAX_VALUE;
        }
        return C2820s1.m14536a(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: B */
    public void mo13852B(List<String> list) throws C2768b0.a {
        m14068V(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: C */
    public void mo13853C(List<Float> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2828w)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 2) {
                int iMo13948D = this.f10965a.mo13948D();
                m14071Y(iMo13948D);
                int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
                do {
                    list.add(Float.valueOf(this.f10965a.mo13964t()));
                } while (this.f10965a.mo13954e() < iMo13954e);
                return;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            do {
                list.add(Float.valueOf(this.f10965a.mo13964t()));
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C = this.f10965a.mo13947C();
                }
            } while (iMo13947C == this.f10966b);
            this.f10968d = iMo13947C;
            return;
        }
        C2828w c2828w = (C2828w) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 2) {
            int iMo13948D2 = this.f10965a.mo13948D();
            m14071Y(iMo13948D2);
            int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
            do {
                c2828w.m14649d(this.f10965a.mo13964t());
            } while (this.f10965a.mo13954e() < iMo13954e2);
            return;
        }
        if (iM14537b2 != 5) {
            throw C2768b0.m13757e();
        }
        do {
            c2828w.m14649d(this.f10965a.mo13964t());
            if (this.f10965a.mo13955f()) {
                return;
            } else {
                iMo13947C2 = this.f10965a.mo13947C();
            }
        } while (iMo13947C2 == this.f10966b);
        this.f10968d = iMo13947C2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: D */
    public boolean mo13854D() {
        int i10;
        if (this.f10965a.mo13955f() || (i10 = this.f10966b) == this.f10967c) {
            return false;
        }
        return this.f10965a.mo13950F(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: E */
    public int mo13855E() throws C2768b0.a {
        m14070X(5);
        return this.f10965a.mo13967w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: F */
    public void mo13856F(List<AbstractC2785h> list) throws C2768b0.a {
        int iMo13947C;
        if (C2820s1.m14537b(this.f10966b) != 2) {
            throw C2768b0.m13757e();
        }
        do {
            list.add(mo13881o());
            if (this.f10965a.mo13955f()) {
                return;
            } else {
                iMo13947C = this.f10965a.mo13947C();
            }
        } while (iMo13947C == this.f10966b);
        this.f10968d = iMo13947C;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: G */
    public void mo13857G(List<Double> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2800m)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 1) {
                do {
                    list.add(Double.valueOf(this.f10965a.mo13960p()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13948D = this.f10965a.mo13948D();
            m14072Z(iMo13948D);
            int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
            do {
                list.add(Double.valueOf(this.f10965a.mo13960p()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            return;
        }
        C2800m c2800m = (C2800m) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 1) {
            do {
                c2800m.m14321d(this.f10965a.mo13960p());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13948D2 = this.f10965a.mo13948D();
        m14072Z(iMo13948D2);
        int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
        do {
            c2800m.m14321d(this.f10965a.mo13960p());
        } while (this.f10965a.mo13954e() < iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: H */
    public long mo13858H() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13966v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: I */
    public String mo13859I() throws C2768b0.a {
        m14070X(2);
        return this.f10965a.mo13946B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: J */
    public <T> void mo13860J(T t8, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0.a {
        m14070X(3);
        m14064R(t8, interfaceC2784g1, c2809p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    @Deprecated
    /* JADX INFO: renamed from: K */
    public <T> T mo13861K(Class<T> cls, C2809p c2809p) throws C2768b0.a {
        m14070X(3);
        return (T) m14066T(C2772c1.m13769a().m13771c(cls), c2809p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: L */
    public <K, V> void mo13862L(Map<K, V> map, C2798l0.a<K, V> aVar, C2809p c2809p) throws C2768b0.a {
        m14070X(2);
        this.f10965a.mo13957m(this.f10965a.mo13948D());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: M */
    public <T> void mo13863M(T t8, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0 {
        m14070X(2);
        m14065S(t8, interfaceC2784g1, c2809p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: N */
    public <T> void mo13864N(List<T> list, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0.a {
        int iMo13947C;
        if (C2820s1.m14537b(this.f10966b) != 2) {
            throw C2768b0.m13757e();
        }
        int i10 = this.f10966b;
        do {
            list.add(m14067U(interfaceC2784g1, c2809p));
            if (this.f10965a.mo13955f() || this.f10968d != 0) {
                return;
            } else {
                iMo13947C = this.f10965a.mo13947C();
            }
        } while (iMo13947C == i10);
        this.f10968d = iMo13947C;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: O */
    public <T> T mo13865O(Class<T> cls, C2809p c2809p) throws C2768b0.a {
        m14070X(2);
        return (T) m14067U(C2772c1.m13769a().m13771c(cls), c2809p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    @Deprecated
    /* JADX INFO: renamed from: P */
    public <T> void mo13866P(List<T> list, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0.a {
        int iMo13947C;
        if (C2820s1.m14537b(this.f10966b) != 3) {
            throw C2768b0.m13757e();
        }
        int i10 = this.f10966b;
        do {
            list.add(m14066T(interfaceC2784g1, c2809p));
            if (this.f10965a.mo13955f() || this.f10968d != 0) {
                return;
            } else {
                iMo13947C = this.f10965a.mo13947C();
            }
        } while (iMo13947C == i10);
        this.f10968d = iMo13947C;
    }

    /* JADX INFO: renamed from: R */
    public final <T> void m14064R(T t8, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) {
        int i10 = this.f10967c;
        this.f10967c = C2820s1.m14538c(C2820s1.m14536a(this.f10966b), 4);
        try {
            interfaceC2784g1.mo13905i(t8, this, c2809p);
            if (this.f10966b != this.f10967c) {
                throw C2768b0.m13760h();
            }
            this.f10967c = i10;
        } catch (Throwable th2) {
            this.f10967c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: S */
    public final <T> void m14065S(T t8, InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0 {
        int iMo13948D = this.f10965a.mo13948D();
        AbstractC2788i abstractC2788i = this.f10965a;
        if (abstractC2788i.f10938a >= abstractC2788i.f10939b) {
            throw C2768b0.m13761i();
        }
        int iMo13957m = abstractC2788i.mo13957m(iMo13948D);
        this.f10965a.f10938a++;
        interfaceC2784g1.mo13905i(t8, this, c2809p);
        this.f10965a.mo13952a(0);
        AbstractC2788i abstractC2788i2 = this.f10965a;
        abstractC2788i2.f10938a--;
        abstractC2788i2.mo13956l(iMo13957m);
    }

    /* JADX INFO: renamed from: T */
    public final <T> T m14066T(InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) {
        T tMo13901e = interfaceC2784g1.mo13901e();
        m14064R(tMo13901e, interfaceC2784g1, c2809p);
        interfaceC2784g1.mo13898b(tMo13901e);
        return tMo13901e;
    }

    /* JADX INFO: renamed from: U */
    public final <T> T m14067U(InterfaceC2784g1<T> interfaceC2784g1, C2809p c2809p) throws C2768b0 {
        T tMo13901e = interfaceC2784g1.mo13901e();
        m14065S(tMo13901e, interfaceC2784g1, c2809p);
        interfaceC2784g1.mo13898b(tMo13901e);
        return tMo13901e;
    }

    /* JADX INFO: renamed from: V */
    public void m14068V(List<String> list, boolean z10) throws C2768b0.a {
        int iMo13947C;
        int iMo13947C2;
        if (C2820s1.m14537b(this.f10966b) != 2) {
            throw C2768b0.m13757e();
        }
        if (!(list instanceof InterfaceC2780f0) || z10) {
            do {
                list.add(z10 ? mo13859I() : mo13892z());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C = this.f10965a.mo13947C();
                }
            } while (iMo13947C == this.f10966b);
            this.f10968d = iMo13947C;
            return;
        }
        InterfaceC2780f0 interfaceC2780f0 = (InterfaceC2780f0) list;
        do {
            interfaceC2780f0.m13849T2(mo13881o());
            if (this.f10965a.mo13955f()) {
                return;
            } else {
                iMo13947C2 = this.f10965a.mo13947C();
            }
        } while (iMo13947C2 == this.f10966b);
        this.f10968d = iMo13947C2;
    }

    /* JADX INFO: renamed from: W */
    public final void m14069W(int i10) throws C2768b0 {
        if (this.f10965a.mo13954e() != i10) {
            throw C2768b0.m13763m();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m14070X(int i10) throws C2768b0.a {
        if (C2820s1.m14537b(this.f10966b) != i10) {
            throw C2768b0.m13757e();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m14071Y(int i10) throws C2768b0 {
        if ((i10 & 3) != 0) {
            throw C2768b0.m13760h();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m14072Z(int i10) throws C2768b0 {
        if ((i10 & 7) != 0) {
            throw C2768b0.m13760h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: a */
    public int mo13867a() {
        return this.f10966b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: b */
    public long mo13868b() throws C2768b0.a {
        m14070X(1);
        return this.f10965a.mo13963s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: c */
    public void mo13869c(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 2) {
                int iMo13948D = this.f10965a.mo13948D();
                m14071Y(iMo13948D);
                int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13967w()));
                } while (this.f10965a.mo13954e() < iMo13954e);
                return;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            do {
                list.add(Integer.valueOf(this.f10965a.mo13967w()));
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C = this.f10965a.mo13947C();
                }
            } while (iMo13947C == this.f10966b);
            this.f10968d = iMo13947C;
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 2) {
            int iMo13948D2 = this.f10965a.mo13948D();
            m14071Y(iMo13948D2);
            int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
            do {
                c2834z.m14720d(this.f10965a.mo13967w());
            } while (this.f10965a.mo13954e() < iMo13954e2);
            return;
        }
        if (iM14537b2 != 5) {
            throw C2768b0.m13757e();
        }
        do {
            c2834z.m14720d(this.f10965a.mo13967w());
            if (this.f10965a.mo13955f()) {
                return;
            } else {
                iMo13947C2 = this.f10965a.mo13947C();
            }
        } while (iMo13947C2 == this.f10966b);
        this.f10968d = iMo13947C2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: d */
    public void mo13870d(List<Long> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2792j0)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Long.valueOf(this.f10965a.mo13970z()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Long.valueOf(this.f10965a.mo13970z()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2792j0.m14078e(this.f10965a.mo13970z());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2792j0.m14078e(this.f10965a.mo13970z());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: e */
    public boolean mo13871e() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13958n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: f */
    public long mo13872f() throws C2768b0.a {
        m14070X(1);
        return this.f10965a.mo13968x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: g */
    public void mo13873g(List<Long> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2792j0)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Long.valueOf(this.f10965a.mo13949E()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Long.valueOf(this.f10965a.mo13949E()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2792j0.m14078e(this.f10965a.mo13949E());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2792j0.m14078e(this.f10965a.mo13949E());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: h */
    public int mo13874h() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13948D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: i */
    public void mo13875i(List<Long> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2792j0)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Long.valueOf(this.f10965a.mo13966v()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Long.valueOf(this.f10965a.mo13966v()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2792j0.m14078e(this.f10965a.mo13966v());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2792j0.m14078e(this.f10965a.mo13966v());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: j */
    public void mo13876j(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13961q()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Integer.valueOf(this.f10965a.mo13961q()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2834z.m14720d(this.f10965a.mo13961q());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2834z.m14720d(this.f10965a.mo13961q());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: k */
    public int mo13877k() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13961q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: l */
    public int mo13878l() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13969y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: m */
    public void mo13879m(List<Boolean> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2779f)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f10965a.mo13958n()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Boolean.valueOf(this.f10965a.mo13958n()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2779f c2779f = (C2779f) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2779f.m13840e(this.f10965a.mo13958n());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2779f.m13840e(this.f10965a.mo13958n());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: n */
    public void mo13880n(List<String> list) throws C2768b0.a {
        m14068V(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: o */
    public AbstractC2785h mo13881o() throws C2768b0.a {
        m14070X(2);
        return this.f10965a.mo13959o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: p */
    public int mo13882p() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13965u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: q */
    public void mo13883q(List<Long> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2792j0)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 1) {
                do {
                    list.add(Long.valueOf(this.f10965a.mo13963s()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13948D = this.f10965a.mo13948D();
            m14072Z(iMo13948D);
            int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
            do {
                list.add(Long.valueOf(this.f10965a.mo13963s()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            return;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 1) {
            do {
                c2792j0.m14078e(this.f10965a.mo13963s());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13948D2 = this.f10965a.mo13948D();
        m14072Z(iMo13948D2);
        int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
        do {
            c2792j0.m14078e(this.f10965a.mo13963s());
        } while (this.f10965a.mo13954e() < iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: r */
    public void mo13884r(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13969y()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Integer.valueOf(this.f10965a.mo13969y()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2834z.m14720d(this.f10965a.mo13969y());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2834z.m14720d(this.f10965a.mo13969y());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    public double readDouble() throws C2768b0.a {
        m14070X(1);
        return this.f10965a.mo13960p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    public float readFloat() throws C2768b0.a {
        m14070X(5);
        return this.f10965a.mo13964t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: s */
    public long mo13885s() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13949E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: t */
    public void mo13886t(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13948D()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Integer.valueOf(this.f10965a.mo13948D()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2834z.m14720d(this.f10965a.mo13948D());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2834z.m14720d(this.f10965a.mo13948D());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: u */
    public int mo13887u() throws C2768b0.a {
        m14070X(5);
        return this.f10965a.mo13962r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: v */
    public void mo13888v(List<Long> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2792j0)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 1) {
                do {
                    list.add(Long.valueOf(this.f10965a.mo13968x()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13948D = this.f10965a.mo13948D();
            m14072Z(iMo13948D);
            int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
            do {
                list.add(Long.valueOf(this.f10965a.mo13968x()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            return;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 1) {
            do {
                c2792j0.m14078e(this.f10965a.mo13968x());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13948D2 = this.f10965a.mo13948D();
        m14072Z(iMo13948D2);
        int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
        do {
            c2792j0.m14078e(this.f10965a.mo13968x());
        } while (this.f10965a.mo13954e() < iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: w */
    public void mo13889w(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 0) {
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13965u()));
                    if (this.f10965a.mo13955f()) {
                        return;
                    } else {
                        iMo13947C = this.f10965a.mo13947C();
                    }
                } while (iMo13947C == this.f10966b);
                this.f10968d = iMo13947C;
                return;
            }
            if (iM14537b != 2) {
                throw C2768b0.m13757e();
            }
            int iMo13954e = this.f10965a.mo13954e() + this.f10965a.mo13948D();
            do {
                list.add(Integer.valueOf(this.f10965a.mo13965u()));
            } while (this.f10965a.mo13954e() < iMo13954e);
            m14069W(iMo13954e);
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 0) {
            do {
                c2834z.m14720d(this.f10965a.mo13965u());
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C2 = this.f10965a.mo13947C();
                }
            } while (iMo13947C2 == this.f10966b);
            this.f10968d = iMo13947C2;
            return;
        }
        if (iM14537b2 != 2) {
            throw C2768b0.m13757e();
        }
        int iMo13954e2 = this.f10965a.mo13954e() + this.f10965a.mo13948D();
        do {
            c2834z.m14720d(this.f10965a.mo13965u());
        } while (this.f10965a.mo13954e() < iMo13954e2);
        m14069W(iMo13954e2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: x */
    public void mo13890x(List<Integer> list) throws C2768b0 {
        int iMo13947C;
        int iMo13947C2;
        if (!(list instanceof C2834z)) {
            int iM14537b = C2820s1.m14537b(this.f10966b);
            if (iM14537b == 2) {
                int iMo13948D = this.f10965a.mo13948D();
                m14071Y(iMo13948D);
                int iMo13954e = this.f10965a.mo13954e() + iMo13948D;
                do {
                    list.add(Integer.valueOf(this.f10965a.mo13962r()));
                } while (this.f10965a.mo13954e() < iMo13954e);
                return;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            do {
                list.add(Integer.valueOf(this.f10965a.mo13962r()));
                if (this.f10965a.mo13955f()) {
                    return;
                } else {
                    iMo13947C = this.f10965a.mo13947C();
                }
            } while (iMo13947C == this.f10966b);
            this.f10968d = iMo13947C;
            return;
        }
        C2834z c2834z = (C2834z) list;
        int iM14537b2 = C2820s1.m14537b(this.f10966b);
        if (iM14537b2 == 2) {
            int iMo13948D2 = this.f10965a.mo13948D();
            m14071Y(iMo13948D2);
            int iMo13954e2 = this.f10965a.mo13954e() + iMo13948D2;
            do {
                c2834z.m14720d(this.f10965a.mo13962r());
            } while (this.f10965a.mo13954e() < iMo13954e2);
            return;
        }
        if (iM14537b2 != 5) {
            throw C2768b0.m13757e();
        }
        do {
            c2834z.m14720d(this.f10965a.mo13962r());
            if (this.f10965a.mo13955f()) {
                return;
            } else {
                iMo13947C2 = this.f10965a.mo13947C();
            }
        } while (iMo13947C2 == this.f10966b);
        this.f10968d = iMo13947C2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: y */
    public long mo13891y() throws C2768b0.a {
        m14070X(0);
        return this.f10965a.mo13970z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1
    /* JADX INFO: renamed from: z */
    public String mo13892z() throws C2768b0.a {
        m14070X(2);
        return this.f10965a.mo13945A();
    }
}
