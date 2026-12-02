package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.eg */
/* JADX INFO: loaded from: classes.dex */
public final class C1917eg implements InterfaceC1898dg {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8438a;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        f8438a = c2004j9M10724b.m10726d("measurement.add_first_launch_logging_timestamp.service", false);
        c2004j9M10724b.m10725c("measurement.id.add_first_launch_logging_timestamp.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1898dg
    public final boolean zza() {
        return ((Boolean) f8438a.m11077d()).booleanValue();
    }
}
