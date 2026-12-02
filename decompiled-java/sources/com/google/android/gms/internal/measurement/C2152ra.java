package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ra */
/* JADX INFO: loaded from: classes.dex */
public final class C2152ra implements InterfaceC1877ce {

    /* JADX INFO: renamed from: a */
    public final AbstractC2134qa f8864a;

    public C2152ra(AbstractC2134qa abstractC2134qa) {
        Charset charset = C2207ub.f8933a;
        this.f8864a = abstractC2134qa;
        abstractC2134qa.f8837a = this;
    }

    /* JADX INFO: renamed from: M */
    public static C2152ra m11154M(AbstractC2134qa abstractC2134qa) {
        C2152ra c2152ra = abstractC2134qa.f8837a;
        return c2152ra != null ? c2152ra : new C2152ra(abstractC2134qa);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: A */
    public final void mo10129A(int i10, long j10) {
        this.f8864a.mo11047m(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: B */
    public final void mo10130B(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11045k(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int iM11098G = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11098G += AbstractC2134qa.m11098G(((Integer) list.get(i12)).intValue());
            }
            abstractC2134qa.mo11060z(iM11098G);
            while (i11 < list.size()) {
                abstractC2134qa.mo11060z(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                this.f8864a.mo11045k(i10, c2044lb.m10902c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int iM11098G2 = 0;
        for (int i13 = 0; i13 < c2044lb.size(); i13++) {
            iM11098G2 += AbstractC2134qa.m11098G(c2044lb.m10902c(i13));
        }
        abstractC2134qa2.mo11060z(iM11098G2);
        while (i11 < c2044lb.size()) {
            abstractC2134qa2.mo11060z(c2044lb.m10902c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: C */
    public final void mo10131C(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2170sa)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11048n(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11038C(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C2170sa c2170sa = (C2170sa) list;
        if (!z10) {
            while (i11 < c2170sa.size()) {
                this.f8864a.mo11048n(i10, Double.doubleToRawLongBits(c2170sa.m11190c(i11)));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2170sa.size(); i15++) {
            c2170sa.m11190c(i15);
            i14 += 8;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c2170sa.size()) {
            abstractC2134qa2.mo11038C(Double.doubleToRawLongBits(c2170sa.m11190c(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: D */
    public final void mo10132D(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f8864a.mo11051q(i10, (AbstractC2043la) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: E */
    public final void mo10133E(int i10, int i11) {
        this.f8864a.mo11045k(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: F */
    public final void mo10134F(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof InterfaceC1875cc)) {
            while (i11 < list.size()) {
                this.f8864a.mo11050p(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC1875cc interfaceC1875cc = (InterfaceC1875cc) list;
        while (i11 < list.size()) {
            Object objZzc = interfaceC1875cc.zzc();
            if (objZzc instanceof String) {
                this.f8864a.mo11050p(i10, (String) objZzc);
            } else {
                this.f8864a.mo11051q(i10, (AbstractC2043la) objZzc);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: G */
    public final void mo10135G(int i10, int i11) {
        this.f8864a.mo11045k(i10, (i11 >> 31) ^ (i11 + i11));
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
    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: H */
    public final void mo10136H(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1854ba)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11049o(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11058x(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C1854ba c1854ba = (C1854ba) list;
        if (!z10) {
            while (i11 < c1854ba.size()) {
                this.f8864a.mo11049o(i10, c1854ba.m10068c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1854ba.size(); i15++) {
            c1854ba.m10068c(i15);
            i14++;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c1854ba.size()) {
            abstractC2134qa2.mo11058x(c1854ba.m10068c(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: I */
    public final void mo10137I(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11046l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11036A(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                this.f8864a.mo11046l(i10, c2044lb.m10902c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2044lb.size(); i15++) {
            c2044lb.m10902c(i15);
            i14 += 4;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c2044lb.size()) {
            abstractC2134qa2.mo11036A(c2044lb.m10902c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: J */
    public final void mo10138J(int i10, Object obj) {
        if (obj instanceof AbstractC2043la) {
            this.f8864a.mo11056v(i10, (AbstractC2043la) obj);
        } else {
            this.f8864a.mo11055u(i10, (InterfaceC2172sc) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: K */
    public final void mo10139K(int i10, boolean z10) {
        this.f8864a.mo11049o(i10, z10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: L */
    public final void mo10140L(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11044j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int iM11099a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11099a += AbstractC2134qa.m11099a(((Integer) list.get(i12)).intValue());
            }
            abstractC2134qa.mo11060z(iM11099a);
            while (i11 < list.size()) {
                abstractC2134qa.mo11059y(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                this.f8864a.mo11044j(i10, c2044lb.m10902c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int iM11099a2 = 0;
        for (int i13 = 0; i13 < c2044lb.size(); i13++) {
            iM11099a2 += AbstractC2134qa.m11099a(c2044lb.m10902c(i13));
        }
        abstractC2134qa2.mo11060z(iM11099a2);
        while (i11 < c2044lb.size()) {
            abstractC2134qa2.mo11059y(c2044lb.m10902c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: a */
    public final void mo10141a(int i10, double d10) {
        this.f8864a.mo11048n(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: b */
    public final void mo10142b(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC2134qa abstractC2134qa = this.f8864a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC2134qa.mo11045k(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa2 = this.f8864a;
            abstractC2134qa2.mo11043i(i10, 2);
            int iM11098G = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iM11098G += AbstractC2134qa.m11098G((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC2134qa2.mo11060z(iM11098G);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC2134qa2.mo11060z((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                AbstractC2134qa abstractC2134qa3 = this.f8864a;
                int iM10902c = c2044lb.m10902c(i11);
                abstractC2134qa3.mo11045k(i10, (iM10902c >> 31) ^ (iM10902c + iM10902c));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa4 = this.f8864a;
        abstractC2134qa4.mo11043i(i10, 2);
        int iM11098G2 = 0;
        for (int i13 = 0; i13 < c2044lb.size(); i13++) {
            int iM10902c2 = c2044lb.m10902c(i13);
            iM11098G2 += AbstractC2134qa.m11098G((iM10902c2 >> 31) ^ (iM10902c2 + iM10902c2));
        }
        abstractC2134qa4.mo11060z(iM11098G2);
        while (i11 < c2044lb.size()) {
            int iM10902c3 = c2044lb.m10902c(i11);
            abstractC2134qa4.mo11060z((iM10902c3 >> 31) ^ (iM10902c3 + iM10902c3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: c */
    public final void mo10143c(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1951gc)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11047m(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int iM11099a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11099a += AbstractC2134qa.m11099a(((Long) list.get(i12)).longValue());
            }
            abstractC2134qa.mo11060z(iM11099a);
            while (i11 < list.size()) {
                abstractC2134qa.mo11037B(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1951gc c1951gc = (C1951gc) list;
        if (!z10) {
            while (i11 < c1951gc.size()) {
                this.f8864a.mo11047m(i10, c1951gc.mo10629w0(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int iM11099a2 = 0;
        for (int i13 = 0; i13 < c1951gc.size(); i13++) {
            iM11099a2 += AbstractC2134qa.m11099a(c1951gc.mo10629w0(i13));
        }
        abstractC2134qa2.mo11060z(iM11099a2);
        while (i11 < c1951gc.size()) {
            abstractC2134qa2.mo11037B(c1951gc.mo10629w0(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: d */
    public final void mo10144d(int i10, int i11) {
        this.f8864a.mo11046l(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: e */
    public final void mo10145e(int i10, int i11) {
        this.f8864a.mo11044j(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: f */
    public final void mo10146f(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1874cb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11046l(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11036A(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C1874cb c1874cb = (C1874cb) list;
        if (!z10) {
            while (i11 < c1874cb.size()) {
                this.f8864a.mo11046l(i10, Float.floatToRawIntBits(c1874cb.m10124c(i11)));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1874cb.size(); i15++) {
            c1874cb.m10124c(i15);
            i14 += 4;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c1874cb.size()) {
            abstractC2134qa2.mo11036A(Float.floatToRawIntBits(c1874cb.m10124c(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: g */
    public final void mo10147g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11044j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int iM11099a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11099a += AbstractC2134qa.m11099a(((Integer) list.get(i12)).intValue());
            }
            abstractC2134qa.mo11060z(iM11099a);
            while (i11 < list.size()) {
                abstractC2134qa.mo11059y(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                this.f8864a.mo11044j(i10, c2044lb.m10902c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int iM11099a2 = 0;
        for (int i13 = 0; i13 < c2044lb.size(); i13++) {
            iM11099a2 += AbstractC2134qa.m11099a(c2044lb.m10902c(i13));
        }
        abstractC2134qa2.mo11060z(iM11099a2);
        while (i11 < c2044lb.size()) {
            abstractC2134qa2.mo11059y(c2044lb.m10902c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: h */
    public final void mo10148h(int i10, int i11) {
        this.f8864a.mo11046l(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: i */
    public final void mo10149i(int i10, C2026kc c2026kc, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            abstractC2134qa.mo11060z(C2045lc.m10909c(c2026kc, entry.getKey(), entry.getValue()));
            C2045lc.m10908b(abstractC2134qa, c2026kc, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: j */
    public final void mo10150j(int i10, Object obj, InterfaceC1895dd interfaceC1895dd) {
        this.f8864a.mo11054t(i10, (InterfaceC2172sc) obj, interfaceC1895dd);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: k */
    public final void mo10151k(int i10, long j10) {
        this.f8864a.mo11047m(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: l */
    public final void mo10152l(int i10, long j10) {
        this.f8864a.mo11047m(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: m */
    public final void mo10153m(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1951gc)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11048n(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11038C(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1951gc c1951gc = (C1951gc) list;
        if (!z10) {
            while (i11 < c1951gc.size()) {
                this.f8864a.mo11048n(i10, c1951gc.mo10629w0(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1951gc.size(); i15++) {
            c1951gc.mo10629w0(i15);
            i14 += 8;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c1951gc.size()) {
            abstractC2134qa2.mo11038C(c1951gc.mo10629w0(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    @Deprecated
    /* JADX INFO: renamed from: n */
    public final void mo10154n(int i10) {
        this.f8864a.mo11043i(i10, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    @Deprecated
    /* JADX INFO: renamed from: o */
    public final void mo10155o(int i10) {
        this.f8864a.mo11043i(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: p */
    public final void mo10156p(int i10, String str) {
        this.f8864a.mo11050p(i10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: q */
    public final void mo10157q(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1951gc)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC2134qa abstractC2134qa = this.f8864a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    abstractC2134qa.mo11047m(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa2 = this.f8864a;
            abstractC2134qa2.mo11043i(i10, 2);
            int iM11099a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iM11099a += AbstractC2134qa.m11099a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC2134qa2.mo11060z(iM11099a);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                abstractC2134qa2.mo11037B((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C1951gc c1951gc = (C1951gc) list;
        if (!z10) {
            while (i11 < c1951gc.size()) {
                AbstractC2134qa abstractC2134qa3 = this.f8864a;
                long jMo10629w0 = c1951gc.mo10629w0(i11);
                abstractC2134qa3.mo11047m(i10, (jMo10629w0 >> 63) ^ (jMo10629w0 + jMo10629w0));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa4 = this.f8864a;
        abstractC2134qa4.mo11043i(i10, 2);
        int iM11099a2 = 0;
        for (int i13 = 0; i13 < c1951gc.size(); i13++) {
            long jMo10629w1 = c1951gc.mo10629w0(i13);
            iM11099a2 += AbstractC2134qa.m11099a((jMo10629w1 >> 63) ^ (jMo10629w1 + jMo10629w1));
        }
        abstractC2134qa4.mo11060z(iM11099a2);
        while (i11 < c1951gc.size()) {
            long jMo10629w2 = c1951gc.mo10629w0(i11);
            abstractC2134qa4.mo11037B((jMo10629w2 >> 63) ^ (jMo10629w2 + jMo10629w2));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: r */
    public final void mo10158r(int i10, int i11) {
        this.f8864a.mo11044j(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: s */
    public final void mo10159s(int i10, Object obj, InterfaceC1895dd interfaceC1895dd) {
        AbstractC2134qa abstractC2134qa = this.f8864a;
        abstractC2134qa.mo11043i(i10, 3);
        interfaceC1895dd.mo10311e((InterfaceC2172sc) obj, abstractC2134qa.f8837a);
        abstractC2134qa.mo11043i(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: t */
    public final void mo10160t(int i10, long j10) {
        this.f8864a.mo11048n(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: u */
    public final void mo10161u(int i10, float f10) {
        this.f8864a.mo11046l(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: v */
    public final void mo10162v(int i10, AbstractC2043la abstractC2043la) {
        this.f8864a.mo11051q(i10, abstractC2043la);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: w */
    public final void mo10163w(int i10, long j10) {
        this.f8864a.mo11048n(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: x */
    public final void mo10164x(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1951gc)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11047m(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int iM11099a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11099a += AbstractC2134qa.m11099a(((Long) list.get(i12)).longValue());
            }
            abstractC2134qa.mo11060z(iM11099a);
            while (i11 < list.size()) {
                abstractC2134qa.mo11037B(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1951gc c1951gc = (C1951gc) list;
        if (!z10) {
            while (i11 < c1951gc.size()) {
                this.f8864a.mo11047m(i10, c1951gc.mo10629w0(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int iM11099a2 = 0;
        for (int i13 = 0; i13 < c1951gc.size(); i13++) {
            iM11099a2 += AbstractC2134qa.m11099a(c1951gc.mo10629w0(i13));
        }
        abstractC2134qa2.mo11060z(iM11099a2);
        while (i11 < c1951gc.size()) {
            abstractC2134qa2.mo11037B(c1951gc.mo10629w0(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: y */
    public final void mo10165y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2044lb)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11046l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11036A(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2044lb c2044lb = (C2044lb) list;
        if (!z10) {
            while (i11 < c2044lb.size()) {
                this.f8864a.mo11046l(i10, c2044lb.m10902c(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2044lb.size(); i15++) {
            c2044lb.m10902c(i15);
            i14 += 4;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c2044lb.size()) {
            abstractC2134qa2.mo11036A(c2044lb.m10902c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1877ce
    /* JADX INFO: renamed from: z */
    public final void mo10166z(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C1951gc)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f8864a.mo11048n(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC2134qa abstractC2134qa = this.f8864a;
            abstractC2134qa.mo11043i(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2134qa.mo11060z(i12);
            while (i11 < list.size()) {
                abstractC2134qa.mo11038C(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1951gc c1951gc = (C1951gc) list;
        if (!z10) {
            while (i11 < c1951gc.size()) {
                this.f8864a.mo11048n(i10, c1951gc.mo10629w0(i11));
                i11++;
            }
            return;
        }
        AbstractC2134qa abstractC2134qa2 = this.f8864a;
        abstractC2134qa2.mo11043i(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1951gc.size(); i15++) {
            c1951gc.mo10629w0(i15);
            i14 += 8;
        }
        abstractC2134qa2.mo11060z(i14);
        while (i11 < c1951gc.size()) {
            abstractC2134qa2.mo11038C(c1951gc.mo10629w0(i11));
            i11++;
        }
    }
}
