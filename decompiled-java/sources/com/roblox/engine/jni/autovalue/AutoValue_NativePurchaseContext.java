package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_NativePurchaseContext extends NativePurchaseContext {
    private final boolean isInApp;
    private final String paymentSessionId;
    private final String purchaseType;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_NativePurchaseContext$a */
    public static final class C3091a extends NativePurchaseContext.AbstractC3101a {

        /* JADX INFO: renamed from: a */
        public String f12573a;

        /* JADX INFO: renamed from: b */
        public String f12574b;

        /* JADX INFO: renamed from: c */
        public boolean f12575c;

        /* JADX INFO: renamed from: d */
        public byte f12576d;

        @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext.AbstractC3101a
        /* JADX INFO: renamed from: a */
        public NativePurchaseContext mo16215a() {
            String str;
            if (this.f12576d == 1 && (str = this.f12574b) != null) {
                return new AutoValue_NativePurchaseContext(this.f12573a, str, this.f12575c);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12574b == null) {
                sb2.append(" purchaseType");
            }
            if ((1 & this.f12576d) == 0) {
                sb2.append(" isInApp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext.AbstractC3101a
        /* JADX INFO: renamed from: b */
        public NativePurchaseContext.AbstractC3101a mo16216b(boolean z10) {
            this.f12575c = z10;
            this.f12576d = (byte) (this.f12576d | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext.AbstractC3101a
        /* JADX INFO: renamed from: c */
        public NativePurchaseContext.AbstractC3101a mo16217c(String str) {
            this.f12573a = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext.AbstractC3101a
        /* JADX INFO: renamed from: d */
        public NativePurchaseContext.AbstractC3101a mo16218d(String str) {
            if (str == null) {
                throw new NullPointerException("Null purchaseType");
            }
            this.f12574b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NativePurchaseContext) {
            NativePurchaseContext nativePurchaseContext = (NativePurchaseContext) obj;
            String str = this.paymentSessionId;
            if (str != null ? str.equals(nativePurchaseContext.paymentSessionId()) : nativePurchaseContext.paymentSessionId() == null) {
                if (this.purchaseType.equals(nativePurchaseContext.purchaseType()) && this.isInApp == nativePurchaseContext.isInApp()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.paymentSessionId;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.purchaseType.hashCode()) * 1000003) ^ (this.isInApp ? 1231 : 1237);
    }

    @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext
    public boolean isInApp() {
        return this.isInApp;
    }

    @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext
    public String paymentSessionId() {
        return this.paymentSessionId;
    }

    @Override // com.roblox.engine.jni.autovalue.NativePurchaseContext
    public String purchaseType() {
        return this.purchaseType;
    }

    public String toString() {
        return "NativePurchaseContext{paymentSessionId=" + this.paymentSessionId + ", purchaseType=" + this.purchaseType + ", isInApp=" + this.isInApp + "}";
    }

    private AutoValue_NativePurchaseContext(String str, String str2, boolean z10) {
        this.paymentSessionId = str;
        this.purchaseType = str2;
        this.isInApp = z10;
    }
}
