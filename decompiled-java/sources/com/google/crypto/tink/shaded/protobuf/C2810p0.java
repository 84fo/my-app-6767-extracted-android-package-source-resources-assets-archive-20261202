package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2810p0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2804n0 f11034a = m14396c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2804n0 f11035b = new C2807o0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC2804n0 m14394a() {
        return f11034a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2804n0 m14395b() {
        return f11035b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2804n0 m14396c() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return (InterfaceC2804n0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
