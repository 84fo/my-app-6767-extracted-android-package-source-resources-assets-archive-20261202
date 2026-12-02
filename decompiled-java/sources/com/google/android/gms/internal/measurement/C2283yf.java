package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.yf */
/* JADX INFO: loaded from: classes.dex */
public final class C2283yf implements InterfaceC2265xf {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f9032a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f9033b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC2115p9 f9034c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC2115p9 f9035d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC2115p9 f9036e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC2115p9 f9037f;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f9032a = c2004j9M10724b.m10726d("measurement.test.boolean_flag", false);
        f9033b = c2004j9M10724b.m10725c("measurement.test.cached_long_flag", -1L);
        f9034c = c2004j9M10724b.m10727e("measurement.test.double_flag", -3.0d);
        f9035d = c2004j9M10724b.m10725c("measurement.test.int_flag", -2L);
        f9036e = c2004j9M10724b.m10725c("measurement.test.long_flag", -1L);
        f9037f = c2004j9M10724b.m10728f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final boolean zza() {
        return ((Boolean) f9032a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final long zzb() {
        return ((Long) f9033b.m11077d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final double zzc() {
        return ((Double) f9034c.m11077d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final long zzd() {
        return ((Long) f9035d.m11077d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final long zze() {
        return ((Long) f9036e.m11077d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265xf
    public final String zzf() {
        return (String) f9037f.m11077d();
    }
}
