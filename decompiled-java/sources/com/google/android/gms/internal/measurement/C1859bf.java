package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bf */
/* JADX INFO: loaded from: classes.dex */
public final class C1859bf implements InterfaceC1840af {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8374a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f8375b;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.collection.event_safelist", true);
        f8374a = c2004j9M10724b.m10726d("measurement.service.store_null_safelist", true);
        f8375b = c2004j9M10724b.m10726d("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1840af
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1840af
    public final boolean zzb() {
        return ((Boolean) f8374a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1840af
    public final boolean zzc() {
        return ((Boolean) f8375b.m11077d()).booleanValue();
    }
}
