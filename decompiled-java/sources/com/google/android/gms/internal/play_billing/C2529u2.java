package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2529u2 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2529u2 zzb;
    private InterfaceC2575y4 zzd = AbstractC2520t4.m12124x();

    static {
        C2529u2 c2529u2 = new C2529u2();
        zzb = c2529u2;
        AbstractC2520t4.m12117i(C2529u2.class, c2529u2);
    }

    /* JADX INFO: renamed from: B */
    public static C2518t2 m12144B() {
        return (C2518t2) zzb.m12135r();
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m12146D(C2529u2 c2529u2, Iterable iterable) {
        InterfaceC2575y4 interfaceC2575y4 = c2529u2.zzd;
        if (!interfaceC2575y4.zzc()) {
            int size = interfaceC2575y4.size();
            c2529u2.zzd = interfaceC2575y4.mo11719s(size + size);
        }
        AbstractC2332c3.m11709d(iterable, c2529u2.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C2507s2.class});
        }
        if (i11 == 3) {
            return new C2529u2();
        }
        C2540v2 c2540v2 = null;
        if (i11 == 4) {
            return new C2518t2(c2540v2);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
