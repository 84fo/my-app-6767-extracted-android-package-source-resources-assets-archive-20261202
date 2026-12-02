package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2022k8 {

    /* JADX INFO: renamed from: a */
    public static InterfaceC2003j8 f8535a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m10758a(InterfaceC2003j8 interfaceC2003j8) {
        if (f8535a != null) {
            throw new IllegalStateException("init() already called");
        }
        f8535a = interfaceC2003j8;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized InterfaceC2003j8 m10759b() {
        try {
            if (f8535a == null) {
                m10758a(new C2078n8());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f8535a;
    }
}
