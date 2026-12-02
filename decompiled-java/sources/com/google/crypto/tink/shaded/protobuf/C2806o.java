package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C2806o {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f11022a = m14371c();

    /* JADX INFO: renamed from: a */
    public static C2809p m14369a() {
        C2809p c2809pM14370b = m14370b("getEmptyRegistry");
        return c2809pM14370b != null ? c2809pM14370b : C2809p.f11030c;
    }

    /* JADX INFO: renamed from: b */
    public static final C2809p m14370b(String str) {
        Class<?> cls = f11022a;
        if (cls == null) {
            return null;
        }
        try {
            return (C2809p) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m14371c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
