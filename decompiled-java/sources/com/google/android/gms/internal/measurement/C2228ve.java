package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ve */
/* JADX INFO: loaded from: classes.dex */
public final class C2228ve implements InterfaceC2210ue {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8961a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f8962b;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f8961a = c2004j9M10724b.m10726d("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        f8962b = c2004j9M10724b.m10726d("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2210ue
    public final boolean zza() {
        return ((Boolean) f8961a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2210ue
    public final boolean zzb() {
        return ((Boolean) f8962b.m11077d()).booleanValue();
    }
}
