package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1870c7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1870c7 zzh;
    private int zzb;
    private InterfaceC2189tb zzd = AbstractC2025kb.m10775z();
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private int zzg;

    static {
        C1870c7 c1870c7 = new C1870c7();
        zzh = c1870c7;
        AbstractC2025kb.m10769t(C1870c7.class, c1870c7);
    }

    /* JADX INFO: renamed from: M */
    public static C2292z6 m10099M() {
        return (C2292z6) zzh.m10787p();
    }

    /* JADX INFO: renamed from: N */
    public static C2292z6 m10100N(C1870c7 c1870c7) {
        C1950gb c1950gbM10787p = zzh.m10787p();
        c1950gbM10787p.m10621x(c1870c7);
        return (C2292z6) c1950gbM10787p;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", C1908e7.class, "zze", "zzf", "zzg", C1851b7.f8298a});
        }
        if (i11 == 3) {
            return new C1870c7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2292z6(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m10102F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final int m10103G() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: H */
    public final C1908e7 m10104H(int i10) {
        return (C1908e7) this.zzd.get(i10);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10105I() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m10106J() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10107K() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final String m10108L() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10109O(int i10, C1908e7 c1908e7) {
        c1908e7.getClass();
        m10115X();
        this.zzd.set(i10, c1908e7);
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m10110P(C1908e7 c1908e7) {
        c1908e7.getClass();
        m10115X();
        this.zzd.add(c1908e7);
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m10111R(Iterable iterable) {
        m10115X();
        AbstractC2223v9.m11294h(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m10112S() {
        this.zzd = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m10113U(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m10114V(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: X */
    public final void m10115X() {
        InterfaceC2189tb interfaceC2189tb = this.zzd;
        if (interfaceC2189tb.zza()) {
            return;
        }
        this.zzd = AbstractC2025kb.m10765B(interfaceC2189tb);
    }
}
