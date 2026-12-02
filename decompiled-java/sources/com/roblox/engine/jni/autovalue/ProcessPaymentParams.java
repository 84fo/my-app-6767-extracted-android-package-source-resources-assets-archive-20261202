package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ProcessPaymentParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.ProcessPaymentParams$a */
    public static abstract class AbstractC3104a {
        /* JADX INFO: renamed from: a */
        public abstract ProcessPaymentParams mo16234a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3104a mo16235b(String str);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3104a mo16236c(boolean z10);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3104a mo16237d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3104a mo16238e(String str);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3104a mo16239f(String str);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3104a mo16240g(String str);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3104a mo16241h(String str);
    }

    public static AbstractC3104a builder() {
        return new AutoValue_ProcessPaymentParams.C3094a();
    }

    public abstract String checkoutSessionId();

    public abstract boolean isInApp();

    public abstract String orderId();

    public abstract String packageName();

    public abstract String paymentProviderType();

    public abstract String productId();

    public abstract String token();
}
