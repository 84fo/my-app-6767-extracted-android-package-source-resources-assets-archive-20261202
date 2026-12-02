package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import je.C6866n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1996j1 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f8512a = new C1978i1();

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m10680a(Context context, String str, int i10, AbstractC1902e1 abstractC1902e1) {
        C2268y0.m11439a();
        SharedPreferencesC1959h1 sharedPreferencesC1959h1 = str.equals(BuildConfig.FLAVOR) ? new SharedPreferencesC1959h1() : null;
        if (sharedPreferencesC1959h1 != null) {
            return sharedPreferencesC1959h1;
        }
        ThreadLocal threadLocal = f8512a;
        C6866n.m28858d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            return context.getSharedPreferences(str, 0);
        } finally {
            f8512a.set(Boolean.TRUE);
        }
    }
}
