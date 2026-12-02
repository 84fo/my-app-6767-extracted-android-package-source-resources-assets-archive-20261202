package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1886d4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1886d4 zzl;
    private int zzb;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzf = AbstractC2025kb.m10775z();
    private boolean zzg;
    private C1999j4 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C1886d4 c1886d4 = new C1886d4();
        zzl = c1886d4;
        AbstractC2025kb.m10769t(C1886d4.class, c1886d4);
    }

    /* JADX INFO: renamed from: S */
    public static C1867c4 m10184S() {
        return (C1867c4) zzl.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C1924f4.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C1886d4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1867c4(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10186F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m10187G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m10188H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final List m10189I() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: J */
    public final int m10190J() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: K */
    public final C1924f4 m10191K(int i10) {
        return (C1924f4) this.zzf.get(i10);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10192L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final C1999j4 m10193M() {
        C1999j4 c1999j4 = this.zzh;
        return c1999j4 == null ? C1999j4.m10682O() : c1999j4;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m10194N() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m10195O() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m10196P() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m10197R() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m10198U(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m10199V(int i10, C1924f4 c1924f4) {
        c1924f4.getClass();
        InterfaceC2189tb interfaceC2189tb = this.zzf;
        if (!interfaceC2189tb.zza()) {
            this.zzf = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        this.zzf.set(i10, c1924f4);
    }
}
