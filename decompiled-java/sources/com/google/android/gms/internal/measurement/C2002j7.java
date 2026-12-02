package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2002j7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2002j7 zzg;
    private InterfaceC2171sb zzb = AbstractC2025kb.m10773x();
    private InterfaceC2171sb zzd = AbstractC2025kb.m10773x();
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzf = AbstractC2025kb.m10775z();

    static {
        C2002j7 c2002j7 = new C2002j7();
        zzg = c2002j7;
        AbstractC2025kb.m10769t(C2002j7.class, c2002j7);
    }

    /* JADX INFO: renamed from: N */
    public static C1984i7 m10703N() {
        return (C1984i7) zzg.m10787p();
    }

    /* JADX INFO: renamed from: O */
    public static C2002j7 m10704O() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", C2130q6.class, "zzf", C2040l7.class});
        }
        if (i11 == 3) {
            return new C2002j7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1984i7(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m10706F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: G */
    public final int m10707G() {
        return this.zzb.size();
    }

    /* JADX INFO: renamed from: H */
    public final List m10708H() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: I */
    public final int m10709I() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: J */
    public final List m10710J() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    public final int m10711K() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: L */
    public final List m10712L() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: M */
    public final int m10713M() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m10714P(Iterable iterable) {
        InterfaceC2171sb interfaceC2171sb = this.zzb;
        if (!interfaceC2171sb.zza()) {
            this.zzb = AbstractC2025kb.m10774y(interfaceC2171sb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzb);
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m10715R() {
        this.zzb = AbstractC2025kb.m10773x();
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m10716S(Iterable iterable) {
        InterfaceC2171sb interfaceC2171sb = this.zzd;
        if (!interfaceC2171sb.zza()) {
            this.zzd = AbstractC2025kb.m10774y(interfaceC2171sb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m10717U() {
        this.zzd = AbstractC2025kb.m10773x();
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m10718V(Iterable iterable) {
        InterfaceC2189tb interfaceC2189tb = this.zze;
        if (!interfaceC2189tb.zza()) {
            this.zze = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        AbstractC2223v9.m11294h(iterable, this.zze);
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m10719W() {
        this.zze = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m10720X(Iterable iterable) {
        InterfaceC2189tb interfaceC2189tb = this.zzf;
        if (!interfaceC2189tb.zza()) {
            this.zzf = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzf);
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m10721Y() {
        this.zzf = AbstractC2025kb.m10775z();
    }
}
