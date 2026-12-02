package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2789i0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2783g0 f10960a = m14006c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2783g0 f10961b = new C2786h0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC2783g0 m14004a() {
        return f10960a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2783g0 m14005b() {
        return f10961b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2783g0 m14006c() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return (InterfaceC2783g0) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
