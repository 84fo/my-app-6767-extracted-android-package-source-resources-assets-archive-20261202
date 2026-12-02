package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2293z7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2293z7 zzf;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();

    static {
        C2293z7 c2293z7 = new C2293z7();
        zzf = c2293z7;
        AbstractC2025kb.m10769t(C2293z7.class, c2293z7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", C1947g8.class});
        }
        if (i11 == 3) {
            return new C2293z7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2275y7(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m11520F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final List m11521G() {
        return this.zze;
    }
}
