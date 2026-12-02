package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2535u8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2535u8 zzb;
    private int zzd;
    private InterfaceC2575y4 zze = AbstractC2520t4.m12124x();
    private String zzf = BuildConfig.FLAVOR;
    private boolean zzg;

    static {
        C2535u8 c2535u8 = new C2535u8();
        zzb = c2535u8;
        AbstractC2520t4.m12117i(C2535u8.class, c2535u8);
    }

    /* JADX INFO: renamed from: C */
    public static C2535u8 m12177C() {
        return zzb;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m12178D(C2535u8 c2535u8, boolean z10) {
        c2535u8.zzd |= 2;
        c2535u8.zzg = z10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C2513s8.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2535u8();
        }
        C2524t8 c2524t8 = null;
        if (i11 == 4) {
            return new C2480p8(c2524t8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
