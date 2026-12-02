package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2004j9 {

    /* JADX INFO: renamed from: a */
    public final Uri f8518a;

    /* JADX INFO: renamed from: b */
    public final String f8519b;

    /* JADX INFO: renamed from: c */
    public final String f8520c;

    /* JADX INFO: renamed from: d */
    public final boolean f8521d;

    /* JADX INFO: renamed from: e */
    public final boolean f8522e;

    public C2004j9(String str, Uri uri, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, InterfaceC6858f interfaceC6858f) {
        this.f8518a = uri;
        this.f8519b = BuildConfig.FLAVOR;
        this.f8520c = BuildConfig.FLAVOR;
        this.f8521d = z10;
        this.f8522e = z12;
    }

    /* JADX INFO: renamed from: a */
    public final C2004j9 m10723a() {
        String str = this.f8519b;
        if (str.isEmpty()) {
            return new C2004j9(null, this.f8518a, str, this.f8520c, true, false, this.f8522e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    /* JADX INFO: renamed from: b */
    public final C2004j9 m10724b() {
        return new C2004j9(null, this.f8518a, this.f8519b, this.f8520c, this.f8521d, false, true, false, null);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2115p9 m10725c(String str, long j10) {
        Long lValueOf = Long.valueOf(j10);
        Object obj = AbstractC2115p9.f8806g;
        return new C1929f9(this, str, lValueOf, true);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC2115p9 m10726d(String str, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Object obj = AbstractC2115p9.f8806g;
        return new C1948g9(this, str, boolValueOf, true);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC2115p9 m10727e(String str, double d10) {
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = AbstractC2115p9.f8806g;
        return new C1967h9(this, "measurement.test.double_flag", dValueOf, true);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC2115p9 m10728f(String str, String str2) {
        Object obj = AbstractC2115p9.f8806g;
        return new C1986i9(this, str, str2, true);
    }

    public C2004j9(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false, false, false, null);
    }
}
