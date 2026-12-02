package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import je.C6866n;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2151r9 implements InterfaceC2258x8 {

    /* JADX INFO: renamed from: f */
    public static final Map f8858f = new C12396a();

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f8859a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences.OnSharedPreferenceChangeListener f8860b;

    /* JADX INFO: renamed from: d */
    public volatile Map f8862d;

    /* JADX INFO: renamed from: c */
    public final Object f8861c = new Object();

    /* JADX INFO: renamed from: e */
    public final List f8863e = new ArrayList();

    public C2151r9(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f8859a = sharedPreferences;
    }

    /* JADX INFO: renamed from: c */
    public static C2151r9 m11151c(Context context, String str, Runnable runnable) {
        final C2151r9 c2151r9;
        SharedPreferences sharedPreferencesM10680a;
        if (C2096o8.m11032a() && !str.startsWith("direct_boot:") && !C2096o8.m11034c(context)) {
            return null;
        }
        synchronized (C2151r9.class) {
            Map map = f8858f;
            c2151r9 = (C2151r9) map.get(str);
            if (c2151r9 == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (C2096o8.m11032a()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesM10680a = C1996j1.m10680a(context, str.substring(12), 0, C1921f1.f8446a);
                    } else {
                        sharedPreferencesM10680a = C1996j1.m10680a(context, str, 0, C1921f1.f8446a);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    c2151r9 = new C2151r9(sharedPreferencesM10680a, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.q9
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f8834a.m11153e(sharedPreferences, str2);
                        }
                    };
                    c2151r9.f8860b = onSharedPreferenceChangeListener;
                    c2151r9.f8859a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, c2151r9);
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
            }
        }
        return c2151r9;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m11152d() {
        try {
            Map map = f8858f;
            for (C2151r9 c2151r9 : map.values()) {
                c2151r9.f8859a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) C6866n.m28866l(c2151r9.f8860b));
            }
            map.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2258x8
    /* JADX INFO: renamed from: b */
    public final Object mo10000b(String str) {
        Map<String, ?> map = this.f8862d;
        if (map == null) {
            synchronized (this.f8861c) {
                try {
                    map = this.f8862d;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f8859a.getAll();
                            this.f8862d = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m11153e(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f8861c) {
            this.f8862d = null;
            AbstractC2115p9.m11076c();
        }
        synchronized (this) {
            try {
                Iterator it = this.f8863e.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2204u8) it.next()).zza();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
