package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.se */
/* JADX INFO: loaded from: classes.dex */
public final class C2174se implements InterfaceC2156re {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8894a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f8895b;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c2004j9M10724b.m10726d("measurement.set_default_event_parameters_with_backfill.service", true);
        c2004j9M10724b.m10725c("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f8894a = c2004j9M10724b.m10726d("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f8895b = c2004j9M10724b.m10726d("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c2004j9M10724b.m10726d("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2156re
    public final boolean zza() {
        return ((Boolean) f8894a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2156re
    public final boolean zzb() {
        return ((Boolean) f8895b.m11077d()).booleanValue();
    }
}
