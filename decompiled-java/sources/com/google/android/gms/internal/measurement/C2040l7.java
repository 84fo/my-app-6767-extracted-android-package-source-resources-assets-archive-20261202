package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2040l7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2040l7 zzf;
    private int zzb;
    private int zzd;
    private InterfaceC2171sb zze = AbstractC2025kb.m10773x();

    static {
        C2040l7 c2040l7 = new C2040l7();
        zzf = c2040l7;
        AbstractC2025kb.m10769t(C2040l7.class, c2040l7);
    }

    /* JADX INFO: renamed from: K */
    public static C2021k7 m10887K() {
        return (C2021k7) zzf.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2040l7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2021k7(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10889F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m10890G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final List m10891H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final int m10892I() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: J */
    public final long m10893J(int i10) {
        return this.zze.mo10629w0(i10);
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m10894L(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m10895M(Iterable iterable) {
        InterfaceC2171sb interfaceC2171sb = this.zze;
        if (!interfaceC2171sb.zza()) {
            this.zze = AbstractC2025kb.m10774y(interfaceC2171sb);
        }
        AbstractC2223v9.m11294h(iterable, this.zze);
    }
}
