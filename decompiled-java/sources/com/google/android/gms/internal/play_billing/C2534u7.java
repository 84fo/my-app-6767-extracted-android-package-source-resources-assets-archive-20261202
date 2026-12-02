package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2534u7 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2534u7 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;

    static {
        C2534u7 c2534u7 = new C2534u7();
        zzb = c2534u7;
        AbstractC2520t4.m12117i(C2534u7.class, c2534u7);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m12168B(C2534u7 c2534u7, int i10) {
        c2534u7.zzd |= 1;
        c2534u7.zze = i10;
    }

    /* JADX INFO: renamed from: C */
    public static C2490q7 m12169C() {
        return (C2490q7) zzb.m12135r();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m12171E(C2534u7 c2534u7, String str) {
        c2534u7.zzd |= 8;
        c2534u7.zzh = str;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m12172F(C2534u7 c2534u7, String str) {
        str.getClass();
        c2534u7.zzd |= 2;
        c2534u7.zzf = str;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m12173G(C2534u7 c2534u7, int i10) {
        c2534u7.zzd |= 32;
        c2534u7.zzj = i10;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m12174H(C2534u7 c2534u7, int i10) {
        c2534u7.zzd |= 16;
        c2534u7.zzi = i10;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m12175I(C2534u7 c2534u7, EnumC2512s7 enumC2512s7) {
        c2534u7.zzg = enumC2512s7.zza();
        c2534u7.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", C2501r7.f9385a, "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C2534u7();
        }
        C2523t7 c2523t7 = null;
        if (i11 == 4) {
            return new C2490q7(c2523t7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
