package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C2818s {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2812q<?> f11062a = new C2815r();

    /* JADX INFO: renamed from: b */
    public static final AbstractC2812q<?> f11063b = m14532c();

    /* JADX INFO: renamed from: a */
    public static AbstractC2812q<?> m14530a() {
        AbstractC2812q<?> abstractC2812q = f11063b;
        if (abstractC2812q != null) {
            return abstractC2812q;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC2812q<?> m14531b() {
        return f11062a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC2812q<?> m14532c() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return (AbstractC2812q) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
