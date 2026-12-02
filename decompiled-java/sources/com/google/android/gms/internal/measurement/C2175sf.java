package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.sf */
/* JADX INFO: loaded from: classes.dex */
public final class C2175sf implements InterfaceC2157rf {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8896a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.gmscore_feature_tracking", true);
        f8896a = c2004j9M10724b.m10726d("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2157rf
    public final boolean zza() {
        return ((Boolean) f8896a.m11077d()).booleanValue();
    }
}
