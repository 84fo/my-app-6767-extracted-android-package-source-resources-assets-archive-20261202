package com.roblox.client.purchase;

import androidx.annotation.NonNull;
import bi.C1336h;
import com.roblox.engine.jni.autovalue.PreparePaymentParams;
import dj.C3861g;
import dj.C3862h;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p294mi.C8075j;
import p294mi.InterfaceC8071f;
import p294mi.InterfaceC8077l;
import p338oi.C9698b;
import p340ok.C9721q;
import p340ok.C9722r;
import p340ok.C9724t;
import p365pj.ValidatePurchaseResponsePayload;

/* JADX INFO: renamed from: com.roblox.client.purchase.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2998a {

    /* JADX INFO: renamed from: a */
    public InterfaceC8071f f11955a;

    /* JADX INFO: renamed from: b */
    public C3861g f11956b = C3861g.m19667b();

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$a */
    public class a implements InterfaceC8077l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ f f11957a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11958b;

        public a(f fVar, String str) {
            this.f11957a = fVar;
            this.f11958b = str;
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: a */
        public void mo15442a(C8075j c8075j) {
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            e eVar;
            ValidatePurchaseResponsePayload validatePurchaseResponsePayload;
            JSONException e10;
            String strM32884a = c8075j.m32884a();
            ValidatePurchaseResponsePayload validatePurchaseResponsePayload2 = null;
            if (strM32884a != null) {
                C9721q.m38948h("rbx.purchaseflow", "response Str " + strM32884a);
                C9721q.m38948h("rbx.purchaseflow", "response Code " + c8075j.m32885b());
                try {
                    JSONObject jSONObject = new JSONObject(new JSONObject(strM32884a).optString("providerPayload"));
                    long jOptLong = jSONObject.optLong("user_id");
                    String strOptString = jSONObject.optString("checkout_session_id");
                    validatePurchaseResponsePayload = new ValidatePurchaseResponsePayload(Long.valueOf(jOptLong), strOptString, null);
                    try {
                        C9721q.m38948h("rbx.purchaseflow", "Created validatePurchaseResponsePayload, userId: " + jOptLong + ", checkoutSessionId: " + strOptString);
                    } catch (JSONException e11) {
                        e10 = e11;
                        C9721q.m38945e("rbx.purchaseflow", "parsing response string failed: " + strM32884a + ", error: " + e10);
                        if (C1336h.m7066a().mo7145L0()) {
                            C2998a.this.f11956b.m19726z();
                        }
                    }
                } catch (JSONException e12) {
                    validatePurchaseResponsePayload = null;
                    e10 = e12;
                }
                validatePurchaseResponsePayload2 = validatePurchaseResponsePayload;
            }
            int iM32885b = c8075j.m32885b();
            if (iM32885b == 200) {
                C9721q.m38948h("rbx.purchaseflow", "Validation successful");
                eVar = e.OK;
                C2998a.this.f11956b.m19673B();
            } else if (iM32885b == 429) {
                C9721q.m38945e("rbx.purchaseflow", "Service has been rate limited to user.");
                C2998a.this.f11956b.m19678G();
                try {
                    int i10 = new JSONObject(strM32884a).getJSONArray("errors").getJSONObject(0).getInt("code");
                    eVar = (i10 == 7 || i10 == 6) ? e.LIMIT_UNDER_13 : e.LIMIT;
                } catch (JSONException unused) {
                }
            } else if (iM32885b == 500) {
                C9721q.m38945e("rbx.purchaseflow", "Server Error");
                eVar = e.UNKNOWN_ERROR;
                C2998a.this.f11956b.m19679H();
            } else if (iM32885b == 503) {
                C9721q.m38945e("rbx.purchaseflow", "Service has been turned off. Header response will include Retry-After in seconds.");
                eVar = e.RETRY;
                C2998a.this.f11956b.m19680I();
            } else if (iM32885b == 400) {
                C9721q.m38945e("rbx.purchaseflow", "Service has thrown an uknown exception.");
                eVar = e.UNKNOWN_ERROR;
                C2998a.this.f11956b.m19674C();
            } else if (iM32885b == 401) {
                C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request. Auth cookie is needed.");
                eVar = e.ERROR;
                C2998a.this.f11956b.m19675D();
            } else if (iM32885b == 403) {
                C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request. XSRF token is needed.");
                eVar = e.ERROR;
                C2998a.this.f11956b.m19676E();
            } else if (iM32885b != 404) {
                C9721q.m38945e("rbx.purchaseflow", "Validation unknown error");
                eVar = e.UNKNOWN_ERROR;
                C2998a.this.f11956b.m19681J();
            } else {
                C9721q.m38945e("rbx.purchaseflow", "{validateModel} is invalid.");
                eVar = e.ERROR;
                C2998a.this.f11956b.m19677F();
            }
            f fVar = this.f11957a;
            if (fVar != null) {
                fVar.mo15764a(eVar, this.f11958b, validatePurchaseResponsePayload2);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$b */
    public class b implements C3862h.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f11960a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11961b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f11962c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f11963d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f11964e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ f f11965f;

        public b(String str, String str2, String str3, String str4, boolean z10, f fVar) {
            this.f11960a = str;
            this.f11961b = str2;
            this.f11962c = str3;
            this.f11963d = str4;
            this.f11964e = z10;
            this.f11965f = fVar;
        }

        @Override // dj.C3862h.d
        /* JADX INFO: renamed from: a */
        public void mo15761a(boolean z10, int i10) {
            if (z10) {
                C2998a.this.m15756b(this.f11960a, this.f11961b, this.f11962c, this.f11963d, this.f11964e, this.f11965f);
                return;
            }
            f fVar = this.f11965f;
            if (fVar != null) {
                fVar.mo15764a(e.ERROR_CHECKING_BALANCE, this.f11961b, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$c */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11967a;

        static {
            int[] iArr = new int[d.values().length];
            f11967a = iArr;
            try {
                iArr[d.ValidationFailure_ExceedPurchaseLimit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11967a[d.ValidationFailure_UserUnder13ExceedPurchaseLimit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$d */
    public enum d {
        ValidationFailure_AgeValidation,
        ValidationFailure_DesktopPurchase,
        ValidationFailure_FraudCheck,
        ValidationFailure_ExceedPurchaseLimit,
        ValidationFailure_ParentalControl,
        ValidationFailure_MobileAppPurchase,
        ValidationFailure_UserUnder13ExceedPurchaseLimit,
        ValidationFailure_ProviderEligibility,
        ValidationFailure_ProductEligibility,
        ValidationFailure_SmartReroute,
        ValidationFailure_Unknown
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$e */
    public enum e {
        OK,
        ERROR,
        RETRY,
        LIMIT,
        LIMIT_UNDER_13,
        ERROR_CHECKING_BALANCE,
        UNKNOWN_ERROR
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.a$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo15764a(e eVar, String str, ValidatePurchaseResponsePayload validatePurchaseResponsePayload);
    }

    public C2998a(@NonNull InterfaceC8071f interfaceC8071f) {
        this.f11955a = interfaceC8071f;
    }

    /* JADX INFO: renamed from: b */
    public void m15756b(String str, String str2, String str3, String str4, boolean z10, f fVar) {
        ValidatePurchaseResponsePayload validatePurchaseResponsePayload = null;
        if (!C1336h.m7066a().mo7139K1() || !C9724t.m38977h()) {
            this.f11955a.mo32881a(str, str4 != null ? new C9698b(str2, str3, str4) : new C9698b(str2, str3), null, new a(fVar, str2)).m32859b();
            this.f11956b.m19672A();
            return;
        }
        PreparePaymentParams.AbstractC3103a abstractC3103aMo16230c = PreparePaymentParams.builder().mo16233f(str2).mo16229b(str3).mo16232e(str4).mo16231d(C9724t.m38981l() ? "VngGooglePlayStore" : "GooglePlayStore").mo16230c(z10);
        this.f11956b.m19672A();
        HashMap<String, String> mapNativeBeginPaymentsProtocolPurchaseV2 = IAPPurchaseManager.nativeBeginPaymentsProtocolPurchaseV2(abstractC3103aMo16230c.mo16228a());
        C9721q.m38948h("rbx.purchaseflow", "parsing response payload: " + mapNativeBeginPaymentsProtocolPurchaseV2);
        Integer numM38966a = C9722r.m38966a(mapNativeBeginPaymentsProtocolPurchaseV2, "response_code");
        Long lM38967b = C9722r.m38967b(mapNativeBeginPaymentsProtocolPurchaseV2, "user_id");
        String str5 = mapNativeBeginPaymentsProtocolPurchaseV2.get("checkout_session_id");
        if (numM38966a == null || lM38967b == null) {
            C9721q.m38951k("rbx.purchaseflow", "parsing response payload failed: " + mapNativeBeginPaymentsProtocolPurchaseV2);
            this.f11956b.m19726z();
        } else {
            validatePurchaseResponsePayload = new ValidatePurchaseResponsePayload(lM38967b, str5, null);
        }
        e eVarM15760f = m15760f(numM38966a, validatePurchaseResponsePayload);
        if (fVar != null) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: OnValidationCheckFinished start.");
            fVar.mo15764a(eVarM15760f, str2, validatePurchaseResponsePayload);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15757c(String str, String str2, String str3, String str4, f fVar) {
        m15756b(str, str2, str3, str4, false, fVar);
    }

    /* JADX INFO: renamed from: d */
    public void m15758d(String str, String str2, String str3, String str4, boolean z10, f fVar) {
        C9721q.m38948h("rbx.purchaseflow", "Get balance.");
        C3862h.m19727e().m19739m(new b(str, str2, str3, str4, z10, fVar), this.f11955a);
    }

    /* JADX INFO: renamed from: e */
    public void m15759e(String str, String str2, String str3, String str4, f fVar) {
        m15758d(str, str2, str3, str4, false, fVar);
    }

    /* JADX INFO: renamed from: f */
    public final e m15760f(Integer num, ValidatePurchaseResponsePayload validatePurchaseResponsePayload) {
        if (num == null) {
            C9721q.m38945e("rbx.purchaseflow", "Validation unknown error: responseCode is null");
            this.f11956b.m19681J();
            return e.UNKNOWN_ERROR;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 200) {
            C9721q.m38948h("rbx.purchaseflow", "Validation returns 200");
            this.f11956b.m19673B();
            if (validatePurchaseResponsePayload == null) {
                C9721q.m38951k("rbx.purchaseflow", "validatePurchaseResponsePayload is null in getPurchaseValidationResult.");
                this.f11956b.m19679H();
                return e.ERROR;
            }
            if (validatePurchaseResponsePayload.getFailureReason() == null) {
                return e.OK;
            }
            C9721q.m38945e("rbx.purchaseflow", "Validation returns " + validatePurchaseResponsePayload.getFailureReason());
            int i10 = c.f11967a[validatePurchaseResponsePayload.getFailureReason().ordinal()];
            if (i10 == 1) {
                this.f11956b.m19676E();
                return e.LIMIT;
            }
            if (i10 != 2) {
                this.f11956b.m19676E();
                return e.ERROR;
            }
            this.f11956b.m19676E();
            return e.LIMIT_UNDER_13;
        }
        if (iIntValue == 429) {
            C9721q.m38945e("rbx.purchaseflow", "Service has been rate limited to user.");
            this.f11956b.m19678G();
            return e.LIMIT;
        }
        if (iIntValue == 500) {
            C9721q.m38945e("rbx.purchaseflow", "Server Error");
            this.f11956b.m19679H();
            return e.UNKNOWN_ERROR;
        }
        if (iIntValue == 503) {
            C9721q.m38945e("rbx.purchaseflow", "Service has been turned off. Header response will include Retry-After in seconds.");
            this.f11956b.m19680I();
            return e.RETRY;
        }
        if (iIntValue == 400) {
            C9721q.m38945e("rbx.purchaseflow", "Service has thrown an unknown exception.");
            this.f11956b.m19674C();
            return e.UNKNOWN_ERROR;
        }
        if (iIntValue == 401) {
            C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request. Auth cookie is needed.");
            this.f11956b.m19675D();
            return e.ERROR;
        }
        if (iIntValue == 403) {
            C9721q.m38945e("rbx.purchaseflow", "Forbidden to make request.");
            this.f11956b.m19676E();
            return e.ERROR;
        }
        if (iIntValue != 404) {
            C9721q.m38945e("rbx.purchaseflow", "Validation unknown error");
            this.f11956b.m19681J();
            return e.UNKNOWN_ERROR;
        }
        C9721q.m38945e("rbx.purchaseflow", "The response is not found");
        this.f11956b.m19677F();
        return e.ERROR;
    }
}
