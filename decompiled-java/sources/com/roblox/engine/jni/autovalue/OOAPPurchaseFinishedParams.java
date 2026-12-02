package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OOAPPurchaseFinishedParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams$a */
    public static abstract class AbstractC3102a {
        /* JADX INFO: renamed from: a */
        public abstract OOAPPurchaseFinishedParams mo16219a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3102a mo16220b(String str);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3102a mo16221c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3102a mo16222d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3102a mo16223e(String str);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3102a mo16224f(float f10);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3102a mo16225g(String str);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3102a mo16226h(String str);

        /* JADX INFO: renamed from: i */
        public abstract AbstractC3102a mo16227i(int i10);
    }

    public static AbstractC3102a builder() {
        return new AutoValue_OOAPPurchaseFinishedParams.C3092a();
    }

    public abstract String currencyCode();

    public abstract String description();

    public abstract String displayPrice();

    public abstract String nativeProductId();

    public abstract float price();

    public abstract String productId();

    public abstract String robloxPurchaseInfo();

    public abstract int robuxAmount();
}
