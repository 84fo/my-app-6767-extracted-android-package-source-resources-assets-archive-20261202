package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bg */
/* JADX INFO: loaded from: classes.dex */
public final class C1860bg implements InterfaceC1841ag {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2115p9 f8376a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2115p9 f8377b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC2115p9 f8378c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC2115p9 f8379d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC2115p9 f8380e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC2115p9 f8381f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC2115p9 f8382g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC2115p9 f8383h;

    static {
        C2004j9 c2004j9M10724b = new C2004j9(C1910e9.m10505a("com.google.android.gms.measurement")).m10723a().m10724b();
        c2004j9M10724b.m10726d("measurement.rb.attribution.ad_campaign_info", true);
        c2004j9M10724b.m10726d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f8376a = c2004j9M10724b.m10726d("measurement.rb.attribution.client2", true);
        f8377b = c2004j9M10724b.m10726d("measurement.rb.attribution.followup1.service", false);
        c2004j9M10724b.m10726d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f8378c = c2004j9M10724b.m10726d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        c2004j9M10724b.m10726d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f8379d = c2004j9M10724b.m10726d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f8380e = c2004j9M10724b.m10726d("measurement.rb.attribution.retry_disposition", false);
        f8381f = c2004j9M10724b.m10726d("measurement.rb.attribution.service", true);
        f8382g = c2004j9M10724b.m10726d("measurement.rb.attribution.enable_trigger_redaction", true);
        f8383h = c2004j9M10724b.m10726d("measurement.rb.attribution.uuid_generation", true);
        c2004j9M10724b.m10725c("measurement.id.rb.attribution.retry_disposition", 0L);
        c2004j9M10724b.m10726d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    /* JADX INFO: renamed from: c */
    public final boolean mo10038c() {
        return ((Boolean) f8381f.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    /* JADX INFO: renamed from: d */
    public final boolean mo10039d() {
        return ((Boolean) f8383h.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zzb() {
        return ((Boolean) f8376a.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zzc() {
        return ((Boolean) f8377b.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zzd() {
        return ((Boolean) f8378c.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zze() {
        return ((Boolean) f8379d.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zzf() {
        return ((Boolean) f8380e.m11077d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1841ag
    public final boolean zzh() {
        return ((Boolean) f8382g.m11077d()).booleanValue();
    }
}
