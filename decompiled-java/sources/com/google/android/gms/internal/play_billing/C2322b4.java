package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2322b4 implements InterfaceC2402i7 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2311a4 f9096a;

    public C2322b4(AbstractC2311a4 abstractC2311a4) {
        this.f9096a = abstractC2311a4;
        abstractC2311a4.f9070a = this;
    }

    /* JADX INFO: renamed from: M */
    public static C2322b4 m11655M(AbstractC2311a4 abstractC2311a4) {
        Object obj = abstractC2311a4.f9070a;
        return obj != null ? (C2322b4) obj : new C2322b4(abstractC2311a4);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: A */
    public final void mo11656A(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11559g(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11560h(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                this.f9096a.mo11559g(i10, c2531u4.m12149c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2531u4.size(); i15++) {
            c2531u4.m12149c(i15);
            i14 += 4;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2531u4.size()) {
            abstractC2311a5.mo11560h(c2531u4.m12149c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: B */
    public final void mo11657B(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11563k(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int iM11553w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11553w += AbstractC2311a4.m11553w(((Integer) list.get(i12)).intValue());
            }
            abstractC2311a4.mo11570r(iM11553w);
            while (i11 < list.size()) {
                abstractC2311a4.mo11564l(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                this.f9096a.mo11563k(i10, c2531u4.m12149c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int iM11553w2 = 0;
        for (int i13 = 0; i13 < c2531u4.size(); i13++) {
            iM11553w2 += AbstractC2311a4.m11553w(c2531u4.m12149c(i13));
        }
        abstractC2311a5.mo11570r(iM11553w2);
        while (i11 < c2531u4.size()) {
            abstractC2311a5.mo11564l(c2531u4.m12149c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: C */
    public final void mo11658C(int i10, long j10) {
        this.f9096a.mo11571s(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: D */
    public final void mo11659D(int i10, Object obj) {
        if (obj instanceof AbstractC2508s3) {
            this.f9096a.mo11566n(i10, (AbstractC2508s3) obj);
        } else {
            this.f9096a.mo11565m(i10, (InterfaceC2565x5) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: E */
    public final void mo11660E(int i10, AbstractC2508s3 abstractC2508s3) {
        this.f9096a.mo11558f(i10, abstractC2508s3);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: F */
    public final void mo11661F(int i10, float f10) {
        this.f9096a.mo11559g(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: G */
    public final void mo11662G(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2433l5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11571s(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int iM11553w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11553w += AbstractC2311a4.m11553w(((Long) list.get(i12)).longValue());
            }
            abstractC2311a4.mo11570r(iM11553w);
            while (i11 < list.size()) {
                abstractC2311a4.mo11572t(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        if (!z10) {
            while (i11 < c2433l5.size()) {
                this.f9096a.mo11571s(i10, c2433l5.m11917c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int iM11553w2 = 0;
        for (int i13 = 0; i13 < c2433l5.size(); i13++) {
            iM11553w2 += AbstractC2311a4.m11553w(c2433l5.m11917c(i13));
        }
        abstractC2311a5.mo11570r(iM11553w2);
        while (i11 < c2433l5.size()) {
            abstractC2311a5.mo11572t(c2433l5.m11917c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: H */
    public final void mo11663H(int i10, Object obj, InterfaceC2390h6 interfaceC2390h6) {
        AbstractC2311a4 abstractC2311a4 = this.f9096a;
        AbstractC2332c3 abstractC2332c3 = (AbstractC2332c3) obj;
        abstractC2311a4.mo11568p(i10, 2);
        abstractC2311a4.mo11570r(abstractC2332c3.mo11711c(interfaceC2390h6));
        interfaceC2390h6.mo11596e(abstractC2332c3, this);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: I */
    public final void mo11664I(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof InterfaceC2389h5)) {
            while (i11 < list.size()) {
                this.f9096a.mo11567o(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC2389h5 interfaceC2389h5 = (InterfaceC2389h5) list;
        while (i11 < list.size()) {
            Object objZza = interfaceC2389h5.zza();
            if (objZza instanceof String) {
                this.f9096a.mo11567o(i10, (String) objZza);
            } else {
                this.f9096a.mo11558f(i10, (AbstractC2508s3) objZza);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: J */
    public final void mo11665J(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2333c4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11561i(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11562j(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C2333c4 c2333c4 = (C2333c4) list;
        if (!z10) {
            while (i11 < c2333c4.size()) {
                this.f9096a.mo11561i(i10, Double.doubleToRawLongBits(c2333c4.m11714c(i11)));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2333c4.size(); i15++) {
            c2333c4.m11714c(i15);
            i14 += 8;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2333c4.size()) {
            abstractC2311a5.mo11562j(Double.doubleToRawLongBits(c2333c4.m11714c(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: K */
    public final void mo11666K(int i10, int i11) {
        this.f9096a.mo11569q(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: L */
    public final void mo11667L(int i10, long j10) {
        this.f9096a.mo11561i(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: a */
    public final void mo11668a(int i10, double d10) {
        this.f9096a.mo11561i(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: b */
    public final void mo11669b(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11569q(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int iM11552v = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11552v += AbstractC2311a4.m11552v(((Integer) list.get(i12)).intValue());
            }
            abstractC2311a4.mo11570r(iM11552v);
            while (i11 < list.size()) {
                abstractC2311a4.mo11570r(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                this.f9096a.mo11569q(i10, c2531u4.m12149c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int iM11552v2 = 0;
        for (int i13 = 0; i13 < c2531u4.size(); i13++) {
            iM11552v2 += AbstractC2311a4.m11552v(c2531u4.m12149c(i13));
        }
        abstractC2311a5.mo11570r(iM11552v2);
        while (i11 < c2531u4.size()) {
            abstractC2311a5.mo11570r(c2531u4.m12149c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: c */
    public final void mo11670c(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11559g(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11560h(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                this.f9096a.mo11559g(i10, c2531u4.m12149c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2531u4.size(); i15++) {
            c2531u4.m12149c(i15);
            i14 += 4;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2531u4.size()) {
            abstractC2311a5.mo11560h(c2531u4.m12149c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: d */
    public final void mo11671d(int i10, int i11) {
        this.f9096a.mo11559g(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: e */
    public final void mo11672e(int i10, int i11) {
        this.f9096a.mo11563k(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: f */
    public final void mo11673f(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2433l5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11561i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11562j(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        if (!z10) {
            while (i11 < c2433l5.size()) {
                this.f9096a.mo11561i(i10, c2433l5.m11917c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2433l5.size(); i15++) {
            c2433l5.m11917c(i15);
            i14 += 8;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2433l5.size()) {
            abstractC2311a5.mo11562j(c2433l5.m11917c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: g */
    public final void mo11674g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC2311a4 abstractC2311a4 = this.f9096a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC2311a4.mo11569q(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a5 = this.f9096a;
            abstractC2311a5.mo11568p(i10, 2);
            int iM11552v = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iM11552v += AbstractC2311a4.m11552v((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC2311a5.mo11570r(iM11552v);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC2311a5.mo11570r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                AbstractC2311a4 abstractC2311a6 = this.f9096a;
                int iM12149c = c2531u4.m12149c(i11);
                abstractC2311a6.mo11569q(i10, (iM12149c >> 31) ^ (iM12149c + iM12149c));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a7 = this.f9096a;
        abstractC2311a7.mo11568p(i10, 2);
        int iM11552v2 = 0;
        for (int i13 = 0; i13 < c2531u4.size(); i13++) {
            int iM12149c2 = c2531u4.m12149c(i13);
            iM11552v2 += AbstractC2311a4.m11552v((iM12149c2 >> 31) ^ (iM12149c2 + iM12149c2));
        }
        abstractC2311a7.mo11570r(iM11552v2);
        while (i11 < c2531u4.size()) {
            int iM12149c3 = c2531u4.m12149c(i11);
            abstractC2311a7.mo11570r((iM12149c3 >> 31) ^ (iM12149c3 + iM12149c3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: h */
    public final void mo11675h(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f9096a.mo11558f(i10, (AbstractC2508s3) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: i */
    public final void mo11676i(int i10, boolean z10) {
        this.f9096a.mo11557e(i10, z10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: j */
    public final void mo11677j(int i10, long j10) {
        this.f9096a.mo11561i(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: k */
    public final void mo11678k(int i10, long j10) {
        this.f9096a.mo11571s(i10, j10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: l */
    public final void mo11679l(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2387h3)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11557e(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11556d(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2387h3 c2387h3 = (C2387h3) list;
        if (!z10) {
            while (i11 < c2387h3.size()) {
                this.f9096a.mo11557e(i10, c2387h3.m11826d(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2387h3.size(); i15++) {
            c2387h3.m11826d(i15);
            i14++;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2387h3.size()) {
            abstractC2311a5.mo11556d(c2387h3.m11826d(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: m */
    public final void mo11680m(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2531u4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11563k(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int iM11553w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11553w += AbstractC2311a4.m11553w(((Integer) list.get(i12)).intValue());
            }
            abstractC2311a4.mo11570r(iM11553w);
            while (i11 < list.size()) {
                abstractC2311a4.mo11564l(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        if (!z10) {
            while (i11 < c2531u4.size()) {
                this.f9096a.mo11563k(i10, c2531u4.m12149c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int iM11553w2 = 0;
        for (int i13 = 0; i13 < c2531u4.size(); i13++) {
            iM11553w2 += AbstractC2311a4.m11553w(c2531u4.m12149c(i13));
        }
        abstractC2311a5.mo11570r(iM11553w2);
        while (i11 < c2531u4.size()) {
            abstractC2311a5.mo11564l(c2531u4.m12149c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: n */
    public final void mo11681n(int i10, String str) {
        this.f9096a.mo11567o(i10, str);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: o */
    public final void mo11682o(int i10, int i11) {
        this.f9096a.mo11563k(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: p */
    public final void mo11683p(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2433l5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11561i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11562j(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        if (!z10) {
            while (i11 < c2433l5.size()) {
                this.f9096a.mo11561i(i10, c2433l5.m11917c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2433l5.size(); i15++) {
            c2433l5.m11917c(i15);
            i14 += 8;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2433l5.size()) {
            abstractC2311a5.mo11562j(c2433l5.m11917c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    @Deprecated
    /* JADX INFO: renamed from: q */
    public final void mo11684q(int i10) {
        this.f9096a.mo11568p(i10, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: r */
    public final void mo11685r(int i10, long j10) {
        this.f9096a.mo11571s(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: s */
    public final void mo11686s(int i10, Object obj, InterfaceC2390h6 interfaceC2390h6) {
        AbstractC2311a4 abstractC2311a4 = this.f9096a;
        abstractC2311a4.mo11568p(i10, 3);
        interfaceC2390h6.mo11596e((AbstractC2332c3) obj, this);
        abstractC2311a4.mo11568p(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: t */
    public final void mo11687t(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2454n4)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11559g(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2311a4.mo11570r(i12);
            while (i11 < list.size()) {
                abstractC2311a4.mo11560h(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C2454n4 c2454n4 = (C2454n4) list;
        if (!z10) {
            while (i11 < c2454n4.size()) {
                this.f9096a.mo11559g(i10, Float.floatToRawIntBits(c2454n4.m11996c(i11)));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2454n4.size(); i15++) {
            c2454n4.m11996c(i15);
            i14 += 4;
        }
        abstractC2311a5.mo11570r(i14);
        while (i11 < c2454n4.size()) {
            abstractC2311a5.mo11560h(Float.floatToRawIntBits(c2454n4.m11996c(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: u */
    public final void mo11688u(int i10, C2477p5 c2477p5, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            abstractC2311a4.mo11570r(C2488q5.m12063b(c2477p5, entry.getKey(), entry.getValue()));
            C2488q5.m12064d(abstractC2311a4, c2477p5, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: v */
    public final void mo11689v(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2433l5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f9096a.mo11571s(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a4 = this.f9096a;
            abstractC2311a4.mo11568p(i10, 2);
            int iM11553w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11553w += AbstractC2311a4.m11553w(((Long) list.get(i12)).longValue());
            }
            abstractC2311a4.mo11570r(iM11553w);
            while (i11 < list.size()) {
                abstractC2311a4.mo11572t(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        if (!z10) {
            while (i11 < c2433l5.size()) {
                this.f9096a.mo11571s(i10, c2433l5.m11917c(i11));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a5 = this.f9096a;
        abstractC2311a5.mo11568p(i10, 2);
        int iM11553w2 = 0;
        for (int i13 = 0; i13 < c2433l5.size(); i13++) {
            iM11553w2 += AbstractC2311a4.m11553w(c2433l5.m11917c(i13));
        }
        abstractC2311a5.mo11570r(iM11553w2);
        while (i11 < c2433l5.size()) {
            abstractC2311a5.mo11572t(c2433l5.m11917c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: w */
    public final void mo11690w(int i10, int i11) {
        this.f9096a.mo11569q(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: x */
    public final void mo11691x(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2433l5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC2311a4 abstractC2311a4 = this.f9096a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    abstractC2311a4.mo11571s(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            AbstractC2311a4 abstractC2311a5 = this.f9096a;
            abstractC2311a5.mo11568p(i10, 2);
            int iM11553w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iM11553w += AbstractC2311a4.m11553w((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC2311a5.mo11570r(iM11553w);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                abstractC2311a5.mo11572t((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        if (!z10) {
            while (i11 < c2433l5.size()) {
                AbstractC2311a4 abstractC2311a6 = this.f9096a;
                long jM11917c = c2433l5.m11917c(i11);
                abstractC2311a6.mo11571s(i10, (jM11917c >> 63) ^ (jM11917c + jM11917c));
                i11++;
            }
            return;
        }
        AbstractC2311a4 abstractC2311a7 = this.f9096a;
        abstractC2311a7.mo11568p(i10, 2);
        int iM11553w2 = 0;
        for (int i13 = 0; i13 < c2433l5.size(); i13++) {
            long jM11917c2 = c2433l5.m11917c(i13);
            iM11553w2 += AbstractC2311a4.m11553w((jM11917c2 >> 63) ^ (jM11917c2 + jM11917c2));
        }
        abstractC2311a7.mo11570r(iM11553w2);
        while (i11 < c2433l5.size()) {
            long jM11917c3 = c2433l5.m11917c(i11);
            abstractC2311a7.mo11572t((jM11917c3 >> 63) ^ (jM11917c3 + jM11917c3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    /* JADX INFO: renamed from: y */
    public final void mo11692y(int i10, int i11) {
        this.f9096a.mo11559g(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2402i7
    @Deprecated
    /* JADX INFO: renamed from: z */
    public final void mo11693z(int i10) {
        this.f9096a.mo11568p(i10, 4);
    }
}
