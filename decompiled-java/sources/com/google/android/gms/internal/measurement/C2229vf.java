package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.vf */
/* JADX INFO: loaded from: classes.dex */
public final class C2229vf implements InterfaceC2211uf {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8963a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.sdk.collection.enable_extend_user_property_size", true);
        f8963a = c2004j9M10724b.m10726d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c2004j9M10724b.m10725c("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2211uf
    public final boolean zza() {
        return ((Boolean) f8963a.m11077d()).booleanValue();
    }
}
