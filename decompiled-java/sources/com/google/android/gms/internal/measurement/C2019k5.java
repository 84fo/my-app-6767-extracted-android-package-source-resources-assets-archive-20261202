package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2019k5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2019k5 zzu;
    private int zzb;
    private long zzd;
    private int zzf;
    private boolean zzk;
    private C1906e5 zzp;
    private C2093o5 zzq;
    private C2201u5 zzr;
    private C2129q5 zzs;
    private C2057m5 zzt;
    private String zze = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzg = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzh = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzi = AbstractC2025kb.m10775z();
    private String zzj = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzl = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzm = AbstractC2025kb.m10775z();
    private String zzn = BuildConfig.FLAVOR;
    private String zzo = BuildConfig.FLAVOR;

    static {
        C2019k5 c2019k5 = new C2019k5();
        zzu = c2019k5;
        AbstractC2025kb.m10769t(C2019k5.class, c2019k5);
    }

    /* JADX INFO: renamed from: X */
    public static C2000j5 m10732X() {
        return (C2000j5) zzu.m10787p();
    }

    /* JADX INFO: renamed from: Y */
    public static C2019k5 m10733Y() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C2165s5.class, "zzh", C1982i5.class, "zzi", C1848b4.class, "zzj", "zzk", "zzl", C1871c8.class, "zzm", C1944g5.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i11 == 3) {
            return new C2019k5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2000j5(bArr);
        }
        if (i11 == 5) {
            return zzu;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10735F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final long m10736G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10737H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m10738I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final List m10739J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final int m10740K() {
        return this.zzh.size();
    }

    /* JADX INFO: renamed from: L */
    public final C1982i5 m10741L(int i10) {
        return (C1982i5) this.zzh.get(i10);
    }

    /* JADX INFO: renamed from: M */
    public final List m10742M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: N */
    public final List m10743N() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: O */
    public final int m10744O() {
        return this.zzl.size();
    }

    /* JADX INFO: renamed from: P */
    public final List m10745P() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: R */
    public final String m10746R() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m10747S() {
        return (this.zzb & Barcode.FORMAT_ITF) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final C1906e5 m10748U() {
        C1906e5 c1906e5 = this.zzp;
        return c1906e5 == null ? C1906e5.m10322L() : c1906e5;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m10749V() {
        return (this.zzb & Barcode.FORMAT_UPC_A) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final C2201u5 m10750W() {
        C2201u5 c2201u5 = this.zzr;
        return c2201u5 == null ? C2201u5.m11231J() : c2201u5;
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ void m10751Z(int i10, C1982i5 c1982i5) {
        c1982i5.getClass();
        InterfaceC2189tb interfaceC2189tb = this.zzh;
        if (!interfaceC2189tb.zza()) {
            this.zzh = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        this.zzh.set(i10, c1982i5);
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ void m10752a0() {
        this.zzi = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m10753b0() {
        this.zzl = AbstractC2025kb.m10775z();
    }
}
