package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_OOAPPurchaseFinishedParams extends OOAPPurchaseFinishedParams {
    private final String currencyCode;
    private final String description;
    private final String displayPrice;
    private final String nativeProductId;
    private final float price;
    private final String productId;
    private final String robloxPurchaseInfo;
    private final int robuxAmount;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_OOAPPurchaseFinishedParams$a */
    public static final class C3092a extends OOAPPurchaseFinishedParams.AbstractC3102a {

        /* JADX INFO: renamed from: a */
        public String f12577a;

        /* JADX INFO: renamed from: b */
        public String f12578b;

        /* JADX INFO: renamed from: c */
        public int f12579c;

        /* JADX INFO: renamed from: d */
        public String f12580d;

        /* JADX INFO: renamed from: e */
        public String f12581e;

        /* JADX INFO: renamed from: f */
        public float f12582f;

        /* JADX INFO: renamed from: g */
        public String f12583g;

        /* JADX INFO: renamed from: h */
        public String f12584h;

        /* JADX INFO: renamed from: i */
        public byte f12585i;

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: a */
        public OOAPPurchaseFinishedParams mo16219a() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            if (this.f12585i == 3 && (str = this.f12577a) != null && (str2 = this.f12578b) != null && (str3 = this.f12580d) != null && (str4 = this.f12581e) != null && (str5 = this.f12583g) != null && (str6 = this.f12584h) != null) {
                return new AutoValue_OOAPPurchaseFinishedParams(str, str2, this.f12579c, str3, str4, this.f12582f, str5, str6);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12577a == null) {
                sb2.append(" productId");
            }
            if (this.f12578b == null) {
                sb2.append(" nativeProductId");
            }
            if ((this.f12585i & 1) == 0) {
                sb2.append(" robuxAmount");
            }
            if (this.f12580d == null) {
                sb2.append(" description");
            }
            if (this.f12581e == null) {
                sb2.append(" displayPrice");
            }
            if ((this.f12585i & 2) == 0) {
                sb2.append(" price");
            }
            if (this.f12583g == null) {
                sb2.append(" currencyCode");
            }
            if (this.f12584h == null) {
                sb2.append(" robloxPurchaseInfo");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: b */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16220b(String str) {
            if (str == null) {
                throw new NullPointerException("Null currencyCode");
            }
            this.f12583g = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: c */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16221c(String str) {
            if (str == null) {
                throw new NullPointerException("Null description");
            }
            this.f12580d = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: d */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16222d(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayPrice");
            }
            this.f12581e = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: e */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16223e(String str) {
            if (str == null) {
                throw new NullPointerException("Null nativeProductId");
            }
            this.f12578b = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: f */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16224f(float f10) {
            this.f12582f = f10;
            this.f12585i = (byte) (this.f12585i | 2);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: g */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16225g(String str) {
            if (str == null) {
                throw new NullPointerException("Null productId");
            }
            this.f12577a = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: h */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16226h(String str) {
            if (str == null) {
                throw new NullPointerException("Null robloxPurchaseInfo");
            }
            this.f12584h = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams.AbstractC3102a
        /* JADX INFO: renamed from: i */
        public OOAPPurchaseFinishedParams.AbstractC3102a mo16227i(int i10) {
            this.f12579c = i10;
            this.f12585i = (byte) (this.f12585i | 1);
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String currencyCode() {
        return this.currencyCode;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String description() {
        return this.description;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String displayPrice() {
        return this.displayPrice;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OOAPPurchaseFinishedParams) {
            OOAPPurchaseFinishedParams oOAPPurchaseFinishedParams = (OOAPPurchaseFinishedParams) obj;
            if (this.productId.equals(oOAPPurchaseFinishedParams.productId()) && this.nativeProductId.equals(oOAPPurchaseFinishedParams.nativeProductId()) && this.robuxAmount == oOAPPurchaseFinishedParams.robuxAmount() && this.description.equals(oOAPPurchaseFinishedParams.description()) && this.displayPrice.equals(oOAPPurchaseFinishedParams.displayPrice()) && Float.floatToIntBits(this.price) == Float.floatToIntBits(oOAPPurchaseFinishedParams.price()) && this.currencyCode.equals(oOAPPurchaseFinishedParams.currencyCode()) && this.robloxPurchaseInfo.equals(oOAPPurchaseFinishedParams.robloxPurchaseInfo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((this.productId.hashCode() ^ 1000003) * 1000003) ^ this.nativeProductId.hashCode()) * 1000003) ^ this.robuxAmount) * 1000003) ^ this.description.hashCode()) * 1000003) ^ this.displayPrice.hashCode()) * 1000003) ^ Float.floatToIntBits(this.price)) * 1000003) ^ this.currencyCode.hashCode()) * 1000003) ^ this.robloxPurchaseInfo.hashCode();
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String nativeProductId() {
        return this.nativeProductId;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public float price() {
        return this.price;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String productId() {
        return this.productId;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public String robloxPurchaseInfo() {
        return this.robloxPurchaseInfo;
    }

    @Override // com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams
    public int robuxAmount() {
        return this.robuxAmount;
    }

    public String toString() {
        return "OOAPPurchaseFinishedParams{productId=" + this.productId + ", nativeProductId=" + this.nativeProductId + ", robuxAmount=" + this.robuxAmount + ", description=" + this.description + ", displayPrice=" + this.displayPrice + ", price=" + this.price + ", currencyCode=" + this.currencyCode + ", robloxPurchaseInfo=" + this.robloxPurchaseInfo + "}";
    }

    private AutoValue_OOAPPurchaseFinishedParams(String str, String str2, int i10, String str3, String str4, float f10, String str5, String str6) {
        this.productId = str;
        this.nativeProductId = str2;
        this.robuxAmount = i10;
        this.description = str3;
        this.displayPrice = str4;
        this.price = f10;
        this.currencyCode = str5;
        this.robloxPurchaseInfo = str6;
    }
}
