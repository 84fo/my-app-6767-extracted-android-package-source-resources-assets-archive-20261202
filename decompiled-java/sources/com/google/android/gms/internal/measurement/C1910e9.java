package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1910e9 {

    /* JADX INFO: renamed from: a */
    public static final C12396a f8429a = new C12396a();

    /* JADX INFO: renamed from: a */
    public static synchronized Uri m10505a(String str) {
        C12396a c12396a = f8429a;
        Uri uri = (Uri) c12396a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c12396a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
