package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1848b4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1848b4 zzi;
    private int zzb;
    private int zzd;
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzf = AbstractC2025kb.m10775z();
    private boolean zzg;
    private boolean zzh;

    static {
        C1848b4 c1848b4 = new C1848b4();
        zzi = c1848b4;
        AbstractC2025kb.m10769t(C1848b4.class, c1848b4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", C2037l4.class, "zzf", C1886d4.class, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1848b4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1829a4(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10050F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m10051G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final List m10052H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final int m10053I() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: J */
    public final C2037l4 m10054J(int i10) {
        return (C2037l4) this.zze.get(i10);
    }

    /* JADX INFO: renamed from: K */
    public final List m10055K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final int m10056L() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: M */
    public final C1886d4 m10057M(int i10) {
        return (C1886d4) this.zzf.get(i10);
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m10058N(int i10, C2037l4 c2037l4) {
        c2037l4.getClass();
        InterfaceC2189tb interfaceC2189tb = this.zze;
        if (!interfaceC2189tb.zza()) {
            this.zze = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        this.zze.set(i10, c2037l4);
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10059O(int i10, C1886d4 c1886d4) {
        c1886d4.getClass();
        InterfaceC2189tb interfaceC2189tb = this.zzf;
        if (!interfaceC2189tb.zza()) {
            this.zzf = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        this.zzf.set(i10, c1886d4);
    }
}
