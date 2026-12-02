package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.pf */
/* JADX INFO: loaded from: classes.dex */
public final class C2121pf implements InterfaceC2103of {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8816a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.gbraid_campaign.gbraid.client", true);
        f8816a = c2004j9M10724b.m10726d("measurement.gbraid_campaign.stop_lgclid", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2103of
    public final boolean zza() {
        return ((Boolean) f8816a.m11077d()).booleanValue();
    }
}
