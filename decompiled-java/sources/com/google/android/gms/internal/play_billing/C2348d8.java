package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2348d8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2348d8 zzb;
    private int zzd;
    private int zzf;
    private C2534u7 zzi;
    private boolean zzj;
    private boolean zzk;
    private C2360e9 zzl;
    private String zze = BuildConfig.FLAVOR;
    private InterfaceC2564x4 zzg = AbstractC2520t4.m12123w();
    private InterfaceC2575y4 zzh = AbstractC2520t4.m12124x();

    static {
        C2348d8 c2348d8 = new C2348d8();
        zzb = c2348d8;
        AbstractC2520t4.m12117i(C2348d8.class, c2348d8);
    }

    /* JADX INFO: renamed from: B */
    public static C2315a8 m11746B() {
        return (C2315a8) zzb.m12135r();
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11748D(C2348d8 c2348d8, EnumC2589z7 enumC2589z7) {
        enumC2589z7.getClass();
        InterfaceC2564x4 interfaceC2564x4 = c2348d8.zzg;
        if (!interfaceC2564x4.zzc()) {
            int size = interfaceC2564x4.size();
            c2348d8.zzg = interfaceC2564x4.mo11719s(size + size);
        }
        c2348d8.zzg.mo12154z(enumC2589z7.zza());
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m11749E(C2348d8 c2348d8, C2534u7 c2534u7) {
        c2534u7.getClass();
        c2348d8.zzi = c2534u7;
        c2348d8.zzd |= 4;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m11750F(C2348d8 c2348d8, String str) {
        c2348d8.zzd |= 1;
        c2348d8.zze = "ProxyBillingBroadcastReceiver";
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m11751G(C2348d8 c2348d8, C2360e9 c2360e9) {
        c2360e9.getClass();
        c2348d8.zzl = c2360e9;
        c2348d8.zzd |= 32;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m11752H(C2348d8 c2348d8, int i10) {
        c2348d8.zzf = i10 - 1;
        c2348d8.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", C2326b8.f9102a, "zzg", C2578y7.f9594a, "zzh", C2316a9.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new C2348d8();
        }
        C2337c8 c2337c8 = null;
        if (i11 == 4) {
            return new C2315a8(c2337c8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
