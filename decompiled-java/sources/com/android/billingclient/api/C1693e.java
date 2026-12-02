package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1693e {

    /* JADX INFO: renamed from: a */
    public final String f7402a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f7403b;

    /* JADX INFO: renamed from: c */
    public final String f7404c;

    /* JADX INFO: renamed from: d */
    public final String f7405d;

    /* JADX INFO: renamed from: e */
    public final String f7406e;

    /* JADX INFO: renamed from: f */
    public final String f7407f;

    /* JADX INFO: renamed from: g */
    public final String f7408g;

    /* JADX INFO: renamed from: h */
    public final String f7409h;

    /* JADX INFO: renamed from: i */
    public final String f7410i;

    /* JADX INFO: renamed from: j */
    public final List f7411j;

    /* JADX INFO: renamed from: k */
    public final List f7412k;

    /* JADX INFO: renamed from: com.android.billingclient.api.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f7413a;

        /* JADX INFO: renamed from: b */
        public final int f7414b;

        public a(JSONObject jSONObject) {
            this.f7413a = jSONObject.getInt("commitmentPaymentsCount");
            this.f7414b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f7415a;

        /* JADX INFO: renamed from: b */
        public final long f7416b;

        /* JADX INFO: renamed from: c */
        public final String f7417c;

        /* JADX INFO: renamed from: d */
        public final String f7418d;

        /* JADX INFO: renamed from: e */
        public final String f7419e;

        /* JADX INFO: renamed from: f */
        public final String f7420f;

        /* JADX INFO: renamed from: g */
        public final List f7421g;

        /* JADX INFO: renamed from: h */
        public final Long f7422h;

        /* JADX INFO: renamed from: i */
        public final a f7423i;

        /* JADX INFO: renamed from: j */
        public final e f7424j;

        /* JADX INFO: renamed from: k */
        public final C14008b f7425k;

        /* JADX INFO: renamed from: l */
        public final String f7426l;

        /* JADX INFO: renamed from: m */
        public final c f7427m;

        /* JADX INFO: renamed from: n */
        public final d f7428n;

        /* JADX INFO: renamed from: o */
        public final C1697i f7429o;

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final Integer f7430a;

            /* JADX INFO: renamed from: b */
            public final C14007a f7431b;

            /* JADX INFO: renamed from: com.android.billingclient.api.e$b$a$a, reason: collision with other inner class name */
            public static final class C14007a {

                /* JADX INFO: renamed from: a */
                public final String f7432a;

                /* JADX INFO: renamed from: b */
                public final long f7433b;

                /* JADX INFO: renamed from: c */
                public final String f7434c;

                public C14007a(JSONObject jSONObject) {
                    this.f7432a = jSONObject.optString("formattedDiscountAmount");
                    this.f7433b = jSONObject.optLong("discountAmountMicros");
                    this.f7434c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            public a(JSONObject jSONObject) {
                this.f7430a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f7431b = jSONObjectOptJSONObject != null ? new C14007a(jSONObjectOptJSONObject) : null;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$b, reason: collision with other inner class name */
        public static final class C14008b {

            /* JADX INFO: renamed from: a */
            public final int f7435a;

            /* JADX INFO: renamed from: b */
            public final int f7436b;

            public C14008b(JSONObject jSONObject) {
                this.f7435a = jSONObject.getInt("maximumQuantity");
                this.f7436b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$c */
        public static final class c {

            /* JADX INFO: renamed from: a */
            public final long f7437a;

            /* JADX INFO: renamed from: b */
            public final long f7438b;

            public c(JSONObject jSONObject) {
                this.f7437a = jSONObject.getLong("preorderReleaseTimeMillis");
                this.f7438b = jSONObject.getLong("preorderPresaleEndTimeMillis");
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$d */
        public static final class d {

            /* JADX INFO: renamed from: a */
            public final String f7439a;

            /* JADX INFO: renamed from: b */
            public final String f7440b;

            public d(JSONObject jSONObject) {
                this.f7439a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f7440b = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.e$b$e */
        public static final class e {

            /* JADX INFO: renamed from: a */
            public final Long f7441a;

            /* JADX INFO: renamed from: b */
            public final Long f7442b;

            public e(JSONObject jSONObject) {
                this.f7441a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f7442b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        public b(JSONObject jSONObject) {
            this.f7415a = jSONObject.optString("formattedPrice");
            this.f7416b = jSONObject.optLong("priceAmountMicros");
            this.f7417c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f7418d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f7419e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f7420f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f7421g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f7421g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f7422h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f7423i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f7424j = jSONObjectOptJSONObject2 == null ? null : new e(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f7425k = jSONObjectOptJSONObject3 == null ? null : new C14008b(jSONObjectOptJSONObject3);
            this.f7426l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.f7427m = jSONObjectOptJSONObject4 == null ? null : new c(jSONObjectOptJSONObject4);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f7428n = jSONObjectOptJSONObject5 == null ? null : new d(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f7429o = jSONObjectOptJSONObject6 != null ? new C1697i(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public String m9344a() {
            return this.f7415a;
        }

        /* JADX INFO: renamed from: b */
        public String m9345b() {
            return this.f7418d;
        }

        /* JADX INFO: renamed from: c */
        public long m9346c() {
            return this.f7416b;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public String m9347d() {
            return this.f7417c;
        }

        /* JADX INFO: renamed from: e */
        public final C1697i m9348e() {
            return this.f7429o;
        }

        /* JADX INFO: renamed from: f */
        public final String m9349f() {
            return this.f7426l;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f7443a;

        /* JADX INFO: renamed from: b */
        public final long f7444b;

        /* JADX INFO: renamed from: c */
        public final String f7445c;

        /* JADX INFO: renamed from: d */
        public final String f7446d;

        /* JADX INFO: renamed from: e */
        public final int f7447e;

        /* JADX INFO: renamed from: f */
        public final int f7448f;

        public c(JSONObject jSONObject) {
            this.f7446d = jSONObject.optString("billingPeriod");
            this.f7445c = jSONObject.optString("priceCurrencyCode");
            this.f7443a = jSONObject.optString("formattedPrice");
            this.f7444b = jSONObject.optLong("priceAmountMicros");
            this.f7448f = jSONObject.optInt("recurrenceMode");
            this.f7447e = jSONObject.optInt("billingCycleCount");
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public String m9350a() {
            return this.f7443a;
        }

        /* JADX INFO: renamed from: b */
        public long m9351b() {
            return this.f7444b;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public String m9352c() {
            return this.f7445c;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final List f7449a;

        public d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f7449a = arrayList;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public List<c> m9353a() {
            return this.f7449a;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final String f7450a;

        /* JADX INFO: renamed from: b */
        public final String f7451b;

        /* JADX INFO: renamed from: c */
        public final String f7452c;

        /* JADX INFO: renamed from: d */
        public final d f7453d;

        /* JADX INFO: renamed from: e */
        public final List f7454e;

        /* JADX INFO: renamed from: f */
        public final a f7455f;

        public e(JSONObject jSONObject) throws JSONException {
            this.f7450a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f7451b = true == strOptString.isEmpty() ? null : strOptString;
            this.f7452c = jSONObject.getString("offerIdToken");
            this.f7453d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f7455f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString(Title.type);
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new c(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f7454e = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public String m9354a() {
            return this.f7451b;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public String m9355b() {
            return this.f7452c;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public d m9356c() {
            return this.f7453d;
        }
    }

    public C1693e(String str) {
        this.f7402a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f7403b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f7404c = strOptString;
        String strOptString2 = jSONObject.optString(Payload.TYPE);
        this.f7405d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f7406e = jSONObject.optString(Title.type);
        this.f7407f = jSONObject.optString("name");
        this.f7408g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f7409h = jSONObject.optString("skuDetailsToken");
        this.f7410i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new e(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f7411j = arrayList;
        } else {
            this.f7411j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f7403b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f7403b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f7412k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f7412k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f7412k = arrayList2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m9335a() {
        return this.f7408g;
    }

    /* JADX INFO: renamed from: b */
    public b m9336b() {
        List list = this.f7412k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    /* JADX INFO: renamed from: c */
    public List<b> m9337c() {
        return this.f7412k;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public String m9338d() {
        return this.f7404c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public String m9339e() {
        return this.f7405d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1693e) {
            return TextUtils.equals(this.f7402a, ((C1693e) obj).f7402a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public List<e> m9340f() {
        return this.f7411j;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final String m9341g() {
        return this.f7403b.optString("packageName");
    }

    /* JADX INFO: renamed from: h */
    public final String m9342h() {
        return this.f7409h;
    }

    public int hashCode() {
        return this.f7402a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final String m9343i(String str) {
        List<b> list;
        if (!TextUtils.isEmpty(str) && (list = this.f7412k) != null && !list.isEmpty()) {
            for (b bVar : list) {
                if (!TextUtils.isEmpty(bVar.m9349f()) && Objects.equals(bVar.m9345b(), str)) {
                    return bVar.m9349f();
                }
            }
        }
        return this.f7410i;
    }

    @NonNull
    public String toString() {
        List list = this.f7411j;
        return "ProductDetails{jsonString='" + this.f7402a + "', parsedJson=" + this.f7403b.toString() + ", productId='" + this.f7404c + "', productType='" + this.f7405d + "', title='" + this.f7406e + "', productDetailsToken='" + this.f7409h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
