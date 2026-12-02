package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ef */
/* JADX INFO: loaded from: classes.dex */
public final class C1916ef implements InterfaceC1897df {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8435a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f8436b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC2115p9 f8437c;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f8435a = c2004j9M10724b.m10726d("measurement.audience.refresh_event_count_filters_timestamp", false);
        f8436b = c2004j9M10724b.m10726d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f8437c = c2004j9M10724b.m10726d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1897df
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1897df
    public final boolean zzb() {
        return ((Boolean) f8435a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1897df
    public final boolean zzc() {
        return ((Boolean) f8436b.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1897df
    public final boolean zzd() {
        return ((Boolean) f8437c.m11077d()).booleanValue();
    }
}
