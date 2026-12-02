package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xg */
/* JADX INFO: loaded from: classes.dex */
public final class C2266xg implements InterfaceC2248wg {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f9015a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f9015a = c2004j9M10724b.m10726d("measurement.tcf.consent_fix", true);
        c2004j9M10724b.m10726d("measurement.tcf.client", true);
        c2004j9M10724b.m10726d("measurement.tcf.empty_pref_fix", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2248wg
    public final boolean zza() {
        return ((Boolean) f9015a.m11077d()).booleanValue();
    }
}
