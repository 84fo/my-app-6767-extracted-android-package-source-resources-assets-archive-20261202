package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2202u6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2202u6 zzf;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private long zze;

    static {
        C2202u6 c2202u6 = new C2202u6();
        zzf = c2202u6;
        AbstractC2025kb.m10769t(C2202u6.class, c2202u6);
    }

    /* JADX INFO: renamed from: F */
    public static C2184t6 m11237F() {
        return (C2184t6) zzf.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2202u6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2184t6(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m11239G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m11240H(long j10) {
        this.zzb |= 2;
        this.zze = j10;
    }
}
