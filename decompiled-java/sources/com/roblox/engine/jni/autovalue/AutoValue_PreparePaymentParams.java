package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_PreparePaymentParams extends PreparePaymentParams {
    private final String currencyCode;
    private final boolean isInApp;
    private final String paymentMethod;
    private final String paymentSessionId;
    private final String productId;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_PreparePaymentParams$a */
    public static final class C3093a extends PreparePaymentParams.AbstractC3103a {

        /* JADX INFO: renamed from: a */
        public String f12586a;

        /* JADX INFO: renamed from: b */
        public String f12587b;

        /* JADX INFO: renamed from: c */
        public String f12588c;

        /* JADX INFO: renamed from: d */
        public String f12589d;

        /* JADX INFO: renamed from: e */
        public boolean f12590e;

        /* JADX INFO: renamed from: f */
        public byte f12591f;

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: a */
        public PreparePaymentParams mo16228a() {
            String str;
            String str2;
            if (this.f12591f == 1 && (str = this.f12586a) != null && (str2 = this.f12589d) != null) {
                return new AutoValue_PreparePaymentParams(str, this.f12587b, this.f12588c, str2, this.f12590e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12586a == null) {
                sb2.append(" productId");
            }
            if (this.f12589d == null) {
                sb2.append(" paymentMethod");
            }
            if ((1 & this.f12591f) == 0) {
                sb2.append(" isInApp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: b */
        public PreparePaymentParams.AbstractC3103a mo16229b(String str) {
            this.f12587b = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: c */
        public PreparePaymentParams.AbstractC3103a mo16230c(boolean z10) {
            this.f12590e = z10;
            this.f12591f = (byte) (this.f12591f | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: d */
        public PreparePaymentParams.AbstractC3103a mo16231d(String str) {
            if (str == null) {
                throw new NullPointerException("Null paymentMethod");
            }
            this.f12589d = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: e */
        public PreparePaymentParams.AbstractC3103a mo16232e(String str) {
            this.f12588c = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams.AbstractC3103a
        /* JADX INFO: renamed from: f */
        public PreparePaymentParams.AbstractC3103a mo16233f(String str) {
            if (str == null) {
                throw new NullPointerException("Null productId");
            }
            this.f12586a = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams
    public String currencyCode() {
        return this.currencyCode;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof PreparePaymentParams) {
            PreparePaymentParams preparePaymentParams = (PreparePaymentParams) obj;
            if (this.productId.equals(preparePaymentParams.productId()) && ((str = this.currencyCode) != null ? str.equals(preparePaymentParams.currencyCode()) : preparePaymentParams.currencyCode() == null) && ((str2 = this.paymentSessionId) != null ? str2.equals(preparePaymentParams.paymentSessionId()) : preparePaymentParams.paymentSessionId() == null) && this.paymentMethod.equals(preparePaymentParams.paymentMethod()) && this.isInApp == preparePaymentParams.isInApp()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.productId.hashCode() ^ 1000003) * 1000003;
        String str = this.currencyCode;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.paymentSessionId;
        return ((((iHashCode2 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ this.paymentMethod.hashCode()) * 1000003) ^ (this.isInApp ? 1231 : 1237);
    }

    @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams
    public boolean isInApp() {
        return this.isInApp;
    }

    @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams
    public String paymentMethod() {
        return this.paymentMethod;
    }

    @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams
    public String paymentSessionId() {
        return this.paymentSessionId;
    }

    @Override // com.roblox.engine.jni.autovalue.PreparePaymentParams
    public String productId() {
        return this.productId;
    }

    public String toString() {
        return "PreparePaymentParams{productId=" + this.productId + ", currencyCode=" + this.currencyCode + ", paymentSessionId=" + this.paymentSessionId + ", paymentMethod=" + this.paymentMethod + ", isInApp=" + this.isInApp + "}";
    }

    private AutoValue_PreparePaymentParams(String str, String str2, String str3, String str4, boolean z10) {
        this.productId = str;
        this.currencyCode = str2;
        this.paymentSessionId = str3;
        this.paymentMethod = str4;
        this.isInApp = z10;
    }
}
