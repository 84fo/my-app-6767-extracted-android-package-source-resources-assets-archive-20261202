package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2404i9 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2404i9 zzb;
    private int zzd;
    private C2534u7 zze;
    private long zzf;

    static {
        C2404i9 c2404i9 = new C2404i9();
        zzb = c2404i9;
        AbstractC2520t4.m12117i(C2404i9.class, c2404i9);
    }

    /* JADX INFO: renamed from: B */
    public static C2371f9 m11881B() {
        return (C2371f9) zzb.m12135r();
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11883D(C2404i9 c2404i9, C2534u7 c2534u7) {
        c2534u7.getClass();
        c2404i9.zze = c2534u7;
        c2404i9.zzd |= 1;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m11884E(C2404i9 c2404i9, long j10) {
        c2404i9.zzd |= 2;
        c2404i9.zzf = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2404i9();
        }
        C2393h9 c2393h9 = null;
        if (i11 == 4) {
            return new C2371f9(c2393h9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
