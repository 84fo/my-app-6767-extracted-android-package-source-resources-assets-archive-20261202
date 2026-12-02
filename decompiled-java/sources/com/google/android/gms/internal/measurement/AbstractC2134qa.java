package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.qa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2134qa extends C1873ca {

    /* JADX INFO: renamed from: b */
    public static final Logger f8835b = Logger.getLogger(AbstractC2134qa.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f8836c = C2245wd.m11392f();

    /* JADX INFO: renamed from: a */
    public C2152ra f8837a;

    public AbstractC2134qa() {
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public static int m11098G(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: a */
    public static int m11099a(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: b */
    public static int m11100b(String str) {
        int length;
        try {
            length = C2299zd.m11524b(str);
        } catch (C2281yd unused) {
            length = str.getBytes(C2207ub.f8933a).length;
        }
        return m11098G(length) + length;
    }

    /* JADX INFO: renamed from: c */
    public static int m11101c(InterfaceC2172sc interfaceC2172sc) {
        int iMo10776a = interfaceC2172sc.mo10776a();
        return m11098G(iMo10776a) + iMo10776a;
    }

    /* JADX INFO: renamed from: d */
    public static int m11102d(InterfaceC2172sc interfaceC2172sc, InterfaceC1895dd interfaceC1895dd) {
        int iMo10779g = ((AbstractC2223v9) interfaceC2172sc).mo10779g(interfaceC1895dd);
        return m11098G(iMo10779g) + iMo10779g;
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static int m11103g(int i10, InterfaceC2172sc interfaceC2172sc, InterfaceC1895dd interfaceC1895dd) {
        int iM11098G = m11098G(i10 << 3);
        return iM11098G + iM11098G + ((AbstractC2223v9) interfaceC2172sc).mo10779g(interfaceC1895dd);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo11036A(int i10);

    /* JADX INFO: renamed from: B */
    public abstract void mo11037B(long j10);

    /* JADX INFO: renamed from: C */
    public abstract void mo11038C(long j10);

    /* JADX INFO: renamed from: D */
    public abstract void mo11039D(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: E */
    public abstract void mo11040E(String str);

    /* JADX INFO: renamed from: F */
    public abstract int mo11041F();

    /* JADX INFO: renamed from: e */
    public final void m11105e() {
        if (mo11041F() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11106f(String str, C2281yd c2281yd) throws C2116pa {
        f8835b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c2281yd);
        byte[] bytes = str.getBytes(C2207ub.f8933a);
        try {
            int length = bytes.length;
            mo11060z(length);
            mo11039D(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new C2116pa(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo11043i(int i10, int i11);

    /* JADX INFO: renamed from: j */
    public abstract void mo11044j(int i10, int i11);

    /* JADX INFO: renamed from: k */
    public abstract void mo11045k(int i10, int i11);

    /* JADX INFO: renamed from: l */
    public abstract void mo11046l(int i10, int i11);

    /* JADX INFO: renamed from: m */
    public abstract void mo11047m(int i10, long j10);

    /* JADX INFO: renamed from: n */
    public abstract void mo11048n(int i10, long j10);

    /* JADX INFO: renamed from: o */
    public abstract void mo11049o(int i10, boolean z10);

    /* JADX INFO: renamed from: p */
    public abstract void mo11050p(int i10, String str);

    /* JADX INFO: renamed from: q */
    public abstract void mo11051q(int i10, AbstractC2043la abstractC2043la);

    /* JADX INFO: renamed from: r */
    public abstract void mo11052r(AbstractC2043la abstractC2043la);

    /* JADX INFO: renamed from: s */
    public abstract void mo11053s(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: t */
    public abstract void mo11054t(int i10, InterfaceC2172sc interfaceC2172sc, InterfaceC1895dd interfaceC1895dd);

    /* JADX INFO: renamed from: u */
    public abstract void mo11055u(int i10, InterfaceC2172sc interfaceC2172sc);

    /* JADX INFO: renamed from: v */
    public abstract void mo11056v(int i10, AbstractC2043la abstractC2043la);

    /* JADX INFO: renamed from: w */
    public abstract void mo11057w(InterfaceC2172sc interfaceC2172sc);

    /* JADX INFO: renamed from: x */
    public abstract void mo11058x(byte b);

    /* JADX INFO: renamed from: y */
    public abstract void mo11059y(int i10);

    /* JADX INFO: renamed from: z */
    public abstract void mo11060z(int i10);

    public /* synthetic */ AbstractC2134qa(byte[] bArr) {
    }
}
