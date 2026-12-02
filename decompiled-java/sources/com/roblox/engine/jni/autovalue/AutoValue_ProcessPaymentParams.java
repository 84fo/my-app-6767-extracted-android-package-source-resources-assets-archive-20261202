package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_ProcessPaymentParams extends ProcessPaymentParams {
    private final String checkoutSessionId;
    private final boolean isInApp;
    private final String orderId;
    private final String packageName;
    private final String paymentProviderType;
    private final String productId;
    private final String token;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_ProcessPaymentParams$a */
    public static final class C3094a extends ProcessPaymentParams.AbstractC3104a {

        /* JADX INFO: renamed from: a */
        public String f12592a;

        /* JADX INFO: renamed from: b */
        public String f12593b;

        /* JADX INFO: renamed from: c */
        public String f12594c;

        /* JADX INFO: renamed from: d */
        public String f12595d;

        /* JADX INFO: renamed from: e */
        public String f12596e;

        /* JADX INFO: renamed from: f */
        public String f12597f;

        /* JADX INFO: renamed from: g */
        public boolean f12598g;

        /* JADX INFO: renamed from: h */
        public byte f12599h;

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: a */
        public ProcessPaymentParams mo16234a() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            if (this.f12599h == 1 && (str = this.f12593b) != null && (str2 = this.f12594c) != null && (str3 = this.f12595d) != null && (str4 = this.f12596e) != null && (str5 = this.f12597f) != null) {
                return new AutoValue_ProcessPaymentParams(this.f12592a, str, str2, str3, str4, str5, this.f12598g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12593b == null) {
                sb2.append(" paymentProviderType");
            }
            if (this.f12594c == null) {
                sb2.append(" productId");
            }
            if (this.f12595d == null) {
                sb2.append(" packageName");
            }
            if (this.f12596e == null) {
                sb2.append(" orderId");
            }
            if (this.f12597f == null) {
                sb2.append(" token");
            }
            if ((1 & this.f12599h) == 0) {
                sb2.append(" isInApp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: b */
        public ProcessPaymentParams.AbstractC3104a mo16235b(String str) {
            this.f12592a = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: c */
        public ProcessPaymentParams.AbstractC3104a mo16236c(boolean z10) {
            this.f12598g = z10;
            this.f12599h = (byte) (this.f12599h | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: d */
        public ProcessPaymentParams.AbstractC3104a mo16237d(String str) {
            if (str == null) {
                throw new NullPointerException("Null orderId");
            }
            this.f12596e = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: e */
        public ProcessPaymentParams.AbstractC3104a mo16238e(String str) {
            if (str == null) {
                throw new NullPointerException("Null packageName");
            }
            this.f12595d = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: f */
        public ProcessPaymentParams.AbstractC3104a mo16239f(String str) {
            if (str == null) {
                throw new NullPointerException("Null paymentProviderType");
            }
            this.f12593b = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: g */
        public ProcessPaymentParams.AbstractC3104a mo16240g(String str) {
            if (str == null) {
                throw new NullPointerException("Null productId");
            }
            this.f12594c = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams.AbstractC3104a
        /* JADX INFO: renamed from: h */
        public ProcessPaymentParams.AbstractC3104a mo16241h(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f12597f = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String checkoutSessionId() {
        return this.checkoutSessionId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProcessPaymentParams) {
            ProcessPaymentParams processPaymentParams = (ProcessPaymentParams) obj;
            String str = this.checkoutSessionId;
            if (str != null ? str.equals(processPaymentParams.checkoutSessionId()) : processPaymentParams.checkoutSessionId() == null) {
                if (this.paymentProviderType.equals(processPaymentParams.paymentProviderType()) && this.productId.equals(processPaymentParams.productId()) && this.packageName.equals(processPaymentParams.packageName()) && this.orderId.equals(processPaymentParams.orderId()) && this.token.equals(processPaymentParams.token()) && this.isInApp == processPaymentParams.isInApp()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.checkoutSessionId;
        return (((((((((((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.paymentProviderType.hashCode()) * 1000003) ^ this.productId.hashCode()) * 1000003) ^ this.packageName.hashCode()) * 1000003) ^ this.orderId.hashCode()) * 1000003) ^ this.token.hashCode()) * 1000003) ^ (this.isInApp ? 1231 : 1237);
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public boolean isInApp() {
        return this.isInApp;
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String orderId() {
        return this.orderId;
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String packageName() {
        return this.packageName;
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String paymentProviderType() {
        return this.paymentProviderType;
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String productId() {
        return this.productId;
    }

    public String toString() {
        return "ProcessPaymentParams{checkoutSessionId=" + this.checkoutSessionId + ", paymentProviderType=" + this.paymentProviderType + ", productId=" + this.productId + ", packageName=" + this.packageName + ", orderId=" + this.orderId + ", token=" + this.token + ", isInApp=" + this.isInApp + "}";
    }

    @Override // com.roblox.engine.jni.autovalue.ProcessPaymentParams
    public String token() {
        return this.token;
    }

    private AutoValue_ProcessPaymentParams(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        this.checkoutSessionId = str;
        this.paymentProviderType = str2;
        this.productId = str3;
        this.packageName = str4;
        this.orderId = str5;
        this.token = str6;
        this.isInApp = z10;
    }
}
