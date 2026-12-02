package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.pe */
/* JADX INFO: loaded from: classes.dex */
public final class C2120pe implements InterfaceC2102oe {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8815a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.client.3p_consent_state_v1", true);
        f8815a = c2004j9M10724b.m10725c("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2102oe
    public final long zza() {
        return ((Long) f8815a.m11077d()).longValue();
    }
}
