package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.fe */
/* JADX INFO: loaded from: classes.dex */
public final class C1934fe implements InterfaceC1915ee {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8450a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f8450a = c2004j9M10724b.m10726d("measurement.service.ad_impression.convert_value_to_double", true);
        c2004j9M10724b.m10726d("measurement.service.separate_public_internal_event_blacklisting", true);
        c2004j9M10724b.m10726d("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1915ee
    public final boolean zza() {
        return ((Boolean) f8450a.m11077d()).booleanValue();
    }
}
