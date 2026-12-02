package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import p519w1.C12405j;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2222v8 {

    /* JADX INFO: renamed from: a */
    public final C12405j f8943a;

    public C2222v8(C12405j c12405j) {
        this.f8943a = c12405j;
    }

    /* JADX INFO: renamed from: a */
    public final String m11293a(Uri uri, String str, String str2, String str3) {
        C12405j c12405j = uri != null ? (C12405j) this.f8943a.get(uri.toString()) : null;
        if (c12405j == null) {
            return null;
        }
        return (String) c12405j.get(BuildConfig.FLAVOR.concat(str3));
    }
}
