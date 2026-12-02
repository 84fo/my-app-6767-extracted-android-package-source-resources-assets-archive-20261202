package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.rg */
/* JADX INFO: loaded from: classes.dex */
public final class C2158rg implements InterfaceC2140qg {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8865a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f8865a = c2004j9M10724b.m10726d("measurement.client.sessions.enable_fix_background_engagement", false);
        c2004j9M10724b.m10726d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        c2004j9M10724b.m10725c("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2140qg
    public final boolean zza() {
        return ((Boolean) f8865a.m11077d()).booleanValue();
    }
}
