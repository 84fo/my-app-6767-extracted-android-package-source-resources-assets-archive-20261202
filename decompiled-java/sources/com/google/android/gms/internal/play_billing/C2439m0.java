package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.C1691c;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1694f;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import p500v7.C11994a;
import p524w7.C12462k;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2439m0 {

    /* JADX INFO: renamed from: a */
    public static final int f9322a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static int m11932a(Intent intent, String str) {
        if (intent != null) {
            return m11946o(intent.getExtras(), "ProxyBillingActivity");
        }
        m11944m("ProxyBillingActivity", "Got null intent!");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m11933b(Bundle bundle, String str) {
        if (bundle == null) {
            m11944m(str, "Unexpected null bundle received!");
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            m11943l(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        m11944m(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m11934c(Bundle bundle, String str, String str2, long j10) {
        bundle.putString("playBillingLibraryVersion", C11994a.f44007a);
        if (str2 != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str2);
        }
        bundle.putLong("billingClientSessionId", j10);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m11935d(C1692d c1692d, EnumC2512s7 enumC2512s7) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", c1692d.m9330c());
        bundle.putString("DEBUG_MESSAGE", c1692d.m9328a());
        bundle.putInt("LOG_REASON", enumC2512s7.zza());
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static Bundle m11936e(C1692d c1692d, EnumC2512s7 enumC2512s7, String str) {
        Bundle bundleM11935d = m11935d(c1692d, enumC2512s7);
        if (str != null) {
            bundleM11935d.putString("ADDITIONAL_LOG_DETAILS", str);
        }
        return bundleM11935d;
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m11937f(C1691c c1691c, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, String str2, long j10, String str3, long j11) {
        Bundle bundle = new Bundle();
        m11934c(bundle, C11994a.f44007a, str2, j10);
        bundle.putLong("billingClientTransactionId", j11);
        if (c1691c.m9289d() != 0) {
            bundle.putInt("prorationMode", c1691c.m9289d());
        }
        if (!TextUtils.isEmpty(c1691c.m9292g())) {
            bundle.putString("accountId", c1691c.m9292g());
        }
        if (!TextUtils.isEmpty(c1691c.m9293h())) {
            bundle.putString("obfuscatedProfileId", c1691c.m9293h());
        }
        if (c1691c.m9299v()) {
            bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
        }
        if (!TextUtils.isEmpty(c1691c.m9295j())) {
            bundle.putString("oldSkuPurchaseToken", c1691c.m9295j());
        }
        c1691c.m9294i();
        if (!TextUtils.isEmpty(null)) {
            c1691c.m9294i();
            bundle.putString("oldSkuPurchaseId", null);
        }
        if (!TextUtils.isEmpty(c1691c.m9296k())) {
            bundle.putString("originalExternalTransactionId", c1691c.m9296k());
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("paymentsPurchaseParams", null);
        }
        if (z10 && z12) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z11 && z13) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z14) {
            bundle.putBoolean("enableAlternativeBilling", true);
        } else {
            c1691c.m9287a();
        }
        c1691c.m9290e();
        c1691c.m9288c();
        c1691c.m9287a();
        ArrayList arrayList = new ArrayList();
        Iterator it = c1691c.m9298m().iterator();
        while (it.hasNext()) {
            ((C1691c.b) it.next()).m9306a();
        }
        if (!arrayList.isEmpty()) {
            C2518t2 c2518t2M12144B = C2529u2.m12144B();
            c2518t2M12144B.m12115q(arrayList);
            bundle.putByteArray("subscriptionProductReplacementParamsList", ((C2529u2) c2518t2M12144B.m12024k()).m11710b());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public static Bundle m11938g(String str, String str2, ArrayList arrayList, String str3, String str4, C2306a c2306a, long j10) {
        Bundle bundle = new Bundle();
        m11934c(bundle, C11994a.f44007a, str2, j10);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(AbstractC2450n0.m11980m("subs", "inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList<>(AbstractC2450n0.m11979l("inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(AbstractC2450n0.m11979l("inapp")));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        if (c2306a.f9065a) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C1694f.b bVar = (C1694f.b) arrayList.get(i10);
            arrayList2.add(null);
            z10 |= !TextUtils.isEmpty(null);
            arrayList4.add(bVar.m9364a());
            z11 |= !TextUtils.isEmpty(bVar.m9364a());
            if (bVar.m9366d().equals("first_party")) {
                C2559x.m12196c(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                arrayList3.add(null);
            }
        }
        if (z10) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        if (z11) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    public static C1692d m11939h(Intent intent, String str) {
        if (intent != null) {
            C1692d.a aVarM9324d = C1692d.m9324d();
            aVarM9324d.m9334d(m11933b(intent.getExtras(), str));
            aVarM9324d.m9332b(m11940i(intent.getExtras(), str));
            return aVarM9324d.m9331a();
        }
        m11944m("BillingHelper", "Got null intent!");
        C1692d.a aVarM9324d2 = C1692d.m9324d();
        aVarM9324d2.m9334d(6);
        aVarM9324d2.m9332b("An internal error occurred.");
        return aVarM9324d2.m9331a();
    }

    /* JADX INFO: renamed from: i */
    public static String m11940i(Bundle bundle, String str) {
        if (bundle == null) {
            m11944m(str, "Unexpected null bundle received!");
            return BuildConfig.FLAVOR;
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            m11943l(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return BuildConfig.FLAVOR;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        m11944m(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: j */
    public static String m11941j(int i10) {
        return EnumC2427l.m11912a(i10).toString();
    }

    /* JADX INFO: renamed from: k */
    public static List m11942k(Bundle bundle, Set set) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            C12462k c12462kM11947p = m11947p(bundle.getString("INAPP_PURCHASE_DATA"), bundle.getString("INAPP_DATA_SIGNATURE"), set);
            if (c12462kM11947p == null) {
                m11943l("BillingHelper", "Couldn't find single purchase data as well.");
                return null;
            }
            arrayList.add(c12462kM11947p);
            return arrayList;
        }
        m11943l("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i10 = 0; i10 < stringArrayList.size() && i10 < stringArrayList2.size(); i10++) {
            C12462k c12462kM11947p2 = m11947p(stringArrayList.get(i10), stringArrayList2.get(i10), set);
            if (c12462kM11947p2 != null) {
                arrayList.add(c12462kM11947p2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static void m11943l(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            if (str2.isEmpty()) {
                Log.v(str, str2);
                return;
            }
            int i10 = 40000;
            while (!str2.isEmpty() && i10 > 0) {
                int iMin = Math.min(str2.length(), Math.min(4000, i10));
                Log.v(str, str2.substring(0, iMin));
                str2 = str2.substring(iMin);
                i10 -= iMin;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m11944m(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m11945n(String str, String str2, Throwable th2) {
        try {
            if (Log.isLoggable(str, 5)) {
                if (th2 == null) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, th2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m11946o(Bundle bundle, String str) {
        if (bundle != null) {
            return bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
        }
        m11944m(str, "Unexpected null bundle received!");
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static C12462k m11947p(String str, String str2, Set set) {
        C12462k c12462k = null;
        if (str == null || str2 == null) {
            m11943l("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            C12462k c12462k2 = new C12462k(str, str2);
            try {
                set.isEmpty();
                return c12462k2;
            } catch (JSONException e10) {
                e = e10;
                c12462k = c12462k2;
                m11944m("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
                return c12462k;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }
}
