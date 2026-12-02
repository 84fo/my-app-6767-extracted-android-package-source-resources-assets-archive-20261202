package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2835z0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2831x0 f11225a = m14730c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2831x0 f11226b = new C2833y0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC2831x0 m14728a() {
        return f11225a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2831x0 m14729b() {
        return f11226b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2831x0 m14730c() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return (InterfaceC2831x0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
