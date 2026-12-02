package p310nj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bi.C1336h;
import com.android.billingclient.api.AbstractC1689a;
import com.android.billingclient.api.C1691c;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1693e;
import com.android.billingclient.api.C1694f;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.purchase.C2998a;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.client.purchase.model.PurchaseVerificationResponse;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.autovalue.OOAPPurchaseFinishedParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import p105ei.InterfaceC4315s0;
import p121f4.ActivityC4929v;
import p294mi.C8073h;
import p294mi.InterfaceC8071f;
import p295mj.AbstractC8101p;
import p295mj.C8103r;
import p295mj.InterfaceC8096k;
import p295mj.InterfaceC8100o;
import p311nk.C8770c;
import p340ok.C9709e0;
import p340ok.C9721q;
import p365pj.C10056a;
import p365pj.ValidatePurchaseResponsePayload;
import p524w7.C12424a;
import p524w7.C12428b;
import p524w7.C12440e;
import p524w7.C12456i;
import p524w7.C12462k;
import p524w7.C12471n;
import p524w7.C12474o;
import p524w7.InterfaceC12432c;
import p524w7.InterfaceC12436d;
import p524w7.InterfaceC12444f;
import p524w7.InterfaceC12459j;
import p524w7.InterfaceC12465l;
import p524w7.InterfaceC12468m;

/* JADX INFO: renamed from: nj.a0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8729a0 implements InterfaceC8096k {

    /* JADX INFO: renamed from: q */
    public static volatile C8729a0 f33263q;

    /* JADX INFO: renamed from: a */
    public InterfaceC8743h0 f33264a;

    /* JADX INFO: renamed from: b */
    public final C8754n f33265b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8071f f33266c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8100o f33267d;

    /* JADX INFO: renamed from: e */
    public final C8731b0 f33268e;

    /* JADX INFO: renamed from: f */
    public e f33269f;

    /* JADX INFO: renamed from: g */
    public e f33270g;

    /* JADX INFO: renamed from: h */
    public e f33271h;

    /* JADX INFO: renamed from: i */
    public final Hashtable<String, C1693e> f33272i;

    /* JADX INFO: renamed from: j */
    public final Hashtable<String, C1693e> f33273j;

    /* JADX INFO: renamed from: k */
    public final Hashtable<String, C12462k> f33274k;

    /* JADX INFO: renamed from: l */
    public final Hashtable<String, String> f33275l;

    /* JADX INFO: renamed from: m */
    public final C8739f0 f33276m;

    /* JADX INFO: renamed from: n */
    public CurrentPurchaseContext f33277n;

    /* JADX INFO: renamed from: o */
    public boolean f33278o;

    /* JADX INFO: renamed from: p */
    public final C2998a.f f33279p;

    /* JADX INFO: renamed from: nj.a0$a */
    public class a implements InterfaceC12436d {
        public a() {
        }

        @Override // p524w7.InterfaceC12436d
        /* JADX INFO: renamed from: a */
        public void mo35829a(C1692d c1692d) {
            int iM9330c = c1692d.m9330c();
            if (iM9330c == 0) {
                C9721q.m38948h("rbx.purchaseflow", "Google Billing Client for payments protocol is setup");
                C8729a0.this.f33269f = e.READY;
                return;
            }
            if (iM9330c == 3) {
                C9721q.m38951k("rbx.purchaseflow", "Google Billing Client unavailable (Play Store blocked). BillingResult: " + c1692d);
                C8729a0.this.f33265b.m36049f("Android-Billing-Unavailable-Store-Blocked");
            } else {
                C9721q.m38945e("rbx.purchaseflow", "Google Billing Client for payments protocol is not setup");
            }
            C8729a0.this.f33269f = e.NONE;
        }

        @Override // p524w7.InterfaceC12436d
        /* JADX INFO: renamed from: b */
        public void mo35830b() {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client for payments protocol disconnected");
            C8729a0.this.f33269f = e.NONE;
        }
    }

    /* JADX INFO: renamed from: nj.a0$b */
    public class b implements InterfaceC12468m {
        public b() {
        }

        @Override // p524w7.InterfaceC12468m
        /* JADX INFO: renamed from: a */
        public void mo35831a(@NonNull C1692d c1692d, List<C12462k> list) {
            if (C8729a0.this.f33264a == null) {
                return;
            }
            int iM9330c = c1692d.m9330c();
            if (iM9330c == 0) {
                C8729a0.this.m35802V(list);
                return;
            }
            if (iM9330c == 1) {
                C8729a0 c8729a0 = C8729a0.this;
                c8729a0.m35784p0(c8729a0.f33277n.getProductId(), C8736e.b.USER_CANCELLED, "User cancelled");
                return;
            }
            if (iM9330c == 3) {
                C8729a0.this.f33265b.m36049f("Android-Billing-Unavailable-Store-Blocked");
                C8729a0 c8729a1 = C8729a0.this;
                c8729a1.m35784p0(c8729a1.f33277n.getProductId(), C8736e.b.FAILED_PURCHASE_RESPONSE, "onPurchasesUpdated: BILLING_UNAVAILABLE (Play Store blocked)");
            } else if (iM9330c != 7) {
                C8729a0 c8729a2 = C8729a0.this;
                c8729a2.m35784p0(c8729a2.f33277n.getProductId(), C8736e.b.FAILED_PURCHASE_RESPONSE, "onPurchasesUpdated failed");
            } else {
                C9721q.m38951k("rbx.purchaseflow", "onPurchasesUpdated: ITEM_ALREADY_OWNED.");
                C8729a0.this.m35779T();
            }
        }
    }

    /* JADX INFO: renamed from: nj.a0$c */
    public class c implements C2998a.f {
        public c() {
        }

        @Override // com.roblox.client.purchase.C2998a.f
        /* JADX INFO: renamed from: a */
        public void mo15764a(C2998a.e eVar, String str, ValidatePurchaseResponsePayload validatePurchaseResponsePayload) {
            C8729a0.this.f33265b.m36044a(C8729a0.this.f33277n.m35765j(), "ValidationCheck: " + eVar + ".");
            switch (d.f33283a[eVar.ordinal()]) {
                case 1:
                    if (validatePurchaseResponsePayload != null) {
                        C8729a0 c8729a0 = C8729a0.this;
                        c8729a0.f33277n = c8729a0.f33277n.m35756a(C8729a0.this.f33277n.getProductId(), C8729a0.this.f33277n.getUserId(), C8729a0.this.f33277n.getIsInAppPurchase(), C8729a0.this.f33277n.getIsSubscriptionPurchase(), validatePurchaseResponsePayload.getCheckoutSessionId());
                        IAPPurchaseManager.nativeInvokeStore(str, validatePurchaseResponsePayload.getUserId().longValue(), validatePurchaseResponsePayload.getCheckoutSessionId());
                    } else {
                        C8729a0.this.f33265b.m36061r(C8729a0.this.f33277n.getIsInAppPurchase());
                        C8729a0.this.m35784p0(str, C8736e.b.VALIDATION_ERROR, "validatePurchaseResponsePayload is null");
                    }
                    break;
                case 2:
                    C8729a0.this.f33265b.m36061r(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.VALIDATION_ERROR, "PrePurchaseValidation error");
                    break;
                case 3:
                    C8729a0.this.f33265b.m36064u(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.VALIDATION_RETRY, "PrePurchaseValidation retry");
                    break;
                case 4:
                    C8729a0.this.f33265b.m36062s(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.VALIDATION_LIMIT, "PrePurchaseValidation limit");
                    break;
                case 5:
                    C8729a0.this.f33265b.m36062s(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.VALIDATION_LIMIT_UNDER_13, "PrePurchaseValidation limit");
                    break;
                case 6:
                    C8729a0.this.f33265b.m36060q(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.REQUEST_BALANCE_ERROR, "PrePurchaseValidation requestBalance failed.");
                    break;
                default:
                    C8729a0.this.f33265b.m36065v(C8729a0.this.f33277n.getIsInAppPurchase());
                    C8729a0.this.m35784p0(str, C8736e.b.UNKNOWN, "PrePurchaseValidation Unknown error.");
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: nj.a0$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33283a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f33284b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f33285c;

        static {
            int[] iArr = new int[C8103r.b.values().length];
            f33285c = iArr;
            try {
                iArr[C8103r.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33285c[C8103r.b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33285c[C8103r.b.EMPTY_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C8736e.b.values().length];
            f33284b = iArr2;
            try {
                iArr2[C8736e.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33284b[C8736e.b.USER_CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33284b[C8736e.b.ALREADY_ACKNOWLEDGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[C2998a.e.values().length];
            f33283a = iArr3;
            try {
                iArr3[C2998a.e.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33283a[C2998a.e.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33283a[C2998a.e.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f33283a[C2998a.e.LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f33283a[C2998a.e.LIMIT_UNDER_13.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f33283a[C2998a.e.ERROR_CHECKING_BALANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: renamed from: nj.a0$e */
    public enum e {
        NONE,
        CONNECTING,
        READY
    }

    public C8729a0(Context context) {
        e eVar = e.NONE;
        this.f33269f = eVar;
        this.f33270g = eVar;
        this.f33271h = eVar;
        this.f33272i = new Hashtable<>();
        this.f33273j = new Hashtable<>();
        this.f33274k = new Hashtable<>();
        this.f33275l = new Hashtable<>();
        this.f33277n = CurrentPurchaseContext.f33257g;
        this.f33278o = false;
        this.f33279p = new c();
        this.f33276m = new C8739f0();
        this.f33264a = new C8730b();
        this.f33265b = new C8754n();
        this.f33266c = new C8073h();
        m35826w0(AbstractC1689a.m9180f(context).m9191c(m35798N()).m9190b(C12456i.m47996c().m48000b().m48001c().m47999a()).m9189a());
        this.f33268e = new C8731b0(context);
    }

    /* JADX INFO: renamed from: H */
    private void m35773H(final C12462k c12462k, final PurchaseVerificationResponse purchaseVerificationResponse) {
        String strM35834k = C8730b.m35834k(c12462k);
        if (strM35834k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Failed to acknowledge purchase. Product ID is null. Purchase: " + c12462k);
            this.f33265b.m36047d(this.f33277n.getIsInAppPurchase());
            return;
        }
        final boolean zM35868m = C8737e0.m35868m(strM35834k);
        if (!c12462k.m48024i() || zM35868m) {
            C9721q.m38948h("rbx.purchaseflow", "Acknowledging Purchase");
            m35774I(c12462k, new InterfaceC12432c() { // from class: nj.t
                @Override // p524w7.InterfaceC12432c
                /* JADX INFO: renamed from: a */
                public final void mo36036a(C1692d c1692d) {
                    this.f33446a.m35808b0(c12462k, zM35868m, purchaseVerificationResponse, c1692d);
                }
            });
        } else {
            C9721q.m38948h("rbx.purchaseflow", "Attempted to acknowledge an acknowledged purchase.");
            m35775J(c12462k, C8736e.b.ALREADY_ACKNOWLEDGED, C8755n0.m36071b(purchaseVerificationResponse));
        }
    }

    /* JADX INFO: renamed from: I */
    private void m35774I(C12462k c12462k, InterfaceC12432c interfaceC12432c) {
        C9721q.m38948h("rbx.purchaseflow", "Start acknowledging Purchase");
        this.f33264a.mo35838d(C12428b.m47978b().m47982b(c12462k.m48022g()).m47981a(), interfaceC12432c);
    }

    /* JADX INFO: renamed from: J */
    private void m35775J(C12462k c12462k, C8736e.b bVar, RobloxPurchaseInfo robloxPurchaseInfo) {
        C9721q.m38948h("rbx.purchaseflow", "Acknowledged Purchase");
        if (C8737e0.m35870o(c12462k)) {
            this.f33274k.remove(C8747j0.m35887e(c12462k));
            m35782o0(C8730b.m35834k(c12462k), bVar);
            return;
        }
        String strM35834k = C8730b.m35834k(c12462k);
        if (strM35834k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Failed to complete acknowledge purchase. Product ID is null. Purchase: " + c12462k);
            this.f33265b.m36046c(this.f33277n.getIsInAppPurchase());
            return;
        }
        String strM35887e = C8747j0.m35887e(c12462k);
        boolean zM35868m = C8737e0.m35868m(strM35834k);
        boolean zM35846c = this.f33268e.m35846c(strM35887e);
        if (zM35868m) {
            if (zM35846c) {
                this.f33265b.m36049f("Play-Points-Not-Show-Confirmation-Screen");
            } else {
                this.f33265b.m36049f("Play-Points-Show-Confirmation-Screen");
                C1693e c1693eM35778S = m35778S(strM35834k, false);
                if (c1693eM35778S == null) {
                    C9721q.m38945e("rbx.purchaseflow", "Failed to complete acknowledge purchase for a play point product. ProductDetails is null. Purchase: " + c12462k);
                    return;
                }
                NativeGLInterface.nativeOOAPPurchaseFinished(OOAPPurchaseFinishedParams.builder().mo16225g(strM35834k).mo16223e(strM35834k).mo16227i(0).mo16221c(c1693eM35778S.m9335a()).mo16222d(C8747j0.m35885c(c1693eM35778S)).mo16224f(C8747j0.m35888f(c1693eM35778S)).mo16220b(C8747j0.m35884b(c1693eM35778S)).mo16226h(C8755n0.m36070a(robloxPurchaseInfo)).mo16219a());
                this.f33268e.m35844a(strM35887e);
            }
        }
        m35776M(c12462k);
    }

    /* JADX INFO: renamed from: M */
    private void m35776M(final C12462k c12462k) {
        final String strM35834k = C8730b.m35834k(c12462k);
        if (strM35834k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Failed to consume purchase. Product ID is null. Purchase: " + c12462k);
            return;
        }
        if (C1336h.m7066a().mo7393u0() || !C8737e0.m35867l(strM35834k)) {
            C9721q.m38948h("rbx.purchaseflow", "Consuming Purchase");
            this.f33264a.mo35841g(C12440e.m47983b().m47987b(c12462k.m48022g()).m47986a(), new InterfaceC12444f() { // from class: nj.w
                @Override // p524w7.InterfaceC12444f
                /* JADX INFO: renamed from: a */
                public final void mo36037a(C1692d c1692d, String str) {
                    this.f33453a.m35809c0(strM35834k, c12462k, c1692d, str);
                }
            });
        } else if (C8737e0.m35868m(strM35834k)) {
            this.f33265b.m36049f("Play-Points-Not-Consume-Purchase");
        }
    }

    /* JADX INFO: renamed from: R */
    public static C8729a0 m35777R(Context context) {
        if (f33263q == null) {
            synchronized (C8729a0.class) {
                try {
                    if (f33263q == null) {
                        f33263q = new C8729a0(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f33263q;
    }

    /* JADX INFO: renamed from: S */
    private C1693e m35778S(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        return z10 ? this.f33273j.get(str) : this.f33272i.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m35779T() {
        C9721q.m38948h("rbx.purchaseflow", "Do Google Purchase GrantPending");
        if (m35807a0()) {
            return;
        }
        C12474o c12474oM48041a = C12474o.m48036b().m48042b("inapp").m48041a();
        C12474o c12474oM48041a2 = C12474o.m48036b().m48042b("subs").m48041a();
        this.f33264a.mo35840f(c12474oM48041a, new InterfaceC12465l() { // from class: nj.o
            @Override // p524w7.InterfaceC12465l
            /* JADX INFO: renamed from: a */
            public final void mo35879a(C1692d c1692d, List list) {
                this.f33438a.m35811e0(c1692d, list);
            }
        });
        this.f33264a.mo35840f(c12474oM48041a2, new InterfaceC12465l() { // from class: nj.r
            @Override // p524w7.InterfaceC12465l
            /* JADX INFO: renamed from: a */
            public final void mo35879a(C1692d c1692d, List list) {
                this.f33443a.m35812f0(c1692d, list);
            }
        });
    }

    /* JADX INFO: renamed from: U */
    private void m35780U(C12462k c12462k, int i10) {
        C9721q.m38948h("rbx.purchaseflow", "Acknowledge error, response code: " + i10 + ", skipping client side acknowledge purchase.");
        this.f33265b.m36049f("Android-Purchase-With-Checkout-Session-Id-Acknowledge-Error-Ignore");
        this.f33274k.remove(C8747j0.m35887e(c12462k));
        String strM35834k = C8730b.m35834k(c12462k);
        if (!C8737e0.m35870o(c12462k)) {
            C1693e c1693eM35778S = m35778S(strM35834k, false);
            if (c1693eM35778S == null || !C8747j0.m35891i(c1693eM35778S, false)) {
                C9721q.m38948h("rbx.purchaseflow", "Invalid product details for productId " + strM35834k + ". ProductDetails: " + C8747j0.m35892j(c1693eM35778S, false));
            } else {
                this.f33265b.m36045b(strM35834k, C8737e0.m35862g(c1693eM35778S, false), C8737e0.m35864i(c1693eM35778S, false), C8737e0.m35863h(c1693eM35778S, false));
            }
        }
        m35782o0(strM35834k, C8736e.b.SUCCESS);
    }

    /* JADX INFO: renamed from: o0 */
    private void m35782o0(String str, C8736e.b bVar) {
        int i10 = d.f33284b[bVar.ordinal()];
        if (i10 == 1) {
            this.f33265b.m36069z(this.f33277n.getIsInAppPurchase());
        } else if (i10 == 2) {
            this.f33265b.m36067x(this.f33277n.getIsInAppPurchase());
        } else if (i10 != 3) {
            this.f33265b.m36068y(this.f33277n.getIsInAppPurchase());
        } else {
            this.f33265b.m36066w(this.f33277n.getIsInAppPurchase());
        }
        if (this.f33267d != null && C8737e0.m35871p(str, this.f33277n.getProductId())) {
            InterfaceC8100o interfaceC8100o = this.f33267d;
            if (interfaceC8100o instanceof InterfaceC4315s0) {
                InterfaceC4315s0 interfaceC4315s0 = (InterfaceC4315s0) interfaceC8100o;
                CurrentPurchaseContext currentPurchaseContext = this.f33277n;
                if (currentPurchaseContext != CurrentPurchaseContext.f33257g) {
                    String checkoutSessionId = currentPurchaseContext.getCheckoutSessionId() != null ? this.f33277n.getCheckoutSessionId() : BuildConfig.FLAVOR;
                    if (this.f33275l.containsKey(str)) {
                        interfaceC4315s0.mo15752a(bVar == C8736e.b.SUCCESS, this.f33277n.getUserId(), this.f33275l.get(str), checkoutSessionId);
                    } else {
                        interfaceC4315s0.mo15752a(bVar == C8736e.b.SUCCESS, this.f33277n.getUserId(), this.f33277n.getProductId(), checkoutSessionId);
                    }
                } else {
                    C9721q.m38951k("rbx.purchaseflow", "CurrentPurchaseContext is empty. Unable to notify purchase finished with userId and productId.");
                    this.f33265b.m36053j(this.f33277n.getIsInAppPurchase());
                }
            } else {
                interfaceC8100o.mo7036e(new C8736e(bVar, this.f33277n.getProductId(), this.f33277n.getCheckoutSessionId()));
            }
        }
        if (C8737e0.m35871p(str, this.f33277n.getProductId())) {
            m35790u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m35784p0(String str, C8736e.b bVar, String str2) {
        if (str2 == null) {
            str2 = BuildConfig.FLAVOR;
        }
        this.f33265b.m36044a(this.f33277n.m35765j(), str2);
        m35782o0(str, bVar);
    }

    /* JADX INFO: renamed from: u0 */
    private void m35790u0() {
        this.f33267d = null;
        this.f33277n = CurrentPurchaseContext.f33257g;
    }

    /* JADX INFO: renamed from: K */
    public void m35796K(long j10, boolean z10) {
        CurrentPurchaseContext currentPurchaseContext = this.f33277n;
        this.f33277n = currentPurchaseContext.m35756a(currentPurchaseContext.getProductId(), j10, this.f33277n.getIsInAppPurchase(), this.f33277n.getIsSubscriptionPurchase(), this.f33277n.getCheckoutSessionId());
        m35797L(z10);
    }

    /* JADX INFO: renamed from: L */
    public void m35797L(boolean z10) {
        CurrentPurchaseContext currentPurchaseContext = this.f33277n;
        this.f33277n = currentPurchaseContext.m35756a(currentPurchaseContext.getProductId(), this.f33277n.getUserId(), this.f33277n.getIsInAppPurchase(), this.f33277n.getIsSubscriptionPurchase(), this.f33277n.getCheckoutSessionId());
        C9721q.m38948h("rbx.purchaseflow", "attemptGrantPendingPurchases userId: " + this.f33277n.getUserId() + ", isAppResume:" + z10);
        if (!m35806Z()) {
            C9721q.m38948h("rbx.purchaseflow", "attemptGrantPendingPurchases failed: purchasing is not setup");
            return;
        }
        if (m35805Y()) {
            C9721q.m38948h("rbx.purchaseflow", "attemptGrantPendingPurchases failed: purchase already pending");
            return;
        }
        if (z10) {
            m35779T();
            return;
        }
        if (!m35804X()) {
            if (this.f33278o) {
                return;
            }
            m35779T();
            this.f33278o = true;
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "Found cached pending purchase. Count = " + this.f33274k.size());
        m35779T();
    }

    /* JADX INFO: renamed from: N */
    public final InterfaceC12468m m35798N() {
        return new b();
    }

    /* JADX INFO: renamed from: O */
    public final C8103r.c m35799O(final C12462k c12462k) {
        return new C8103r.c() { // from class: nj.s
            @Override // p295mj.C8103r.c
            /* JADX INFO: renamed from: a */
            public final void mo32942a(C8103r.b bVar, PurchaseVerificationResponse purchaseVerificationResponse) {
                this.f33444a.m35810d0(c12462k, bVar, purchaseVerificationResponse);
            }
        };
    }

    /* JADX INFO: renamed from: P */
    public final void m35800P(String str, String str2) {
        InterfaceC8100o interfaceC8100o = this.f33267d;
        if (interfaceC8100o != null) {
            interfaceC8100o.mo7034c();
        }
        C2998a c2998a = new C2998a(this.f33266c);
        if (str2 == null || str2.isEmpty()) {
            str2 = null;
        }
        String str3 = str2;
        C9721q.m38948h("rbx.purchaseflow", "doPrePurchaseValidation sending paymentSessionId: " + str3);
        if (this.f33277n.getIsInAppPurchase()) {
            c2998a.m15758d(C1250b1.m6779c1(), this.f33277n.getProductId(), str, str3, this.f33277n.getIsInAppPurchase(), this.f33279p);
        } else {
            c2998a.m15756b(C1250b1.m6779c1(), this.f33277n.getProductId(), str, str3, this.f33277n.getIsInAppPurchase(), this.f33279p);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m35801Q(Activity activity, ValidatePurchaseResponsePayload validatePurchaseResponsePayload, String str, List<String> list) {
        String strM35886d;
        InterfaceC8100o interfaceC8100o = this.f33267d;
        if (interfaceC8100o != null) {
            interfaceC8100o.mo7035d();
        }
        this.f33265b.m36044a(this.f33277n.m35765j(), "PurchaseStarted.");
        String productId = this.f33277n.getProductId();
        boolean isSubscriptionPurchase = this.f33277n.getIsSubscriptionPurchase();
        C1693e c1693eM35778S = m35778S(productId, isSubscriptionPurchase);
        if (c1693eM35778S == null || !C8747j0.m35891i(c1693eM35778S, isSubscriptionPurchase)) {
            m35784p0(productId, C8736e.b.FAILED_PRODUCT_NOT_FOUND, C8747j0.m35892j(c1693eM35778S, isSubscriptionPurchase));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f33277n.getIsSubscriptionPurchase()) {
            if (C1336h.m7066a().mo7260b4()) {
                strM35886d = m35825v0(c1693eM35778S, list);
                if (strM35886d == null) {
                    m35784p0(productId, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "No matching or base plan offer available for subscription product: " + productId);
                    return;
                }
            } else {
                strM35886d = C8747j0.m35886d(c1693eM35778S);
            }
            arrayList.add(C1691c.b.m9305b().m9314c(c1693eM35778S).m9313b(strM35886d).m9312a());
        } else {
            arrayList.add(C1691c.b.m9305b().m9314c(c1693eM35778S).m9312a());
        }
        String strM35760e = this.f33277n.m35761f() ? this.f33277n.m35760e() : BuildConfig.FLAVOR;
        if (validatePurchaseResponsePayload != null && validatePurchaseResponsePayload.m40148e()) {
            strM35760e = validatePurchaseResponsePayload.m40147d();
        }
        C1691c.a aVarM9304d = C1691c.m9278b().m9302b(strM35760e).m9304d(arrayList);
        if (str != null) {
            aVarM9304d.m9303c(str);
            this.f33265b.m36049f("Android-Purchase-Initiated-With-Charge-Request-Id");
        } else if (validatePurchaseResponsePayload == null || validatePurchaseResponsePayload.getCheckoutSessionId() == null) {
            C9721q.m38951k("rbx.purchaseflow", "Both chargeRequestId and checkoutSessionId is null.");
            this.f33265b.m36049f("Android-Purchase-Initiated-Without-Obfuscated-Profile-Id");
        } else {
            aVarM9304d.m9303c(validatePurchaseResponsePayload.getCheckoutSessionId());
            this.f33265b.m36049f("Android-Purchase-Initiated-With-Checkout-Session-Id");
        }
        C1691c c1691cM9301a = aVarM9304d.m9301a();
        if (activity.getIntent() == null) {
            activity.setIntent(new Intent());
        }
        if (this.f33264a.mo35842h(activity, c1691cM9301a).m9330c() != 0) {
            m35784p0(this.f33277n.getProductId(), C8736e.b.FAILED_PURCHASE_RESPONSE, "BillingClient.launchBillingFlow failed");
        }
    }

    /* JADX INFO: renamed from: V */
    public void m35802V(List<C12462k> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final Hashtable hashtable = new Hashtable();
        for (C12462k c12462k : list) {
            String strM35834k = C8730b.m35834k(c12462k);
            if (strM35834k == null) {
                C9721q.m38945e("rbx.purchaseflow", "Failed in handling purchases. Product ID is null. Purchase: " + c12462k);
            } else {
                boolean zM35870o = C8737e0.m35870o(c12462k);
                if (m35778S(strM35834k, zM35870o) != null) {
                    m35803W(c12462k);
                } else {
                    if (zM35870o) {
                        arrayList2.add(new C8745i0(strM35834k, "subs"));
                    } else {
                        arrayList.add(new C8745i0(strM35834k, "inapp"));
                    }
                    hashtable.put(strM35834k, c12462k);
                }
            }
        }
        Consumer<List<C1693e>> consumer = new Consumer() { // from class: nj.u
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f33450a.m35813g0(hashtable, (List) obj);
            }
        };
        if (!arrayList.isEmpty()) {
            m35822r0(arrayList, consumer);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        m35822r0(arrayList2, consumer);
    }

    /* JADX INFO: renamed from: W */
    public final void m35803W(C12462k c12462k) {
        C9721q.m38948h("rbx.purchaseflow", "Handle single purchase. Product id: " + C8730b.m35834k(c12462k) + ". Order id: " + c12462k.m48017b() + ". isAcknowledged: " + c12462k.m48024i());
        int iM48021f = c12462k.m48021f();
        if (iM48021f == 0) {
            this.f33265b.m36040B();
        } else if (iM48021f == 2) {
            this.f33265b.m36059p();
        }
        if (c12462k.m48021f() != 1) {
            return;
        }
        this.f33274k.put(C8747j0.m35887e(c12462k), c12462k);
        String strM35834k = C8730b.m35834k(c12462k);
        if (strM35834k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Failed in handling single purchase. Product ID is null. Purchase: " + c12462k);
            return;
        }
        if (!C8737e0.m35868m(strM35834k)) {
            C12424a c12424aM48016a = c12462k.m48016a();
            if (c12424aM48016a == null) {
                C9721q.m38945e("rbx.purchaseflow", "Failed in handling single purchase. accountIdentifiers is null. Purchase: " + c12462k);
                return;
            }
            String strM47976a = c12424aM48016a.m47976a();
            String strM47977b = c12424aM48016a.m47977b();
            if ((!this.f33277n.m35761f() || !Objects.equals(this.f33277n.m35760e(), strM47976a)) && (strM47977b == null || strM47977b.isEmpty())) {
                this.f33265b.m36050g();
                if (!this.f33277n.m35761f()) {
                    this.f33265b.m36051h();
                    return;
                } else {
                    if (Objects.equals(this.f33277n.m35760e(), strM47976a)) {
                        return;
                    }
                    this.f33265b.m36052i();
                    return;
                }
            }
        }
        m35828y0(c12462k, C8747j0.m35887e(c12462k));
    }

    /* JADX INFO: renamed from: X */
    public boolean m35804X() {
        return !this.f33274k.isEmpty();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m35805Y() {
        return this.f33277n.getProductId() != null;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m35806Z() {
        InterfaceC8743h0 interfaceC8743h0 = this.f33264a;
        return interfaceC8743h0 != null && this.f33269f == e.READY && interfaceC8743h0.mo35835a();
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: a */
    public boolean mo32914a(String str, long j10, String str2, String str3, Activity activity) {
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m35807a0() {
        return (this.f33277n.m35764i() && m35806Z()) ? false : true;
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: b */
    public boolean mo32915b(String str, String str2, Activity activity, long j10, InterfaceC8100o interfaceC8100o) {
        return m35827x0(str2, activity, j10, interfaceC8100o, false, null, false);
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m35808b0(C12462k c12462k, boolean z10, PurchaseVerificationResponse purchaseVerificationResponse, C1692d c1692d) {
        int iM9330c = c1692d.m9330c();
        boolean z11 = iM9330c == 0;
        this.f33265b.m36044a(this.f33277n.m35765j(), "OnAcknowledgePurchaseResponse. Success: " + z11 + ". Message: " + c1692d + ".");
        boolean z12 = C8730b.m35833j(c12462k) != null;
        if (z12) {
            this.f33265b.m36049f("Android-Purchase-Completed-With-Checkout-Session-Id");
        }
        if (z11) {
            if (z10) {
                this.f33265b.m36049f("Play-Points-Ack-Purchase-Succeed");
            }
            m35775J(c12462k, C8736e.b.SUCCESS, C8755n0.m36071b(purchaseVerificationResponse));
            return;
        }
        if (z10) {
            this.f33265b.m36049f("Play-Points-Ack-Purchase-Fail");
        }
        C9721q.m38951k("rbx.purchaseflow", "Failed to acknowledge Purchase");
        this.f33265b.m36047d(this.f33277n.getIsInAppPurchase());
        if (z12) {
            m35780U(c12462k, iM9330c);
        }
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: c */
    public void mo32916c(String str, Uri uri, String str2, @NonNull ActivityC4929v activityC4929v, InterfaceC8100o interfaceC8100o, Runnable runnable) {
        if (uri == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "UriObject: " + uri);
        if (mo32925l(str2, str, activityC4929v, interfaceC8100o, Boolean.TRUE.equals(C9709e0.m38916a(uri, "recurring")), C9709e0.m38918c(uri, "paymentSessionId")) || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m35809c0(String str, C12462k c12462k, C1692d c1692d, String str2) {
        boolean z10 = c1692d.m9330c() == 0;
        this.f33265b.m36044a(this.f33277n.m35765j(), "OnConsumeResponse. Success: " + z10 + ". Message: " + c1692d + ".");
        if (z10) {
            if (C8737e0.m35868m(str)) {
                this.f33265b.m36049f("Play-Points-Consume-Purchase-Succeed");
            }
            m35782o0(str, C8736e.b.SUCCESS);
            C1693e c1693eM35778S = m35778S(str, false);
            if (c1693eM35778S == null || !C8747j0.m35891i(c1693eM35778S, false)) {
                C9721q.m38948h("rbx.purchaseflow", "Invalid product details for productId " + str + ". ProductDetails: " + C8747j0.m35892j(c1693eM35778S, false));
            } else {
                this.f33265b.m36045b(str, C8737e0.m35862g(c1693eM35778S, false), C8737e0.m35864i(c1693eM35778S, false), C8737e0.m35863h(c1693eM35778S, false));
            }
            this.f33274k.remove(C8747j0.m35887e(c12462k));
        } else {
            if (C8737e0.m35868m(str)) {
                this.f33265b.m36049f("Play-Points-Consume-Purchase-Fail");
            }
            this.f33265b.m36048e(this.f33277n.getIsInAppPurchase());
            m35784p0(C8730b.m35834k(c12462k), C8736e.b.CONSUME_ERROR, "OnAcknowledgePurchaseResponse failure");
        }
        C9721q.m38948h("rbx.purchaseflow", "End consume flow.");
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: d */
    public boolean mo32917d(long j10, String str, String str2, final Activity activity, boolean z10, InterfaceC8100o interfaceC8100o) {
        final C8732c c8732c = new C8732c(str2);
        if (!c8732c.m35848b()) {
            C9721q.m38945e("rbx.purchaseflow", "Purchase request is invalid. Raw payload: " + str2);
            return false;
        }
        if (c8732c.m35849c() && this.f33264a.mo35836b("subscriptions").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "Google Billing Client does not support subscription purchases.");
            return false;
        }
        if (c8732c.m35852f() == null) {
            C9721q.m38945e("rbx.purchaseflow", "The provider product id is null.");
            return false;
        }
        this.f33277n = new CurrentPurchaseContext(c8732c.m35852f(), j10, !z10, c8732c.m35849c(), null);
        this.f33267d = interfaceC8100o;
        C9721q.m38948h("rbx.purchaseflow", "Initiated purchase. Params: " + c8732c);
        if (m35807a0()) {
            C9721q.m38945e("rbx.purchaseflow", "Purchasing is not enabled. Params: " + c8732c);
            return false;
        }
        if (c8732c.m35849c()) {
            this.f33275l.put(c8732c.m35852f(), str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8745i0(c8732c.m35852f(), c8732c.m35853g()));
        m35822r0(arrayList, new Consumer() { // from class: nj.z
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f33463a.m35819m0(c8732c, activity, (List) obj);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ void m35810d0(C12462k c12462k, C8103r.b bVar, PurchaseVerificationResponse purchaseVerificationResponse) {
        this.f33265b.m36044a(this.f33277n.m35765j(), "VerifyPurchase. Response=" + bVar + ". ReceiptId=" + c12462k.m48017b());
        InterfaceC8100o interfaceC8100o = this.f33267d;
        if (interfaceC8100o != null) {
            interfaceC8100o.mo7035d();
        }
        if (bVar != C8103r.b.OK && !c12462k.m48024i()) {
            this.f33265b.m36039A();
        }
        int i10 = d.f33285c[bVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                this.f33265b.m36042D(this.f33277n.getIsInAppPurchase());
                m35784p0(C8730b.m35834k(c12462k), C8736e.b.RECEIPT_VERIFICATION_ERROR, "launchVerifyPurchaseReceipt error");
                return;
            } else if (i10 != 3) {
                this.f33265b.m36043E(this.f33277n.getIsInAppPurchase());
                m35784p0(C8730b.m35834k(c12462k), C8736e.b.UNKNOWN, "launchVerifyPurchaseReceipt unknown error");
                return;
            } else {
                this.f33265b.m36041C(this.f33277n.getIsInAppPurchase());
                m35784p0(C8730b.m35834k(c12462k), C8736e.b.RECEIPT_EMPTY, "launchVerifyPurchaseReceipt empty response");
                return;
            }
        }
        String strM35834k = C8730b.m35834k(c12462k);
        if (C8737e0.m35870o(c12462k)) {
            C9721q.m38948h("rbx.purchaseflow", "Receipt Verification Successful for Subscription");
            if (strM35834k != null && C8737e0.m35869n(strM35834k)) {
                C8770c.m36077c().m36096t(C8770c.m36077c().m36082f() + AbstractC8101p.m32934e(strM35834k));
            }
            boolean zM35870o = C8737e0.m35870o(c12462k);
            C1693e c1693eM35778S = m35778S(strM35834k, zM35870o);
            if (c1693eM35778S == null || !C8747j0.m35891i(c1693eM35778S, zM35870o)) {
                C9721q.m38948h("rbx.purchaseflow", "Invalid product details for productId " + strM35834k + ". ProductDetails: " + C8747j0.m35892j(c1693eM35778S, zM35870o));
            } else {
                this.f33265b.m36045b(strM35834k, C8737e0.m35862g(c1693eM35778S, zM35870o), C8737e0.m35864i(c1693eM35778S, zM35870o), C8737e0.m35863h(c1693eM35778S, zM35870o));
            }
        }
        m35773H(c12462k, purchaseVerificationResponse);
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: e */
    public String mo32918e(String str) {
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ void m35811e0(C1692d c1692d, List list) {
        if (c1692d.m9330c() != 0) {
            C9721q.m38944d("Failed QueryPurchases. BillingResult: " + c1692d);
            return;
        }
        this.f33265b.m36044a(this.f33277n.m35765j(), "QueryInAppPurchases. ItemsCount: " + list.size() + ". Items: " + C8751l0.m35894b(list));
        m35802V(list);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: f */
    public boolean mo32919f(String str, String str2, Activity activity, InterfaceC8100o interfaceC8100o, boolean z10) {
        return m35827x0(str2, activity, C8770c.m36077c().m36086j(), interfaceC8100o, z10, null, true);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m35812f0(C1692d c1692d, List list) {
        if (c1692d.m9330c() != 0) {
            C9721q.m38944d("Failed QueryPurchases. BillingResult: " + c1692d);
            return;
        }
        this.f33265b.m36044a(this.f33277n.m35765j(), "QuerySubsPurchases. ItemsCount: " + list.size() + ". Items: " + C8751l0.m35894b(list));
        m35802V(list);
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: g */
    public boolean mo32920g(String str, long j10, String str2, Activity activity, String str3) {
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m35813g0(Map map, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1693e c1693e = (C1693e) it.next();
            if (c1693e == null) {
                C9721q.m38945e("rbx.purchaseflow", "Null product details in list");
            } else {
                String strM9338d = c1693e.m9338d();
                if (map.containsKey(strM9338d)) {
                    m35803W((C12462k) map.get(strM9338d));
                } else {
                    C9721q.m38945e("rbx.purchaseflow", "Cannot find purchase associated with product details. ProductId: " + strM9338d);
                }
            }
        }
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: h */
    public boolean mo32921h(String str, long j10, long j11) {
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m35814h0(String str, String str2) {
        m35821q0(new long[0], 500, str, str2);
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: i */
    public boolean mo32922i(String str) {
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m35815i0(List list, Consumer consumer, C1692d c1692d, C12471n c12471n) {
        List<C1693e> listM48035a = c12471n.m48035a();
        if (c1692d.m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "Failed queryProductDetails. Products: " + list + ", BillingResult: " + c1692d);
        } else {
            if (listM48035a.isEmpty()) {
                C9721q.m38948h("rbx.purchaseflow", "Returned no ProductDetails for Products: " + list);
                return;
            }
            for (C1693e c1693e : listM48035a) {
                if (c1693e.m9339e().equals("subs")) {
                    this.f33273j.put(c1693e.m9338d(), c1693e);
                } else {
                    this.f33272i.put(c1693e.m9338d(), c1693e);
                }
            }
            C9721q.m38948h("rbx.purchaseflow", "queryProductDetails Success. Products: " + list);
        }
        consumer.accept(listM48035a);
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m35816j0(Runnable runnable, C1692d c1692d, C12471n c12471n) {
        List<C1693e> listM48035a = c12471n.m48035a();
        if (c1692d.m9330c() == 0) {
            C9721q.m38948h("rbx.purchaseflow", "Returned INAPP ProductDetails. Count = " + listM48035a.size());
            for (C1693e c1693e : listM48035a) {
                this.f33272i.put(c1693e.m9338d(), c1693e);
            }
            C9721q.m38948h("rbx.purchaseflow", "queryInAppProduct Success. Count = " + this.f33272i.size());
            this.f33270g = e.READY;
        } else {
            C9721q.m38948h("rbx.purchaseflow", "Failed queryInAppProduct. BillingResult: " + c1692d);
            this.f33270g = e.NONE;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: k */
    public void mo32924k(boolean z10) {
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m35817k0(Runnable runnable, C1692d c1692d, C12471n c12471n) {
        List<C1693e> listM48035a = c12471n.m48035a();
        if (c1692d.m9330c() == 0) {
            C9721q.m38948h("rbx.purchaseflow", "Returned SUBS ProductDetails. Count = " + listM48035a.size());
            for (C1693e c1693e : listM48035a) {
                this.f33273j.put(c1693e.m9338d(), c1693e);
            }
            C9721q.m38948h("rbx.purchaseflow", "querySubsProduct Success. Count = " + this.f33273j.size());
            this.f33271h = e.READY;
        } else {
            C9721q.m38945e("rbx.purchaseflow", "Failed querySubsProduct. BillingResult: " + c1692d);
            this.f33271h = e.NONE;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: l */
    public boolean mo32925l(String str, String str2, Activity activity, InterfaceC8100o interfaceC8100o, boolean z10, String str3) {
        C9721q.m38948h("rbx.purchaseflow", "startInAppPurchase productId: " + str2 + ", isSubscriptionPurchase: " + z10 + ", paymentSessionId: " + str3);
        return m35827x0(str2, activity, C8770c.m36077c().m36086j(), interfaceC8100o, z10, str3, true);
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m35818l0(String str, boolean z10, String str2) {
        C1693e c1693eM35778S = m35778S(str, z10);
        if (c1693eM35778S == null || !C8747j0.m35891i(c1693eM35778S, z10)) {
            m35784p0(str, C8736e.b.FAILED_PRODUCT_NOT_FOUND, C8747j0.m35892j(c1693eM35778S, z10));
        } else {
            m35800P(C8737e0.m35864i(c1693eM35778S, this.f33277n.getIsSubscriptionPurchase()), str2);
        }
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: m */
    public boolean mo32926m(String str) {
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m35819m0(C8732c c8732c, Activity activity, List list) {
        if (list == null || list.isEmpty()) {
            m35784p0(c8732c.m35852f(), C8736e.b.FAILED_PRODUCT_NOT_FOUND, "Product details not found");
            return;
        }
        C1693e c1693e = (C1693e) list.get(0);
        String strM35852f = c8732c.m35852f();
        boolean zM35849c = c8732c.m35849c();
        if (c1693e == null || !C8747j0.m35891i(c1693e, zM35849c)) {
            m35784p0(strM35852f, C8736e.b.FAILED_PRODUCT_NOT_FOUND, C8747j0.m35892j(c1693e, zM35849c));
        } else {
            m35801Q(activity, null, c8732c.m35847a(), c8732c.m35850d());
        }
    }

    @Override // p295mj.InterfaceC8096k
    @Deprecated
    /* JADX INFO: renamed from: n */
    public void mo32927n(int i10) {
    }

    /* JADX INFO: renamed from: n0 */
    public final void m35820n0(C12462k c12462k) {
        String strM35834k = C8730b.m35834k(c12462k);
        String strM48017b = c12462k.m48017b();
        if (this.f33267d != null && C8737e0.m35871p(strM35834k, this.f33277n.getProductId())) {
            C9721q.m38948h("rbx.purchaseflow", "launchVerifyPurchaseReceipt onPurchaseVerificationStart");
            this.f33267d.mo7033b();
        }
        if (strM35834k == null || strM48017b == null) {
            C9721q.m38945e("rbx.purchaseflow", "launchVerifyPurchaseReceipt failed. Invalid parameters: " + strM48017b + ", " + strM35834k);
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "Start launchVerifyPurchaseReceipt: " + strM48017b + ", " + strM35834k);
        this.f33276m.m35875a(c12462k, strM48017b, strM35834k, this.f33277n.getIsInAppPurchase(), new C8739f0.b() { // from class: nj.v
            @Override // p310nj.C8739f0.b
            /* JADX INFO: renamed from: a */
            public final void mo35876a(String str, String str2) {
                this.f33452a.m35814h0(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: q0 */
    public void m35821q0(long[] jArr, int i10, String str, String str2) {
        C8103r.b bVar;
        C9721q.m38948h("rbx.purchaseflow", "Verify Purchase callback. response code " + i10 + " grantedAssetIds = " + Arrays.toString(jArr) + ".");
        if (i10 == 200) {
            C9721q.m38948h("rbx.purchaseflow", "Verification success");
            bVar = C8103r.b.OK;
            this.f33265b.m36054k();
        } else if (i10 == 500) {
            C9721q.m38945e("rbx.purchaseflow", "Server error");
            bVar = C8103r.b.ERROR;
            this.f33265b.m36057n();
        } else if (i10 == 400) {
            C9721q.m38945e("rbx.purchaseflow", "Service was unable to validate receiptId.");
            bVar = C8103r.b.ERROR;
            this.f33265b.m36055l();
        } else if (i10 != 401) {
            C9721q.m38945e("rbx.purchaseflow", "Unknown");
            bVar = C8103r.b.UNKNOWN;
            this.f33265b.m36058o();
        } else {
            C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request.");
            bVar = C8103r.b.BOGUS;
            this.f33265b.m36056m();
        }
        PurchaseVerificationResponse purchaseVerificationResponse = new PurchaseVerificationResponse(C10056a.m40143b(jArr));
        if (str == null) {
            str = str2;
        }
        C12462k c12462k = this.f33274k.get(str);
        if (c12462k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Verify Purchase callback. purchaseKey: " + str + "not found.");
            this.f33265b.m36039A();
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "Verify Purchase callback. purchaseKey: " + str + ", purchase: " + c12462k.m48017b());
        m35799O(c12462k).mo32942a(bVar, purchaseVerificationResponse);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m35822r0(final List<C8745i0> list, final Consumer<List<C1693e>> consumer) {
        if (this.f33264a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            this.f33265b.m36063t(this.f33277n.getIsInAppPurchase());
            consumer.accept(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C8745i0 c8745i0 : list) {
            arrayList.add(C1694f.b.m9363b().m9371b(c8745i0.getProviderProductId()).m9372c(c8745i0.getProductType()).m9370a());
        }
        this.f33264a.mo35837c(C1694f.m9357a().m9362b(arrayList).m9361a(), new InterfaceC12459j() { // from class: nj.x
            @Override // p524w7.InterfaceC12459j
            /* JADX INFO: renamed from: a */
            public final void mo35874a(C1692d c1692d, C12471n c12471n) {
                this.f33456a.m35815i0(list, consumer, c1692d, c12471n);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m35823s0(final Runnable runnable) {
        C9721q.m38948h("rbx.purchaseflow", "Attempt queryInAppProduct");
        if (this.f33264a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            this.f33265b.m36063t(this.f33277n.getIsInAppPurchase());
            return;
        }
        e eVar = this.f33270g;
        if (eVar == e.READY) {
            C9721q.m38948h("rbx.purchaseflow", "queryInAppProduct is setup already");
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (eVar != e.NONE) {
            C9721q.m38948h("rbx.purchaseflow", "queryInAppProduct is pending");
            return;
        }
        List<String> listM35860e = C8737e0.m35860e();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM35860e.iterator();
        while (it.hasNext()) {
            arrayList.add(C1694f.b.m9363b().m9371b(it.next()).m9372c("inapp").m9370a());
        }
        C1694f c1694fM9361a = C1694f.m9357a().m9362b(arrayList).m9361a();
        this.f33270g = e.CONNECTING;
        C9721q.m38948h("rbx.purchaseflow", "Querying INAPP ProductDetails. Count = " + arrayList.size());
        this.f33264a.mo35837c(c1694fM9361a, new InterfaceC12459j() { // from class: nj.q
            @Override // p524w7.InterfaceC12459j
            /* JADX INFO: renamed from: a */
            public final void mo35874a(C1692d c1692d, C12471n c12471n) {
                this.f33441a.m35816j0(runnable, c1692d, c12471n);
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    public final void m35824t0(final Runnable runnable) {
        C9721q.m38948h("rbx.purchaseflow", "Attempt querySubsProduct");
        if (this.f33264a.mo35836b("subscriptions").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "Google Billing Client does not support subscription purchases.");
            return;
        }
        if (this.f33264a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            this.f33265b.m36063t(this.f33277n.getIsInAppPurchase());
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        e eVar = this.f33271h;
        if (eVar == e.READY) {
            C9721q.m38948h("rbx.purchaseflow", "querySubsProduct is setup already");
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (eVar != e.NONE) {
            C9721q.m38948h("rbx.purchaseflow", "querySubsProduct is pending");
            return;
        }
        List<String> listM35861f = C8737e0.m35861f();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM35861f.iterator();
        while (it.hasNext()) {
            arrayList.add(C1694f.b.m9363b().m9371b(it.next()).m9372c("subs").m9370a());
        }
        C1694f c1694fM9361a = C1694f.m9357a().m9362b(arrayList).m9361a();
        this.f33271h = e.CONNECTING;
        C9721q.m38948h("rbx.purchaseflow", "Querying SUBS ProductDetails. Count = " + arrayList.size());
        this.f33264a.mo35837c(c1694fM9361a, new InterfaceC12459j() { // from class: nj.p
            @Override // p524w7.InterfaceC12459j
            /* JADX INFO: renamed from: a */
            public final void mo35874a(C1692d c1692d, C12471n c12471n) {
                this.f33439a.m35817k0(runnable, c1692d, c12471n);
            }
        });
    }

    /* JADX INFO: renamed from: v0 */
    public final String m35825v0(C1693e c1693e, List<String> list) {
        if (list != null && !list.isEmpty()) {
            String strM35890h = C8747j0.m35890h(c1693e, list);
            if (strM35890h != null) {
                return strM35890h;
            }
            this.f33265b.m36049f("Android-Subscription-Offer-Id-Not-Found");
            if (C1336h.m7066a().mo7089D0()) {
                return null;
            }
        }
        String strM35883a = C8747j0.m35883a(c1693e);
        if (strM35883a != null) {
            return strM35883a;
        }
        this.f33265b.m36049f("Android-Subscription-Offer-No-Base-Plan-Available");
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public void m35826w0(AbstractC1689a abstractC1689a) {
        e eVar = this.f33269f;
        if (eVar == e.READY) {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client for payments protocol is already setup");
            return;
        }
        e eVar2 = e.CONNECTING;
        if (eVar == eVar2) {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client for payments protocol is already connecting");
            return;
        }
        this.f33264a.mo35839e(abstractC1689a);
        this.f33269f = eVar2;
        C9721q.m38948h("rbx.purchaseflow", "Connecting Google Billing's Client for payments protocol");
        this.f33264a.mo35843i(new a());
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m35827x0(final String str, Activity activity, long j10, InterfaceC8100o interfaceC8100o, final boolean z10, final String str2, boolean z11) {
        C9721q.m38948h("rbx.purchaseflow", "startPurchase productId: " + str + ", isSubscriptionPurchase: " + z10 + ", isInApp: " + z11 + ", userId: " + j10);
        if (str == null) {
            C9721q.m38945e("rbx.purchaseflow", "Purchase product id is null.");
            return false;
        }
        this.f33277n = new CurrentPurchaseContext(str, j10, z11, C8737e0.m35869n(str), null);
        this.f33267d = interfaceC8100o;
        if (m35807a0()) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: nj.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f33459a.m35818l0(str, z10, str2);
            }
        };
        if (this.f33277n.getIsSubscriptionPurchase()) {
            m35824t0(runnable);
            return true;
        }
        m35823s0(runnable);
        return true;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m35828y0(C12462k c12462k, String str) {
        String strM35834k = C8730b.m35834k(c12462k);
        if (strM35834k == null) {
            C9721q.m38945e("rbx.purchaseflow", "Failed to verify purchase. Product ID is null. Purchase: " + c12462k);
            return;
        }
        boolean zM35868m = C8737e0.m35868m(strM35834k);
        C8731b0 c8731b0 = this.f33268e;
        boolean z10 = c8731b0 != null && c8731b0.m35846c(str);
        if (!c12462k.m48024i() || (zM35868m && !z10)) {
            m35820n0(c12462k);
        } else {
            m35775J(c12462k, C8736e.b.ALREADY_ACKNOWLEDGED, new RobloxPurchaseInfo());
        }
    }
}
