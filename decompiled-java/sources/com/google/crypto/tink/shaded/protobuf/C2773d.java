package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C2773d {

    /* JADX INFO: renamed from: a */
    public static boolean f10898a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f10899b = m13773a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    public static final boolean f10900c;

    static {
        f10900c = (f10898a || m13773a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static <T> Class<T> m13773a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m13774b() {
        return f10899b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13775c() {
        if (f10898a) {
            return true;
        }
        return (f10899b == null || f10900c) ? false : true;
    }
}
