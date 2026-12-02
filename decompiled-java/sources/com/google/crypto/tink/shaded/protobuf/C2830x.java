package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x */
/* JADX INFO: loaded from: classes2.dex */
public class C2830x implements InterfaceC2816r0 {

    /* JADX INFO: renamed from: a */
    public static final C2830x f11203a = new C2830x();

    /* JADX INFO: renamed from: c */
    public static C2830x m14662c() {
        return f11203a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
    /* JADX INFO: renamed from: a */
    public InterfaceC2813q0 mo14233a(Class<?> cls) {
        if (!AbstractC2832y.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC2813q0) AbstractC2832y.m14665B(cls.asSubclass(AbstractC2832y.class)).m14688p();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
    /* JADX INFO: renamed from: b */
    public boolean mo14234b(Class<?> cls) {
        return AbstractC2832y.class.isAssignableFrom(cls);
    }
}
