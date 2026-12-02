package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2094o6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2094o6 zzd;
    private InterfaceC2189tb zzb = AbstractC2025kb.m10775z();

    static {
        C2094o6 c2094o6 = new C2094o6();
        zzd = c2094o6;
        AbstractC2025kb.m10769t(C2094o6.class, c2094o6);
    }

    /* JADX INFO: renamed from: G */
    public static C1964h6 m11026G() {
        return (C1964h6) zzd.m10787p();
    }

    /* JADX INFO: renamed from: H */
    public static C2094o6 m11027H() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C2039l6.class});
        }
        if (i11 == 3) {
            return new C2094o6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1964h6(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m11029F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m11030I(Iterable iterable) {
        InterfaceC2189tb interfaceC2189tb = this.zzb;
        if (!interfaceC2189tb.zza()) {
            this.zzb = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzb);
    }
}
