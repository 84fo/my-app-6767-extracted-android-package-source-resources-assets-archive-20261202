package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2238w6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2238w6 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzi = AbstractC2025kb.m10775z();

    static {
        C2238w6 c2238w6 = new C2238w6();
        zzj = c2238w6;
        AbstractC2025kb.m10769t(C2238w6.class, c2238w6);
    }

    /* JADX INFO: renamed from: S */
    public static C2220v6 m11355S() {
        return (C2220v6) zzj.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", C2238w6.class});
        }
        if (i11 == 3) {
            return new C2238w6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2220v6(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m11357F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final String m11358G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m11359H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m11360I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m11361J() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final long m11362K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m11363L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final float m11364M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m11365N() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final double m11366O() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: P */
    public final List m11367P() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: R */
    public final int m11368R() {
        return this.zzi.size();
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m11369U(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m11370V(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m11371W() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m11372X(long j10) {
        this.zzb |= 4;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m11373Y() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ void m11374Z(double d10) {
        this.zzb |= 16;
        this.zzh = d10;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ void m11375a0() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m11376b0(C2238w6 c2238w6) {
        c2238w6.getClass();
        m11379f0();
        this.zzi.add(c2238w6);
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m11377c0(Iterable iterable) {
        m11379f0();
        AbstractC2223v9.m11294h(iterable, this.zzi);
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ void m11378d0() {
        this.zzi = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m11379f0() {
        InterfaceC2189tb interfaceC2189tb = this.zzi;
        if (interfaceC2189tb.zza()) {
            return;
        }
        this.zzi = AbstractC2025kb.m10765B(interfaceC2189tb);
    }
}
