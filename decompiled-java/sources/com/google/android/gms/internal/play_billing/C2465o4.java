package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2465o4 implements InterfaceC2543v5 {

    /* JADX INFO: renamed from: a */
    public static final C2465o4 f9349a = new C2465o4();

    /* JADX INFO: renamed from: c */
    public static C2465o4 m12012c() {
        return f9349a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2543v5
    /* JADX INFO: renamed from: a */
    public final InterfaceC2532u5 mo11971a(Class cls) {
        if (!AbstractC2520t4.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC2532u5) AbstractC2520t4.m12121t(cls.asSubclass(AbstractC2520t4.class)).mo11648p(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2543v5
    /* JADX INFO: renamed from: b */
    public final boolean mo11972b(Class cls) {
        return AbstractC2520t4.class.isAssignableFrom(cls);
    }
}
