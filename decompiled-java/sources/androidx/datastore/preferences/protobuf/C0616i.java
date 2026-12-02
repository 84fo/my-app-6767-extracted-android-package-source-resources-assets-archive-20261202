package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0616i implements InterfaceC0609f1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0613h f2578a;

    /* JADX INFO: renamed from: b */
    public int f2579b;

    /* JADX INFO: renamed from: c */
    public int f2580c;

    /* JADX INFO: renamed from: d */
    public int f2581d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2582a;

        static {
            int[] iArr = new int[C0648s1.b.values().length];
            f2582a = iArr;
            try {
                iArr[C0648s1.b.f2696j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2582a[C0648s1.b.f2700n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2582a[C0648s1.b.f2689c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2582a[C0648s1.b.f2702p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2582a[C0648s1.b.f2695i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2582a[C0648s1.b.f2694h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2582a[C0648s1.b.f2690d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2582a[C0648s1.b.f2693g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2582a[C0648s1.b.f2691e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2582a[C0648s1.b.f2699m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2582a[C0648s1.b.f2703q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2582a[C0648s1.b.f2704r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2582a[C0648s1.b.f2705s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2582a[C0648s1.b.f2706t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2582a[C0648s1.b.f2697k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f2582a[C0648s1.b.f2701o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f2582a[C0648s1.b.f2692f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C0616i(AbstractC0613h abstractC0613h) {
        AbstractC0613h abstractC0613h2 = (AbstractC0613h) C0662z.m3476b(abstractC0613h, "input");
        this.f2578a = abstractC0613h2;
        abstractC0613h2.f2557d = this;
    }

    /* JADX INFO: renamed from: Q */
    public static C0616i m2786Q(AbstractC0613h abstractC0613h) {
        C0616i c0616i = abstractC0613h.f2557d;
        return c0616i != null ? c0616i : new C0616i(abstractC0613h);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: A */
    public int mo2635A() {
        int i10 = this.f2581d;
        if (i10 != 0) {
            this.f2579b = i10;
            this.f2581d = 0;
        } else {
            this.f2579b = this.f2578a.mo2725C();
        }
        int i11 = this.f2579b;
        if (i11 == 0 || i11 == this.f2580c) {
            return Integer.MAX_VALUE;
        }
        return C0648s1.m3297a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: B */
    public void mo2636B(List<String> list) throws C0593a0.a {
        m2792W(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: C */
    public void mo2637C(List<Float> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0654v)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 2) {
                int iMo2726D = this.f2578a.mo2726D();
                m2795Z(iMo2726D);
                int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
                do {
                    list.add(Float.valueOf(this.f2578a.mo2742t()));
                } while (this.f2578a.mo2732e() < iMo2732e);
                return;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            do {
                list.add(Float.valueOf(this.f2578a.mo2742t()));
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C = this.f2578a.mo2725C();
                }
            } while (iMo2725C == this.f2579b);
            this.f2581d = iMo2725C;
            return;
        }
        C0654v c0654v = (C0654v) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 2) {
            int iMo2726D2 = this.f2578a.mo2726D();
            m2795Z(iMo2726D2);
            int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
            do {
                c0654v.m3402b(this.f2578a.mo2742t());
            } while (this.f2578a.mo2732e() < iMo2732e2);
            return;
        }
        if (iM3298b2 != 5) {
            throw C0593a0.m2581e();
        }
        do {
            c0654v.m3402b(this.f2578a.mo2742t());
            if (this.f2578a.mo2733f()) {
                return;
            } else {
                iMo2725C2 = this.f2578a.mo2725C();
            }
        } while (iMo2725C2 == this.f2579b);
        this.f2581d = iMo2725C2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: D */
    public boolean mo2638D() {
        int i10;
        if (this.f2578a.mo2733f() || (i10 = this.f2579b) == this.f2580c) {
            return false;
        }
        return this.f2578a.mo2728F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: E */
    public int mo2639E() throws C0593a0.a {
        m2794Y(5);
        return this.f2578a.mo2745w();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: F */
    public void mo2640F(List<AbstractC0610g> list) throws C0593a0.a {
        int iMo2725C;
        if (C0648s1.m3298b(this.f2579b) != 2) {
            throw C0593a0.m2581e();
        }
        do {
            list.add(mo2665o());
            if (this.f2578a.mo2733f()) {
                return;
            } else {
                iMo2725C = this.f2578a.mo2725C();
            }
        } while (iMo2725C == this.f2579b);
        this.f2581d = iMo2725C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: G */
    public void mo2641G(List<Double> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0625l)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 1) {
                do {
                    list.add(Double.valueOf(this.f2578a.mo2738p()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2726D = this.f2578a.mo2726D();
            m2796a0(iMo2726D);
            int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
            do {
                list.add(Double.valueOf(this.f2578a.mo2738p()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            return;
        }
        C0625l c0625l = (C0625l) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 1) {
            do {
                c0625l.m3099b(this.f2578a.mo2738p());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2726D2 = this.f2578a.mo2726D();
        m2796a0(iMo2726D2);
        int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
        do {
            c0625l.m3099b(this.f2578a.mo2738p());
        } while (this.f2578a.mo2732e() < iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: H */
    public long mo2642H() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2744v();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: I */
    public String mo2643I() throws C0593a0.a {
        m2794Y(2);
        return this.f2578a.mo2724B();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: J */
    public <T> void mo2644J(T t8, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0 {
        m2794Y(2);
        m2788S(t8, interfaceC0612g1, c0634o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: K */
    public <T> void mo2645K(List<T> list, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0.a {
        int iMo2725C;
        if (C0648s1.m3298b(this.f2579b) != 2) {
            throw C0593a0.m2581e();
        }
        int i10 = this.f2579b;
        do {
            list.add(m2791V(interfaceC0612g1, c0634o));
            if (this.f2578a.mo2733f() || this.f2581d != 0) {
                return;
            } else {
                iMo2725C = this.f2578a.mo2725C();
            }
        } while (iMo2725C == i10);
        this.f2581d = iMo2725C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: L */
    public <T> T mo2646L(Class<T> cls, C0634o c0634o) throws C0593a0.a {
        m2794Y(2);
        return (T) m2791V(C0600c1.m2603a().m2605c(cls), c0634o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    @Deprecated
    /* JADX INFO: renamed from: M */
    public <T> T mo2647M(Class<T> cls, C0634o c0634o) throws C0593a0.a {
        m2794Y(3);
        return (T) m2790U(C0600c1.m2603a().m2605c(cls), c0634o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: N */
    public <K, V> void mo2648N(Map<K, V> map, C0623k0.a<K, V> aVar, C0634o c0634o) throws C0593a0.a {
        m2794Y(2);
        int iMo2735m = this.f2578a.mo2735m(this.f2578a.mo2726D());
        Object objM2789T = aVar.f2630b;
        Object objM2789T2 = aVar.f2632d;
        while (true) {
            try {
                int iMo2635A = mo2635A();
                if (iMo2635A == Integer.MAX_VALUE || this.f2578a.mo2733f()) {
                    break;
                }
                if (iMo2635A == 1) {
                    objM2789T = m2789T(aVar.f2629a, null, null);
                } else if (iMo2635A != 2) {
                    try {
                        if (!mo2638D()) {
                            throw new C0593a0("Unable to parse map entry.");
                        }
                    } catch (C0593a0.a unused) {
                        if (!mo2638D()) {
                            throw new C0593a0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM2789T2 = m2789T(aVar.f2631c, aVar.f2632d.getClass(), c0634o);
                }
            } catch (Throwable th2) {
                this.f2578a.mo2734l(iMo2735m);
                throw th2;
            }
        }
        map.put(objM2789T, objM2789T2);
        this.f2578a.mo2734l(iMo2735m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: O */
    public <T> void mo2649O(T t8, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0.a {
        m2794Y(3);
        m2787R(t8, interfaceC0612g1, c0634o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    @Deprecated
    /* JADX INFO: renamed from: P */
    public <T> void mo2650P(List<T> list, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0.a {
        int iMo2725C;
        if (C0648s1.m3298b(this.f2579b) != 3) {
            throw C0593a0.m2581e();
        }
        int i10 = this.f2579b;
        do {
            list.add(m2790U(interfaceC0612g1, c0634o));
            if (this.f2578a.mo2733f() || this.f2581d != 0) {
                return;
            } else {
                iMo2725C = this.f2578a.mo2725C();
            }
        } while (iMo2725C == i10);
        this.f2581d = iMo2725C;
    }

    /* JADX INFO: renamed from: R */
    public final <T> void m2787R(T t8, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) {
        int i10 = this.f2580c;
        this.f2580c = C0648s1.m3299c(C0648s1.m3297a(this.f2579b), 4);
        try {
            interfaceC0612g1.mo2714h(t8, this, c0634o);
            if (this.f2579b != this.f2580c) {
                throw C0593a0.m2584h();
            }
            this.f2580c = i10;
        } catch (Throwable th2) {
            this.f2580c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: S */
    public final <T> void m2788S(T t8, InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0 {
        int iMo2726D = this.f2578a.mo2726D();
        AbstractC0613h abstractC0613h = this.f2578a;
        if (abstractC0613h.f2554a >= abstractC0613h.f2555b) {
            throw C0593a0.m2585i();
        }
        int iMo2735m = abstractC0613h.mo2735m(iMo2726D);
        this.f2578a.f2554a++;
        interfaceC0612g1.mo2714h(t8, this, c0634o);
        this.f2578a.mo2730a(0);
        AbstractC0613h abstractC0613h2 = this.f2578a;
        abstractC0613h2.f2554a--;
        abstractC0613h2.mo2734l(iMo2735m);
    }

    /* JADX INFO: renamed from: T */
    public final Object m2789T(C0648s1.b bVar, Class<?> cls, C0634o c0634o) {
        switch (a.f2582a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo2655e());
            case 2:
                return mo2665o();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo2661k());
            case 5:
                return Integer.valueOf(mo2671u());
            case 6:
                return Long.valueOf(mo2652b());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo2666p());
            case 9:
                return Long.valueOf(mo2642H());
            case 10:
                return mo2646L(cls, c0634o);
            case 11:
                return Integer.valueOf(mo2639E());
            case 12:
                return Long.valueOf(mo2656f());
            case 13:
                return Integer.valueOf(mo2662l());
            case 14:
                return Long.valueOf(mo2675y());
            case 15:
                return mo2643I();
            case 16:
                return Integer.valueOf(mo2658h());
            case 17:
                return Long.valueOf(mo2669s());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: U */
    public final <T> T m2790U(InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) {
        T tMo2711e = interfaceC0612g1.mo2711e();
        m2787R(tMo2711e, interfaceC0612g1, c0634o);
        interfaceC0612g1.mo2708b(tMo2711e);
        return tMo2711e;
    }

    /* JADX INFO: renamed from: V */
    public final <T> T m2791V(InterfaceC0612g1<T> interfaceC0612g1, C0634o c0634o) throws C0593a0 {
        T tMo2711e = interfaceC0612g1.mo2711e();
        m2788S(tMo2711e, interfaceC0612g1, c0634o);
        interfaceC0612g1.mo2708b(tMo2711e);
        return tMo2711e;
    }

    /* JADX INFO: renamed from: W */
    public void m2792W(List<String> list, boolean z10) throws C0593a0.a {
        int iMo2725C;
        int iMo2725C2;
        if (C0648s1.m3298b(this.f2579b) != 2) {
            throw C0593a0.m2581e();
        }
        if (!(list instanceof InterfaceC0605e0) || z10) {
            do {
                list.add(z10 ? mo2643I() : mo2676z());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C = this.f2578a.mo2725C();
                }
            } while (iMo2725C == this.f2579b);
            this.f2581d = iMo2725C;
            return;
        }
        InterfaceC0605e0 interfaceC0605e0 = (InterfaceC0605e0) list;
        do {
            interfaceC0605e0.m2623i2(mo2665o());
            if (this.f2578a.mo2733f()) {
                return;
            } else {
                iMo2725C2 = this.f2578a.mo2725C();
            }
        } while (iMo2725C2 == this.f2579b);
        this.f2581d = iMo2725C2;
    }

    /* JADX INFO: renamed from: X */
    public final void m2793X(int i10) throws C0593a0 {
        if (this.f2578a.mo2732e() != i10) {
            throw C0593a0.m2587m();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m2794Y(int i10) throws C0593a0.a {
        if (C0648s1.m3298b(this.f2579b) != i10) {
            throw C0593a0.m2581e();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m2795Z(int i10) throws C0593a0 {
        if ((i10 & 3) != 0) {
            throw C0593a0.m2584h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: a */
    public int mo2651a() {
        return this.f2579b;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m2796a0(int i10) throws C0593a0 {
        if ((i10 & 7) != 0) {
            throw C0593a0.m2584h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: b */
    public long mo2652b() throws C0593a0.a {
        m2794Y(1);
        return this.f2578a.mo2741s();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: c */
    public void mo2653c(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 2) {
                int iMo2726D = this.f2578a.mo2726D();
                m2795Z(iMo2726D);
                int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2745w()));
                } while (this.f2578a.mo2732e() < iMo2732e);
                return;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            do {
                list.add(Integer.valueOf(this.f2578a.mo2745w()));
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C = this.f2578a.mo2725C();
                }
            } while (iMo2725C == this.f2579b);
            this.f2581d = iMo2725C;
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 2) {
            int iMo2726D2 = this.f2578a.mo2726D();
            m2795Z(iMo2726D2);
            int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
            do {
                c0660y.m3464d(this.f2578a.mo2745w());
            } while (this.f2578a.mo2732e() < iMo2732e2);
            return;
        }
        if (iM3298b2 != 5) {
            throw C0593a0.m2581e();
        }
        do {
            c0660y.m3464d(this.f2578a.mo2745w());
            if (this.f2578a.mo2733f()) {
                return;
            } else {
                iMo2725C2 = this.f2578a.mo2725C();
            }
        } while (iMo2725C2 == this.f2579b);
        this.f2581d = iMo2725C2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: d */
    public void mo2654d(List<Long> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0617i0)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Long.valueOf(this.f2578a.mo2748z()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Long.valueOf(this.f2578a.mo2748z()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0617i0.m2802e(this.f2578a.mo2748z());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0617i0.m2802e(this.f2578a.mo2748z());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: e */
    public boolean mo2655e() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2736n();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: f */
    public long mo2656f() throws C0593a0.a {
        m2794Y(1);
        return this.f2578a.mo2746x();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: g */
    public void mo2657g(List<Long> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0617i0)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Long.valueOf(this.f2578a.mo2727E()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Long.valueOf(this.f2578a.mo2727E()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0617i0.m2802e(this.f2578a.mo2727E());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0617i0.m2802e(this.f2578a.mo2727E());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: h */
    public int mo2658h() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2726D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: i */
    public void mo2659i(List<Long> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0617i0)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Long.valueOf(this.f2578a.mo2744v()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Long.valueOf(this.f2578a.mo2744v()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0617i0.m2802e(this.f2578a.mo2744v());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0617i0.m2802e(this.f2578a.mo2744v());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: j */
    public void mo2660j(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2739q()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Integer.valueOf(this.f2578a.mo2739q()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0660y.m3464d(this.f2578a.mo2739q());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0660y.m3464d(this.f2578a.mo2739q());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: k */
    public int mo2661k() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2739q();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: l */
    public int mo2662l() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2747y();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: m */
    public void mo2663m(List<Boolean> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0604e)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f2578a.mo2736n()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Boolean.valueOf(this.f2578a.mo2736n()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0604e c0604e = (C0604e) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0604e.m2621b(this.f2578a.mo2736n());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0604e.m2621b(this.f2578a.mo2736n());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: n */
    public void mo2664n(List<String> list) throws C0593a0.a {
        m2792W(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: o */
    public AbstractC0610g mo2665o() throws C0593a0.a {
        m2794Y(2);
        return this.f2578a.mo2737o();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: p */
    public int mo2666p() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2743u();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: q */
    public void mo2667q(List<Long> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0617i0)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 1) {
                do {
                    list.add(Long.valueOf(this.f2578a.mo2741s()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2726D = this.f2578a.mo2726D();
            m2796a0(iMo2726D);
            int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
            do {
                list.add(Long.valueOf(this.f2578a.mo2741s()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            return;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 1) {
            do {
                c0617i0.m2802e(this.f2578a.mo2741s());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2726D2 = this.f2578a.mo2726D();
        m2796a0(iMo2726D2);
        int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
        do {
            c0617i0.m2802e(this.f2578a.mo2741s());
        } while (this.f2578a.mo2732e() < iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: r */
    public void mo2668r(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2747y()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Integer.valueOf(this.f2578a.mo2747y()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0660y.m3464d(this.f2578a.mo2747y());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0660y.m3464d(this.f2578a.mo2747y());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    public double readDouble() throws C0593a0.a {
        m2794Y(1);
        return this.f2578a.mo2738p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    public float readFloat() throws C0593a0.a {
        m2794Y(5);
        return this.f2578a.mo2742t();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: s */
    public long mo2669s() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2727E();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: t */
    public void mo2670t(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2726D()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Integer.valueOf(this.f2578a.mo2726D()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0660y.m3464d(this.f2578a.mo2726D());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0660y.m3464d(this.f2578a.mo2726D());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: u */
    public int mo2671u() throws C0593a0.a {
        m2794Y(5);
        return this.f2578a.mo2740r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: v */
    public void mo2672v(List<Long> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0617i0)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 1) {
                do {
                    list.add(Long.valueOf(this.f2578a.mo2746x()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2726D = this.f2578a.mo2726D();
            m2796a0(iMo2726D);
            int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
            do {
                list.add(Long.valueOf(this.f2578a.mo2746x()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            return;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 1) {
            do {
                c0617i0.m2802e(this.f2578a.mo2746x());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2726D2 = this.f2578a.mo2726D();
        m2796a0(iMo2726D2);
        int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
        do {
            c0617i0.m2802e(this.f2578a.mo2746x());
        } while (this.f2578a.mo2732e() < iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: w */
    public void mo2673w(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 0) {
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2743u()));
                    if (this.f2578a.mo2733f()) {
                        return;
                    } else {
                        iMo2725C = this.f2578a.mo2725C();
                    }
                } while (iMo2725C == this.f2579b);
                this.f2581d = iMo2725C;
                return;
            }
            if (iM3298b != 2) {
                throw C0593a0.m2581e();
            }
            int iMo2732e = this.f2578a.mo2732e() + this.f2578a.mo2726D();
            do {
                list.add(Integer.valueOf(this.f2578a.mo2743u()));
            } while (this.f2578a.mo2732e() < iMo2732e);
            m2793X(iMo2732e);
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 0) {
            do {
                c0660y.m3464d(this.f2578a.mo2743u());
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C2 = this.f2578a.mo2725C();
                }
            } while (iMo2725C2 == this.f2579b);
            this.f2581d = iMo2725C2;
            return;
        }
        if (iM3298b2 != 2) {
            throw C0593a0.m2581e();
        }
        int iMo2732e2 = this.f2578a.mo2732e() + this.f2578a.mo2726D();
        do {
            c0660y.m3464d(this.f2578a.mo2743u());
        } while (this.f2578a.mo2732e() < iMo2732e2);
        m2793X(iMo2732e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: x */
    public void mo2674x(List<Integer> list) throws C0593a0 {
        int iMo2725C;
        int iMo2725C2;
        if (!(list instanceof C0660y)) {
            int iM3298b = C0648s1.m3298b(this.f2579b);
            if (iM3298b == 2) {
                int iMo2726D = this.f2578a.mo2726D();
                m2795Z(iMo2726D);
                int iMo2732e = this.f2578a.mo2732e() + iMo2726D;
                do {
                    list.add(Integer.valueOf(this.f2578a.mo2740r()));
                } while (this.f2578a.mo2732e() < iMo2732e);
                return;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            do {
                list.add(Integer.valueOf(this.f2578a.mo2740r()));
                if (this.f2578a.mo2733f()) {
                    return;
                } else {
                    iMo2725C = this.f2578a.mo2725C();
                }
            } while (iMo2725C == this.f2579b);
            this.f2581d = iMo2725C;
            return;
        }
        C0660y c0660y = (C0660y) list;
        int iM3298b2 = C0648s1.m3298b(this.f2579b);
        if (iM3298b2 == 2) {
            int iMo2726D2 = this.f2578a.mo2726D();
            m2795Z(iMo2726D2);
            int iMo2732e2 = this.f2578a.mo2732e() + iMo2726D2;
            do {
                c0660y.m3464d(this.f2578a.mo2740r());
            } while (this.f2578a.mo2732e() < iMo2732e2);
            return;
        }
        if (iM3298b2 != 5) {
            throw C0593a0.m2581e();
        }
        do {
            c0660y.m3464d(this.f2578a.mo2740r());
            if (this.f2578a.mo2733f()) {
                return;
            } else {
                iMo2725C2 = this.f2578a.mo2725C();
            }
        } while (iMo2725C2 == this.f2579b);
        this.f2581d = iMo2725C2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: y */
    public long mo2675y() throws C0593a0.a {
        m2794Y(0);
        return this.f2578a.mo2748z();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0609f1
    /* JADX INFO: renamed from: z */
    public String mo2676z() throws C0593a0.a {
        m2794Y(2);
        return this.f2578a.mo2723A();
    }
}
