package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativePurchaseContext {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.NativePurchaseContext$a */
    public static abstract class AbstractC3101a {
        /* JADX INFO: renamed from: a */
        public abstract NativePurchaseContext mo16215a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3101a mo16216b(boolean z10);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3101a mo16217c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3101a mo16218d(String str);
    }

    public static AbstractC3101a builder() {
        return new AutoValue_NativePurchaseContext.C3091a();
    }

    public static NativePurchaseContext create(String str, String str2, boolean z10) {
        return builder().mo16217c(str).mo16218d(str2).mo16216b(z10).mo16215a();
    }

    public abstract boolean isInApp();

    public abstract String paymentSessionId();

    public abstract String purchaseType();
}
