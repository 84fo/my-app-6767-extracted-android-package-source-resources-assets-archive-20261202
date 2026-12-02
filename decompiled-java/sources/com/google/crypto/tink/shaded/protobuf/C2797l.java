package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C2797l implements InterfaceC2823t1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2794k f11012a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11013a;

        static {
            int[] iArr = new int[C2820s1.b.values().length];
            f11013a = iArr;
            try {
                iArr[C2820s1.b.f11075j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11013a[C2820s1.b.f11074i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11013a[C2820s1.b.f11072g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11013a[C2820s1.b.f11082q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11013a[C2820s1.b.f11084s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11013a[C2820s1.b.f11080o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11013a[C2820s1.b.f11073h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11013a[C2820s1.b.f11070e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11013a[C2820s1.b.f11083r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11013a[C2820s1.b.f11085t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11013a[C2820s1.b.f11071f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11013a[C2820s1.b.f11076k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C2797l(AbstractC2794k abstractC2794k) {
        AbstractC2794k abstractC2794k2 = (AbstractC2794k) C2765a0.m13737b(abstractC2794k, "output");
        this.f11012a = abstractC2794k2;
        abstractC2794k2.f10992a = this;
    }

    /* JADX INFO: renamed from: P */
    public static C2797l m14237P(AbstractC2794k abstractC2794k) {
        C2797l c2797l = abstractC2794k.f10992a;
        return c2797l != null ? c2797l : new C2797l(abstractC2794k);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: A */
    public void mo14238A(int i10, List<Boolean> list, boolean z10) {
        if (list instanceof C2779f) {
            m14253Q(i10, (C2779f) list, z10);
        } else {
            m14254R(i10, list, z10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: B */
    public void mo14239B(int i10, float f10) {
        this.f11012a.m14202u0(i10, f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    @Deprecated
    /* JADX INFO: renamed from: C */
    public void mo14240C(int i10) {
        this.f11012a.mo14180O0(i10, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: D */
    public void mo14241D(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14288m0(i10, (C2834z) list, z10);
        } else {
            m14290n0(i10, list, z10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: E */
    public void mo14242E(int i10, int i11) {
        this.f11012a.m14196o0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: F */
    public void mo14243F(int i10, List<Long> list, boolean z10) {
        if (list instanceof C2792j0) {
            m14274f0(i10, (C2792j0) list, z10);
        } else {
            m14276g0(i10, list, z10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: G */
    public void mo14244G(int i10, List<Double> list, boolean z10) {
        if (list instanceof C2800m) {
            m14256T(i10, (C2800m) list, z10);
        } else {
            m14257U(i10, list, z10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: H */
    public void mo14245H(int i10, int i11) {
        this.f11012a.m14175J0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: I */
    public void mo14246I(int i10, List<AbstractC2785h> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f11012a.mo14193l0(i10, list.get(i11));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: J */
    public <K, V> void mo14247J(int i10, C2798l0.a<K, V> aVar, Map<K, V> map) {
        if (this.f11012a.m14188d0()) {
            m14255S(i10, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f11012a.mo14180O0(i10, 2);
            this.f11012a.mo14182Q0(C2798l0.m14309b(aVar, entry.getKey(), entry.getValue()));
            C2798l0.m14310d(this.f11012a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: K */
    public void mo14248K(int i10, Object obj, InterfaceC2784g1 interfaceC2784g1) {
        this.f11012a.m14204w0(i10, (InterfaceC2819s0) obj, interfaceC2784g1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: L */
    public void mo14249L(int i10, List<?> list, InterfaceC2784g1 interfaceC2784g1) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo14251N(i10, list.get(i11), interfaceC2784g1);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: M */
    public void mo14250M(int i10, AbstractC2785h abstractC2785h) {
        this.f11012a.mo14193l0(i10, abstractC2785h);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: N */
    public void mo14251N(int i10, Object obj, InterfaceC2784g1 interfaceC2784g1) {
        this.f11012a.mo14168C0(i10, (InterfaceC2819s0) obj, interfaceC2784g1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: O */
    public void mo14252O(int i10, List<?> list, InterfaceC2784g1 interfaceC2784g1) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo14248K(i10, list.get(i11), interfaceC2784g1);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m14253Q(int i10, C2779f c2779f, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2779f.size()) {
                this.f11012a.mo14191j0(i10, c2779f.m13843h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14141e = 0;
        for (int i12 = 0; i12 < c2779f.size(); i12++) {
            iM14141e += AbstractC2794k.m14141e(c2779f.m13843h(i12));
        }
        this.f11012a.mo14182Q0(iM14141e);
        while (i11 < c2779f.size()) {
            this.f11012a.m14192k0(c2779f.m13843h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m14254R(int i10, List<Boolean> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14191j0(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14141e = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14141e += AbstractC2794k.m14141e(list.get(i12).booleanValue());
        }
        this.f11012a.mo14182Q0(iM14141e);
        while (i11 < list.size()) {
            this.f11012a.m14192k0(list.get(i11).booleanValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public final <K, V> void m14255S(int i10, C2798l0.a<K, V> aVar, Map<K, V> map) {
        int[] iArr = a.f11013a;
        throw null;
    }

    /* JADX INFO: renamed from: T */
    public final void m14256T(int i10, C2800m c2800m, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2800m.size()) {
                this.f11012a.m14194m0(i10, c2800m.m14324h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14149j = 0;
        for (int i12 = 0; i12 < c2800m.size(); i12++) {
            iM14149j += AbstractC2794k.m14149j(c2800m.m14324h(i12));
        }
        this.f11012a.mo14182Q0(iM14149j);
        while (i11 < c2800m.size()) {
            this.f11012a.m14195n0(c2800m.m14324h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m14257U(int i10, List<Double> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14194m0(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14149j = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14149j += AbstractC2794k.m14149j(list.get(i12).doubleValue());
        }
        this.f11012a.mo14182Q0(iM14149j);
        while (i11 < list.size()) {
            this.f11012a.m14195n0(list.get(i11).doubleValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m14258V(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.m14196o0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14151l = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14151l += AbstractC2794k.m14151l(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14151l);
        while (i11 < c2834z.size()) {
            this.f11012a.m14197p0(c2834z.m14723h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m14259W(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14196o0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14151l = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14151l += AbstractC2794k.m14151l(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14151l);
        while (i11 < list.size()) {
            this.f11012a.m14197p0(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m14260X(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.mo14198q0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14153n = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14153n += AbstractC2794k.m14153n(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14153n);
        while (i11 < c2834z.size()) {
            this.f11012a.mo14199r0(c2834z.m14723h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m14261Y(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14198q0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14153n = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14153n += AbstractC2794k.m14153n(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14153n);
        while (i11 < list.size()) {
            this.f11012a.mo14199r0(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m14262Z(int i10, C2792j0 c2792j0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2792j0.size()) {
                this.f11012a.mo14200s0(i10, c2792j0.m14080h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14155p = 0;
        for (int i12 = 0; i12 < c2792j0.size(); i12++) {
            iM14155p += AbstractC2794k.m14155p(c2792j0.m14080h(i12));
        }
        this.f11012a.mo14182Q0(iM14155p);
        while (i11 < c2792j0.size()) {
            this.f11012a.mo14201t0(c2792j0.m14080h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: a */
    public void mo14263a(int i10, List<Float> list, boolean z10) {
        if (list instanceof C2828w) {
            m14266b0(i10, (C2828w) list, z10);
        } else {
            m14268c0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m14264a0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14200s0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14155p = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14155p += AbstractC2794k.m14155p(list.get(i12).longValue());
        }
        this.f11012a.mo14182Q0(iM14155p);
        while (i11 < list.size()) {
            this.f11012a.mo14201t0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: b */
    public final void mo14265b(int i10, Object obj) {
        if (obj instanceof AbstractC2785h) {
            this.f11012a.mo14170E0(i10, (AbstractC2785h) obj);
        } else {
            this.f11012a.mo14169D0(i10, (InterfaceC2819s0) obj);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m14266b0(int i10, C2828w c2828w, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2828w.size()) {
                this.f11012a.m14202u0(i10, c2828w.m14652h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14157r = 0;
        for (int i12 = 0; i12 < c2828w.size(); i12++) {
            iM14157r += AbstractC2794k.m14157r(c2828w.m14652h(i12));
        }
        this.f11012a.mo14182Q0(iM14157r);
        while (i11 < c2828w.size()) {
            this.f11012a.m14203v0(c2828w.m14652h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: c */
    public void mo14267c(int i10, int i11) {
        this.f11012a.mo14198q0(i10, i11);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m14268c0(int i10, List<Float> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14202u0(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14157r = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14157r += AbstractC2794k.m14157r(list.get(i12).floatValue());
        }
        this.f11012a.mo14182Q0(iM14157r);
        while (i11 < list.size()) {
            this.f11012a.m14203v0(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: d */
    public void mo14269d(int i10, List<String> list) {
        int i11 = 0;
        if (!(list instanceof InterfaceC2780f0)) {
            while (i11 < list.size()) {
                this.f11012a.mo14179N0(i10, list.get(i11));
                i11++;
            }
        } else {
            InterfaceC2780f0 interfaceC2780f0 = (InterfaceC2780f0) list;
            while (i11 < list.size()) {
                m14278h0(i10, interfaceC2780f0.m13850r(i11));
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m14270d0(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.mo14206y0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14162w = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14162w += AbstractC2794k.m14162w(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14162w);
        while (i11 < c2834z.size()) {
            this.f11012a.mo14207z0(c2834z.m14723h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: e */
    public void mo14271e(int i10, String str) {
        this.f11012a.mo14179N0(i10, str);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m14272e0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14206y0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14162w = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14162w += AbstractC2794k.m14162w(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14162w);
        while (i11 < list.size()) {
            this.f11012a.mo14207z0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: f */
    public void mo14273f(int i10, long j10) {
        this.f11012a.mo14183R0(i10, j10);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m14274f0(int i10, C2792j0 c2792j0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2792j0.size()) {
                this.f11012a.m14166A0(i10, c2792j0.m14080h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14164y = 0;
        for (int i12 = 0; i12 < c2792j0.size(); i12++) {
            iM14164y += AbstractC2794k.m14164y(c2792j0.m14080h(i12));
        }
        this.f11012a.mo14182Q0(iM14164y);
        while (i11 < c2792j0.size()) {
            this.f11012a.m14167B0(c2792j0.m14080h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: g */
    public void mo14275g(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14270d0(i10, (C2834z) list, z10);
        } else {
            m14272e0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m14276g0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14166A0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14164y = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14164y += AbstractC2794k.m14164y(list.get(i12).longValue());
        }
        this.f11012a.mo14182Q0(iM14164y);
        while (i11 < list.size()) {
            this.f11012a.m14167B0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: h */
    public void mo14277h(int i10, int i11) {
        this.f11012a.mo14206y0(i10, i11);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m14278h0(int i10, Object obj) {
        if (obj instanceof String) {
            this.f11012a.mo14179N0(i10, (String) obj);
        } else {
            this.f11012a.mo14193l0(i10, (AbstractC2785h) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: i */
    public void mo14279i(int i10, long j10) {
        this.f11012a.m14173H0(i10, j10);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m14280i0(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.m14171F0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14123L = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14123L += AbstractC2794k.m14123L(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14123L);
        while (i11 < c2834z.size()) {
            this.f11012a.m14172G0(c2834z.m14723h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: j */
    public void mo14281j(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14260X(i10, (C2834z) list, z10);
        } else {
            m14261Y(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m14282j0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14171F0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14123L = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14123L += AbstractC2794k.m14123L(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14123L);
        while (i11 < list.size()) {
            this.f11012a.m14172G0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: k */
    public void mo14283k(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14296q0(i10, (C2834z) list, z10);
        } else {
            m14298r0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m14284k0(int i10, C2792j0 c2792j0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2792j0.size()) {
                this.f11012a.m14173H0(i10, c2792j0.m14080h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14125N = 0;
        for (int i12 = 0; i12 < c2792j0.size(); i12++) {
            iM14125N += AbstractC2794k.m14125N(c2792j0.m14080h(i12));
        }
        this.f11012a.mo14182Q0(iM14125N);
        while (i11 < c2792j0.size()) {
            this.f11012a.m14174I0(c2792j0.m14080h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: l */
    public void mo14285l(int i10, List<Long> list, boolean z10) {
        if (list instanceof C2792j0) {
            m14292o0(i10, (C2792j0) list, z10);
        } else {
            m14294p0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m14286l0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14173H0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14125N = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14125N += AbstractC2794k.m14125N(list.get(i12).longValue());
        }
        this.f11012a.mo14182Q0(iM14125N);
        while (i11 < list.size()) {
            this.f11012a.m14174I0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: m */
    public void mo14287m(int i10, long j10) {
        this.f11012a.m14177L0(i10, j10);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m14288m0(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.m14175J0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14127P = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14127P += AbstractC2794k.m14127P(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14127P);
        while (i11 < c2834z.size()) {
            this.f11012a.m14176K0(c2834z.m14723h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: n */
    public void mo14289n(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14258V(i10, (C2834z) list, z10);
        } else {
            m14259W(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void m14290n0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14175J0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14127P = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14127P += AbstractC2794k.m14127P(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14127P);
        while (i11 < list.size()) {
            this.f11012a.m14176K0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: o */
    public void mo14291o(int i10, int i11) {
        this.f11012a.mo14181P0(i10, i11);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m14292o0(int i10, C2792j0 c2792j0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2792j0.size()) {
                this.f11012a.m14177L0(i10, c2792j0.m14080h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14129R = 0;
        for (int i12 = 0; i12 < c2792j0.size(); i12++) {
            iM14129R += AbstractC2794k.m14129R(c2792j0.m14080h(i12));
        }
        this.f11012a.mo14182Q0(iM14129R);
        while (i11 < c2792j0.size()) {
            this.f11012a.m14178M0(c2792j0.m14080h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: p */
    public void mo14293p(int i10, double d10) {
        this.f11012a.m14194m0(i10, d10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m14294p0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.m14177L0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14129R = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14129R += AbstractC2794k.m14129R(list.get(i12).longValue());
        }
        this.f11012a.mo14182Q0(iM14129R);
        while (i11 < list.size()) {
            this.f11012a.m14178M0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: q */
    public void mo14295q(int i10, List<Long> list, boolean z10) {
        if (list instanceof C2792j0) {
            m14284k0(i10, (C2792j0) list, z10);
        } else {
            m14286l0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m14296q0(int i10, C2834z c2834z, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2834z.size()) {
                this.f11012a.mo14181P0(i10, c2834z.m14723h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14134W = 0;
        for (int i12 = 0; i12 < c2834z.size(); i12++) {
            iM14134W += AbstractC2794k.m14134W(c2834z.m14723h(i12));
        }
        this.f11012a.mo14182Q0(iM14134W);
        while (i11 < c2834z.size()) {
            this.f11012a.mo14182Q0(c2834z.m14723h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: r */
    public void mo14297r(int i10, List<Long> list, boolean z10) {
        if (list instanceof C2792j0) {
            m14300s0(i10, (C2792j0) list, z10);
        } else {
            m14302t0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m14298r0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14181P0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14134W = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14134W += AbstractC2794k.m14134W(list.get(i12).intValue());
        }
        this.f11012a.mo14182Q0(iM14134W);
        while (i11 < list.size()) {
            this.f11012a.mo14182Q0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: s */
    public void mo14299s(int i10, long j10) {
        this.f11012a.mo14200s0(i10, j10);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14300s0(int i10, C2792j0 c2792j0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c2792j0.size()) {
                this.f11012a.mo14183R0(i10, c2792j0.m14080h(i11));
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14136Y = 0;
        for (int i12 = 0; i12 < c2792j0.size(); i12++) {
            iM14136Y += AbstractC2794k.m14136Y(c2792j0.m14080h(i12));
        }
        this.f11012a.mo14182Q0(iM14136Y);
        while (i11 < c2792j0.size()) {
            this.f11012a.mo14184S0(c2792j0.m14080h(i11));
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: t */
    public InterfaceC2823t1.a mo14301t() {
        return InterfaceC2823t1.a.ASCENDING;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m14302t0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11012a.mo14183R0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f11012a.mo14180O0(i10, 2);
        int iM14136Y = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM14136Y += AbstractC2794k.m14136Y(list.get(i12).longValue());
        }
        this.f11012a.mo14182Q0(iM14136Y);
        while (i11 < list.size()) {
            this.f11012a.mo14184S0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: u */
    public void mo14303u(int i10, long j10) {
        this.f11012a.m14166A0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: v */
    public void mo14304v(int i10, boolean z10) {
        this.f11012a.mo14191j0(i10, z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: w */
    public void mo14305w(int i10, int i11) {
        this.f11012a.m14171F0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    @Deprecated
    /* JADX INFO: renamed from: x */
    public void mo14306x(int i10) {
        this.f11012a.mo14180O0(i10, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: y */
    public void mo14307y(int i10, List<Long> list, boolean z10) {
        if (list instanceof C2792j0) {
            m14262Z(i10, (C2792j0) list, z10);
        } else {
            m14264a0(i10, list, z10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2823t1
    /* JADX INFO: renamed from: z */
    public void mo14308z(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C2834z) {
            m14280i0(i10, (C2834z) list, z10);
        } else {
            m14282j0(i10, list, z10);
        }
    }
}
