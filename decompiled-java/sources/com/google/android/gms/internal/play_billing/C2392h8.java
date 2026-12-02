package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2392h8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2392h8 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private String zzo = BuildConfig.FLAVOR;
    private String zzp = BuildConfig.FLAVOR;
    private String zzq = BuildConfig.FLAVOR;
    private String zzr = BuildConfig.FLAVOR;

    static {
        C2392h8 c2392h8 = new C2392h8();
        zzb = c2392h8;
        AbstractC2520t4.m12117i(C2392h8.class, c2392h8);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m11828B(C2392h8 c2392h8, long j10) {
        c2392h8.zzd |= Barcode.FORMAT_UPC_A;
        c2392h8.zzn = 912213584L;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m11829C(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= 4;
        c2392h8.zzg = str;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11830D(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= Barcode.FORMAT_UPC_E;
        c2392h8.zzo = str;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m11831E(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= 8192;
        c2392h8.zzr = str;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m11832F(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= Barcode.FORMAT_AZTEC;
        c2392h8.zzq = str;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m11833G(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= Barcode.FORMAT_PDF417;
        c2392h8.zzp = str;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m11834H(C2392h8 c2392h8, int i10) {
        c2392h8.zzd |= 16384;
        c2392h8.zzs = i10;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m11835I(C2392h8 c2392h8, boolean z10) {
        c2392h8.zzd |= 64;
        c2392h8.zzk = z10;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m11836J(C2392h8 c2392h8, String str) {
        str.getClass();
        c2392h8.zzd |= 1;
        c2392h8.zze = str;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m11837K(C2392h8 c2392h8, String str) {
        c2392h8.zzd |= 2;
        c2392h8.zzf = str;
    }

    /* JADX INFO: renamed from: L */
    public static C2359e8 m11838L() {
        return (C2359e8) zzb.m12135r();
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m11840N(C2392h8 c2392h8, int i10) {
        c2392h8.zzd |= Barcode.FORMAT_ITF;
        c2392h8.zzl = i10;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m11841O(C2392h8 c2392h8, int i10) {
        c2392h8.zzd |= Barcode.FORMAT_QR_CODE;
        c2392h8.zzm = i10;
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m11842P(C2392h8 c2392h8, int i10) {
        c2392h8.zzd |= 8;
        c2392h8.zzh = i10;
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ void m11843Q(C2392h8 c2392h8, long j10) {
        c2392h8.zzd |= 16;
        c2392h8.zzi = j10;
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m11844R(C2392h8 c2392h8, long j10) {
        c2392h8.zzd |= 32;
        c2392h8.zzj = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new C2392h8();
        }
        C2381g8 c2381g8 = null;
        if (i11 == 4) {
            return new C2359e8(c2381g8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
