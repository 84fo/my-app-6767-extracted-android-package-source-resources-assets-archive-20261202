package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PreparePaymentParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.PreparePaymentParams$a */
    public static abstract class AbstractC3103a {
        /* JADX INFO: renamed from: a */
        public abstract PreparePaymentParams mo16228a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3103a mo16229b(String str);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3103a mo16230c(boolean z10);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3103a mo16231d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3103a mo16232e(String str);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3103a mo16233f(String str);
    }

    public static AbstractC3103a builder() {
        return new AutoValue_PreparePaymentParams.C3093a();
    }

    public abstract String currencyCode();

    public abstract boolean isInApp();

    public abstract String paymentMethod();

    public abstract String paymentSessionId();

    public abstract String productId();
}
