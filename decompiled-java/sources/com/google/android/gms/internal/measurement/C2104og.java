package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.og */
/* JADX INFO: loaded from: classes.dex */
public final class C2104og implements InterfaceC2086ng {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8792a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f8792a = c2004j9M10724b.m10726d("measurement.session_stitching_token_enabled", false);
        c2004j9M10724b.m10726d("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2086ng
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2086ng
    public final boolean zzb() {
        return ((Boolean) f8792a.m11077d()).booleanValue();
    }
}
