package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2166s6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2166s6 zzj;
    private int zzb;
    private InterfaceC2189tb zzd = AbstractC2025kb.m10775z();
    private String zze = BuildConfig.FLAVOR;
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        C2166s6 c2166s6 = new C2166s6();
        zzj = c2166s6;
        AbstractC2025kb.m10769t(C2166s6.class, c2166s6);
    }

    /* JADX INFO: renamed from: P */
    public static C2148r6 m11165P() {
        return (C2148r6) zzj.m10787p();
    }

    /* JADX INFO: renamed from: c0 */
    private final void m11167c0() {
        InterfaceC2189tb interfaceC2189tb = this.zzd;
        if (interfaceC2189tb.zza()) {
            return;
        }
        this.zzd = AbstractC2025kb.m10765B(interfaceC2189tb);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", C2238w6.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2166s6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2148r6(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m11168F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final int m11169G() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: H */
    public final C2238w6 m11170H(int i10) {
        return (C2238w6) this.zzd.get(i10);
    }

    /* JADX INFO: renamed from: I */
    public final String m11171I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m11172J() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final long m11173K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m11174L() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final long m11175M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m11176N() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final int m11177O() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m11178R(int i10, C2238w6 c2238w6) {
        c2238w6.getClass();
        m11167c0();
        this.zzd.set(i10, c2238w6);
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m11179S(C2238w6 c2238w6) {
        c2238w6.getClass();
        m11167c0();
        this.zzd.add(c2238w6);
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m11180U(Iterable iterable) {
        m11167c0();
        AbstractC2223v9.m11294h(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m11181V() {
        this.zzd = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m11182W(int i10) {
        m11167c0();
        this.zzd.remove(i10);
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m11183X(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m11184Y(long j10) {
        this.zzb |= 2;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ void m11185Z(long j10) {
        this.zzb |= 4;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ void m11186a0(long j10) {
        this.zzb |= 16;
        this.zzi = j10;
    }
}
