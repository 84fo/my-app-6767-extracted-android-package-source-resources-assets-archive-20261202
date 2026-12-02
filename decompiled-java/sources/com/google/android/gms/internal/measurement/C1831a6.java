package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1831a6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1831a6 zzn;
    private int zzb;
    private long zzg;
    private long zzk;
    private C2064mc zzl = C2064mc.m10997a();
    private C2064mc zzm = C2064mc.m10997a();
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private String zzj = BuildConfig.FLAVOR;

    static {
        C1831a6 c1831a6 = new C1831a6();
        zzn = c1831a6;
        AbstractC2025kb.m10769t(C1831a6.class, c1831a6);
    }

    /* JADX INFO: renamed from: h0 */
    public static C2237w5 m9961h0() {
        return (C2237w5) zzn.m10787p();
    }

    /* JADX INFO: renamed from: i0 */
    public static C1831a6 m9962i0() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", C2255x5.f9001a, "zzm", C2273y5.f9026a});
        }
        if (i11 == 3) {
            return new C1831a6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2237w5(bArr);
        }
        if (i11 == 5) {
            return zzn;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m9964F(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m9965G() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m9966H(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m9967I() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m9968J(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m9969K() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m9970L(long j10) {
        this.zzb |= Barcode.FORMAT_ITF;
        this.zzk = j10;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Map m9971M() {
        if (!this.zzl.m11002f()) {
            this.zzl = this.zzl.m11000c();
        }
        return this.zzl;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ Map m9972N() {
        if (!this.zzm.m11002f()) {
            this.zzm = this.zzm.m11000c();
        }
        return this.zzm;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m9973P() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final String m9974R() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m9975S() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final String m9976U() {
        return this.zze;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m9977V() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final String m9978W() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m9979X() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final long m9980Y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m9981Z() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final String m9982a0() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m9983b0() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final String m9984c0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m9985d0() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final String m9986e0() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m9987f0() {
        return (this.zzb & Barcode.FORMAT_ITF) != 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final long m9988g0() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m9989j0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m9990k0() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m9991l0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m9992m0() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m9993n0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m9994o0() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m9995p0(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }
}
