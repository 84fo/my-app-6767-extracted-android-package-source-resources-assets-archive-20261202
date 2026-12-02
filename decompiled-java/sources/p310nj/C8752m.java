package p310nj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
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
import dj.C3861g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p105ei.InterfaceC4315s0;
import p294mi.C8073h;
import p294mi.InterfaceC8071f;
import p295mj.AbstractC8101p;
import p295mj.C8098m;
import p295mj.C8103r;
import p295mj.InterfaceC8096k;
import p295mj.InterfaceC8100o;
import p311nk.C8770c;
import p340ok.C9721q;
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
import p532wh.C12588b;

/* JADX INFO: renamed from: nj.m */
/* JADX INFO: loaded from: classes2.dex */
public class C8752m implements InterfaceC8096k {

    /* JADX INFO: renamed from: E */
    public static C8752m f33368E;

    /* JADX INFO: renamed from: G */
    public static List<String> f33370G;

    /* JADX INFO: renamed from: I */
    public static List<String> f33372I;

    /* JADX INFO: renamed from: A */
    public String f33373A;

    /* JADX INFO: renamed from: B */
    public List<String> f33374B;

    /* JADX INFO: renamed from: C */
    public C2998a.f f33375C;

    /* JADX INFO: renamed from: D */
    public InterfaceC12468m f33376D;

    /* JADX INFO: renamed from: a */
    public InterfaceC8743h0 f33377a;

    /* JADX INFO: renamed from: b */
    public o f33378b;

    /* JADX INFO: renamed from: c */
    public o f33379c;

    /* JADX INFO: renamed from: d */
    public o f33380d;

    /* JADX INFO: renamed from: e */
    public Hashtable<String, C1693e> f33381e;

    /* JADX INFO: renamed from: f */
    public Hashtable<String, C1693e> f33382f;

    /* JADX INFO: renamed from: g */
    public Hashtable<String, C12462k> f33383g;

    /* JADX INFO: renamed from: h */
    public boolean f33384h;

    /* JADX INFO: renamed from: i */
    public C8731b0 f33385i;

    /* JADX INFO: renamed from: j */
    public Activity f33386j;

    /* JADX INFO: renamed from: k */
    public String f33387k;

    /* JADX INFO: renamed from: l */
    public String f33388l;

    /* JADX INFO: renamed from: m */
    public String f33389m;

    /* JADX INFO: renamed from: n */
    public String f33390n;

    /* JADX INFO: renamed from: o */
    public boolean f33391o;

    /* JADX INFO: renamed from: p */
    public long f33392p;

    /* JADX INFO: renamed from: q */
    public boolean f33393q;

    /* JADX INFO: renamed from: r */
    public String f33394r;

    /* JADX INFO: renamed from: s */
    public C3861g f33395s;

    /* JADX INFO: renamed from: t */
    public InterfaceC8071f f33396t;

    /* JADX INFO: renamed from: u */
    public InterfaceC8100o f33397u;

    /* JADX INFO: renamed from: v */
    public final Hashtable<String, String> f33398v;

    /* JADX INFO: renamed from: w */
    public String f33399w;

    /* JADX INFO: renamed from: x */
    public String f33400x;

    /* JADX INFO: renamed from: y */
    public String f33401y;

    /* JADX INFO: renamed from: z */
    public String f33402z;

    /* JADX INFO: renamed from: F */
    public static List<String> f33369F = new ArrayList(Arrays.asList("com.roblox.client.robux40", "com.roblox.robloxmobile.premium80robux", "com.roblox.robloxmobile.premium160robux", "com.roblox.robloxmobile.premium240robux", "com.roblox.robloxmobile.premium320robux", "com.roblox.robloxmobile.premium400robux", "com.roblox.robloxmobile.premium800robux", "com.roblox.robloxmobile.premium1700robux", "com.roblox.robloxmobile.premium4500robux", "com.roblox.robloxmobile.premium10000robux", "com.roblox.robloxmobile.premium88subscribed", "com.roblox.robloxmobile.premium175subscribed", "com.roblox.robloxmobile.premium265subscribed", "com.roblox.robloxmobile.premium350subscribed", "com.roblox.robloxmobile.premium440subscribed2", "com.roblox.robloxmobile.premium880subscribed", "com.roblox.robloxmobile.premium1870subscribed", "com.roblox.robloxmobile.premium4950subscribed", "com.roblox.robloxmobile.premium11000subscribed"));

    /* JADX INFO: renamed from: H */
    public static List<String> f33371H = new ArrayList(Arrays.asList("com.roblox.robloxmobile.robloxpremium450", "com.roblox.robloxmobile.robloxpremium1000", "com.roblox.robloxmobile.robloxpremium2200"));

    /* JADX INFO: renamed from: nj.m$a */
    public class a implements InterfaceC12465l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f33403a;

        public a(String str) {
            this.f33403a = str;
        }

        @Override // p524w7.InterfaceC12465l
        /* JADX INFO: renamed from: a */
        public void mo35879a(@NonNull C1692d c1692d, @NonNull List<C12462k> list) {
            if (c1692d.m9330c() != 0) {
                C9721q.m38944d("Failed QueryPurchases. BillingResult: " + c1692d);
                return;
            }
            C8752m.this.f33395s.m19712l("QueryPurchases. ProductType: " + this.f33403a + ". ItemsCount: " + list.size() + ". Items: " + C8752m.this.m35973H0(list));
            C8752m.this.m35990R0(list, true);
        }
    }

    /* JADX INFO: renamed from: nj.m$b */
    public class b implements InterfaceC12465l {
        public b() {
        }

        @Override // p524w7.InterfaceC12465l
        /* JADX INFO: renamed from: a */
        public void mo35879a(@NonNull C1692d c1692d, @NonNull List<C12462k> list) {
            C8752m.this.m35988Q0(c1692d, list);
        }
    }

    /* JADX INFO: renamed from: nj.m$c */
    public class c implements InterfaceC12465l {
        public c() {
        }

        @Override // p524w7.InterfaceC12465l
        /* JADX INFO: renamed from: a */
        public void mo35879a(@NonNull C1692d c1692d, @NonNull List<C12462k> list) {
            if (c1692d.m9330c() != 0) {
                C9721q.m38945e("rbx.purchaseflow", "Failed QueryInAppPurchases in grantPendingPurchases. BillingResult: " + c1692d);
                return;
            }
            C8752m.this.f33395s.m19712l("QueryInAppPurchases in grantPendingPurchases. ItemsCount: " + list.size() + ". Items: " + C8752m.this.m35973H0(list));
            C8752m.this.m35990R0(list, true);
        }
    }

    /* JADX INFO: renamed from: nj.m$d */
    public class d implements InterfaceC12465l {
        public d() {
        }

        @Override // p524w7.InterfaceC12465l
        /* JADX INFO: renamed from: a */
        public void mo35879a(@NonNull C1692d c1692d, @NonNull List<C12462k> list) {
            if (c1692d.m9330c() != 0) {
                C9721q.m38945e("rbx.purchaseflow", "Failed QuerySubsPurchases in grantPendingPurchases. BillingResult: " + c1692d);
                return;
            }
            C8752m.this.f33395s.m19712l("QuerySubsPurchases in grantPendingPurchases. ItemsCount: " + list.size() + ". Items: " + C8752m.this.m35973H0(list));
            C8752m.this.m35990R0(list, true);
        }
    }

    /* JADX INFO: renamed from: nj.m$e */
    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33408a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f33409b;

        static {
            int[] iArr = new int[C8103r.b.values().length];
            f33409b = iArr;
            try {
                iArr[C8103r.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33409b[C8103r.b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33409b[C8103r.b.EMPTY_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C2998a.e.values().length];
            f33408a = iArr2;
            try {
                iArr2[C2998a.e.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33408a[C2998a.e.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33408a[C2998a.e.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33408a[C2998a.e.LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33408a[C2998a.e.LIMIT_UNDER_13.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33408a[C2998a.e.ERROR_CHECKING_BALANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$f */
    public class f implements InterfaceC12436d {
        public f() {
        }

        @Override // p524w7.InterfaceC12436d
        /* JADX INFO: renamed from: a */
        public void mo35829a(C1692d c1692d) {
            if (c1692d.m9330c() == 0) {
                C9721q.m38948h("rbx.purchaseflow", "Google Billing Client is setup");
                C8752m.this.f33378b = o.READY;
            } else {
                C9721q.m38945e("rbx.purchaseflow", "Google Billing Client is not setup");
                C8752m.this.f33378b = o.NONE;
            }
            if (C1336h.m7066a().mo7382s3() && C8752m.this.f33377a.mo35836b("fff").m9330c() == 0) {
                if (C8752m.this.f33377a.mo35836b("subscriptions").m9330c() == 0) {
                    C8752m.this.m36022s1(null);
                }
                C8752m.this.m36020q1(null);
            }
        }

        @Override // p524w7.InterfaceC12436d
        /* JADX INFO: renamed from: b */
        public void mo35830b() {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client disconnected");
            C8752m.this.f33378b = o.NONE;
        }
    }

    /* JADX INFO: renamed from: nj.m$g */
    public class g implements InterfaceC12459j {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ r f33411a;

        public g(r rVar) {
            this.f33411a = rVar;
        }

        @Override // p524w7.InterfaceC12459j
        /* JADX INFO: renamed from: a */
        public void mo35874a(@NonNull C1692d c1692d, @NonNull C12471n c12471n) {
            List<C1693e> listM48035a = c12471n.m48035a();
            if (c1692d.m9330c() == 0) {
                C9721q.m38942b("rbx.purchaseflow", "Returned INAPP ProductDetails. Count = " + listM48035a.size());
                for (C1693e c1693e : listM48035a) {
                    if (c1693e != C8752m.this.f33381e.put(c1693e.m9338d(), c1693e)) {
                        C8752m.this.f33381e.remove(c1693e.m9338d());
                        C8752m.this.f33381e.put(c1693e.m9338d(), c1693e);
                    }
                }
                C9721q.m38942b("rbx.purchaseflow", "queryInAppProduct Success. Count = " + C8752m.this.f33381e.size());
                C8752m.this.f33379c = o.READY;
            } else {
                C9721q.m38945e("rbx.purchaseflow", "Failed queryInAppProduct. BillingResult: " + c1692d);
                C8752m.this.f33379c = o.NONE;
            }
            r rVar = this.f33411a;
            if (rVar != null) {
                rVar.mo36035a();
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$h */
    public class h implements InterfaceC12459j {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ r f33413a;

        public h(r rVar) {
            this.f33413a = rVar;
        }

        @Override // p524w7.InterfaceC12459j
        /* JADX INFO: renamed from: a */
        public void mo35874a(@NonNull C1692d c1692d, @NonNull C12471n c12471n) {
            List<C1693e> listM48035a = c12471n.m48035a();
            if (c1692d.m9330c() == 0) {
                C9721q.m38942b("rbx.purchaseflow", "Returned SUBS ProductDetails. Count = " + listM48035a.size());
                for (C1693e c1693e : listM48035a) {
                    if (c1693e != C8752m.this.f33382f.put(c1693e.m9338d(), c1693e)) {
                        C8752m.this.f33382f.remove(c1693e.m9338d());
                        C8752m.this.f33382f.put(c1693e.m9338d(), c1693e);
                    }
                }
                C9721q.m38942b("rbx.purchaseflow", "querySubsProduct Success. Count = " + C8752m.this.f33382f.size());
                C8752m.this.f33380d = o.READY;
            } else {
                C9721q.m38945e("rbx.purchaseflow", "Failed querySubsProduct. BillingResult: " + c1692d);
                C8752m.this.f33380d = o.NONE;
            }
            r rVar = this.f33413a;
            if (rVar != null) {
                rVar.mo36035a();
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$i */
    public class i implements r {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f33415a;

        public i(String str) {
            this.f33415a = str;
        }

        @Override // p310nj.C8752m.r
        /* JADX INFO: renamed from: a */
        public void mo36035a() {
            C8752m c8752m = C8752m.this;
            C1693e c1693eM35977J0 = c8752m.m35977J0(this.f33415a, c8752m.f33391o);
            C8752m c8752m2 = C8752m.this;
            if (c8752m2.m36004a1(this.f33415a, c1693eM35977J0, c8752m2.f33391o)) {
                C8752m c8752m3 = C8752m.this;
                c8752m3.f33389m = c8752m3.m35981M0(c1693eM35977J0, c8752m3.f33391o);
                C8752m.this.f33395s.m19707h0(new C8098m(C8752m.this.f33390n, this.f33415a, false));
                C8752m.this.m35967D0();
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$j */
    public class j implements C2998a.f {
        public j() {
        }

        @Override // com.roblox.client.purchase.C2998a.f
        /* JADX INFO: renamed from: a */
        public void mo15764a(C2998a.e eVar, String str, ValidatePurchaseResponsePayload validatePurchaseResponsePayload) {
            C8752m.this.f33395s.m19712l("ValidationCheck: " + eVar + ".");
            switch (e.f33408a[eVar.ordinal()]) {
                case 1:
                    C8752m.this.m35969E0(validatePurchaseResponsePayload);
                    break;
                case 2:
                    C8752m.this.m35971F1();
                    C8752m.this.m36015l1(str, C8736e.b.VALIDATION_ERROR, "PrePurchaseValidation error");
                    break;
                case 3:
                    C8752m.this.m35976I1();
                    C8752m.this.m36015l1(str, C8736e.b.VALIDATION_RETRY, "PrePurchaseValidation retry");
                    break;
                case 4:
                    C8752m.this.m35972G1();
                    C8752m.this.m36015l1(str, C8736e.b.VALIDATION_LIMIT, "PrePurchaseValidation limit");
                    break;
                case 5:
                    C8752m.this.m35972G1();
                    C8752m.this.m36015l1(str, C8736e.b.VALIDATION_LIMIT_UNDER_13, "PrePurchaseValidation limit");
                    break;
                case 6:
                    C8752m.this.m35970E1();
                    C8752m.this.m36015l1(str, C8736e.b.REQUEST_BALANCE_ERROR, "PrePurchaseValidation requestBalance failed.");
                    break;
                default:
                    C8752m.this.m35978J1();
                    C8752m.this.m36015l1(str, C8736e.b.UNKNOWN, "PrePurchaseValidation Unknown error.");
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$k */
    public class k implements InterfaceC12468m {
        public k() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0116  */
        /* JADX WARN: Code duplicated, block: B:47:0x0118  */
        /* JADX WARN: Code duplicated, block: B:49:0x0122  */
        /* JADX WARN: Code duplicated, block: B:50:0x0134  */
        @Override // p524w7.InterfaceC12468m
        /* JADX INFO: renamed from: a */
        public void mo35831a(C1692d c1692d, List<C12462k> list) {
            boolean z10;
            if (C8752m.this.f33377a == null) {
                return;
            }
            int iM9330c = c1692d.m9330c();
            if (!C1336h.m7066a().mo7382s3()) {
                if (iM9330c == 0) {
                    C8752m.this.m35990R0(list, false);
                    return;
                }
                if (iM9330c == 1) {
                    C8752m c8752m = C8752m.this;
                    c8752m.m36015l1(c8752m.f33387k, C8736e.b.USER_CANCELLED, "User cancelled");
                    return;
                } else if (iM9330c == 7) {
                    C8752m.this.m35984O0();
                    return;
                } else {
                    C8752m c8752m2 = C8752m.this;
                    c8752m2.m36015l1(c8752m2.f33387k, C8736e.b.FAILED_PURCHASE_RESPONSE, "onPurchasesUpdated failed");
                    return;
                }
            }
            String str = null;
            if (iM9330c == 0) {
                if (list != null) {
                    z10 = false;
                    for (C12462k c12462k : list) {
                        int iM48021f = c12462k.m48021f();
                        String strM36025v0 = C8752m.this.m36025v0(c12462k);
                        if (iM48021f == 0) {
                            C8752m.this.m35987P1();
                            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: unspecified state!");
                        } else if (iM48021f != 2) {
                            z10 = true;
                        } else {
                            C8752m.this.m35968D1();
                            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: Pending purchase!");
                        }
                        if (z10) {
                            IAPPurchaseManager.nativeSetPurchaseTokenAndPackageNamePaymentsProtocol(c12462k.m48022g(), c12462k.m48019d());
                            IAPPurchaseManager.nativeFinishPaymentsProtocolPurchase(C8752m.this.m36025v0(c12462k), iM9330c, C1336h.m7066a().mo7297g2() ? C8752m.this.m35975I0(c12462k) : c12462k.m48016a().m47976a());
                        }
                        str = strM36025v0;
                    }
                }
                if (C8752m.this.m36003Z0(str)) {
                    if (!z10) {
                        if (C1336h.m7066a().mo7401v1()) {
                            NativeGLInterface.nativeInGamePurchaseFinishedV2(false, C8752m.this.f33392p, C8752m.this.f33387k, BuildConfig.FLAVOR);
                        } else {
                            NativeGLInterface.nativeInGamePurchaseFinished(false, C8752m.this.f33392p, C8752m.this.f33387k);
                        }
                    }
                    C8752m.this.m36023t1();
                }
                C8752m.this.f33384h = false;
            }
            if (iM9330c == 1) {
                if (C1336h.m7066a().mo7213V()) {
                    C8752m c8752m3 = C8752m.this;
                    c8752m3.m36015l1(c8752m3.f33387k, C8736e.b.USER_CANCELLED, "User cancelled");
                } else {
                    C8752m.this.m35980L1();
                }
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.USER_CANCELLED, C8752m.this.f33387k));
            } else if (iM9330c != 7) {
                if (C1336h.m7066a().mo7213V()) {
                    C8752m c8752m4 = C8752m.this;
                    c8752m4.m36015l1(c8752m4.f33387k, C8736e.b.FAILED_PURCHASE_RESPONSE, "onPurchasesUpdated failed");
                } else {
                    C8752m.this.m35982M1();
                }
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.FAILED_PURCHASE_RESPONSE, C8752m.this.f33387k));
            } else if (C1336h.m7066a().mo7364q()) {
                C8752m c8752m5 = C8752m.this;
                c8752m5.m36016m1(c8752m5.f33392p, C8752m.this.f33390n, false);
            } else {
                C8752m.this.m35984O0();
            }
            z10 = false;
            if (C8752m.this.m36003Z0(str)) {
                if (!z10) {
                    if (C1336h.m7066a().mo7401v1()) {
                        NativeGLInterface.nativeInGamePurchaseFinishedV2(false, C8752m.this.f33392p, C8752m.this.f33387k, BuildConfig.FLAVOR);
                    } else {
                        NativeGLInterface.nativeInGamePurchaseFinished(false, C8752m.this.f33392p, C8752m.this.f33387k);
                    }
                }
                C8752m.this.m36023t1();
            }
            C8752m.this.f33384h = false;
        }
    }

    /* JADX INFO: renamed from: nj.m$l */
    public class l implements C8103r.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12462k f33419a;

        public l(C12462k c12462k) {
            this.f33419a = c12462k;
        }

        @Override // p295mj.C8103r.c
        /* JADX INFO: renamed from: a */
        public void mo32942a(C8103r.b bVar, PurchaseVerificationResponse purchaseVerificationResponse) {
            C8752m.this.f33395s.m19712l("VerifyPurchase. Response=" + bVar + ".ReceiptId=" + this.f33419a.m48017b());
            if (C8752m.this.f33397u != null) {
                C8752m.this.f33397u.mo7035d();
            }
            if (bVar != C8103r.b.OK && !this.f33419a.m48024i()) {
                C8752m.this.m35985O1();
            }
            int i10 = e.f33409b[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    C8752m.this.m35991R1();
                    C8752m c8752m = C8752m.this;
                    c8752m.m36015l1(c8752m.m36025v0(this.f33419a), C8736e.b.RECEIPT_VERIFICATION_ERROR, "launchVerifyPurchaseReceipt error");
                    return;
                } else if (i10 != 3) {
                    C8752m.this.m35993S1();
                    C8752m c8752m2 = C8752m.this;
                    c8752m2.m36015l1(c8752m2.m36025v0(this.f33419a), C8736e.b.UNKNOWN, "launchVerifyPurchaseReceipt unknown error");
                    return;
                } else {
                    C8752m.this.m35989Q1();
                    C8752m c8752m3 = C8752m.this;
                    c8752m3.m36015l1(c8752m3.m36025v0(this.f33419a), C8736e.b.RECEIPT_EMPTY, "launchVerifyPurchaseReceipt empty response");
                    return;
                }
            }
            String strM36025v0 = C8752m.this.m36025v0(this.f33419a);
            if (C8752m.this.m36002Y0(this.f33419a)) {
                C9721q.m38948h("rbx.purchaseflow", "Receipt Verification Successful for Subscription");
                if (C8752m.this.m35997V0(strM36025v0)) {
                    C8770c.m36077c().m36096t(C8770c.m36077c().m36082f() + AbstractC8101p.m32934e(strM36025v0));
                }
                boolean zM36002Y0 = C8752m.this.m36002Y0(this.f33419a);
                C1693e c1693eM35977J0 = C8752m.this.m35977J0(strM36025v0, zM36002Y0);
                if (C8752m.this.m36005b1(strM36025v0, c1693eM35977J0, zM36002Y0, false)) {
                    C8752m.this.f33395s.m19713m(strM36025v0, C8752m.m35909K0(c1693eM35977J0, zM36002Y0), C8752m.this.m35981M0(c1693eM35977J0, zM36002Y0), C8752m.m35911L0(c1693eM35977J0, zM36002Y0));
                } else {
                    C9721q.m38948h("rbx.purchaseflow", "Unable to find skuDetails: " + strM36025v0);
                }
            }
            C8752m.this.m36029x0(this.f33419a, purchaseVerificationResponse);
        }
    }

    /* JADX INFO: renamed from: nj.m$m */
    public class m implements InterfaceC12432c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12462k f33421a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f33422b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PurchaseVerificationResponse f33423c;

        public m(C12462k c12462k, boolean z10, PurchaseVerificationResponse purchaseVerificationResponse) {
            this.f33421a = c12462k;
            this.f33422b = z10;
            this.f33423c = purchaseVerificationResponse;
        }

        @Override // p524w7.InterfaceC12432c
        /* JADX INFO: renamed from: a */
        public void mo36036a(C1692d c1692d) {
            int iM9330c = c1692d.m9330c();
            boolean z10 = iM9330c == 0;
            C8752m.this.f33395s.m19712l("OnAcknowledgePurchaseResponse. Success: " + z10 + ". Message: " + c1692d.toString() + ".");
            boolean z11 = C8730b.m35833j(this.f33421a) != null;
            if (z11) {
                C8752m.this.f33395s.m19717q("Android-Purchase-Completed-With-Checkout-Session-Id");
            }
            if (z10) {
                if (this.f33422b) {
                    C8752m.this.f33395s.m19717q("Play-Points-Ack-Purchase-Succeed");
                }
                C8752m.this.m36033z0(this.f33421a, C8736e.b.SUCCESS, C8755n0.m36071b(this.f33423c));
                return;
            }
            if (this.f33422b) {
                C8752m.this.f33395s.m19717q("Play-Points-Ack-Purchase-Fail");
            }
            C9721q.m38951k("rbx.purchaseflow", "Failed to acknowledge Purchase");
            C8752m.this.m36024u1();
            if (z11) {
                C8752m.this.m35986P0(this.f33421a, iM9330c);
            }
        }
    }

    /* JADX INFO: renamed from: nj.m$n */
    public class n implements InterfaceC12444f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f33425a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12462k f33426b;

        public n(String str, C12462k c12462k) {
            this.f33425a = str;
            this.f33426b = c12462k;
        }

        @Override // p524w7.InterfaceC12444f
        /* JADX INFO: renamed from: a */
        public void mo36037a(C1692d c1692d, String str) {
            boolean z10 = c1692d.m9330c() == 0;
            C8752m.this.f33395s.m19712l("OnConsumeResponse. Success: " + z10 + ". Message: " + c1692d.toString() + ".");
            if (z10) {
                if (C8737e0.m35868m(this.f33425a)) {
                    C8752m.this.f33395s.m19717q("Play-Points-Consume-Purchase-Succeed");
                }
                C8752m.this.m36014k1(this.f33425a, C8736e.b.SUCCESS);
                C1693e c1693eM35977J0 = C8752m.this.m35977J0(this.f33425a, false);
                if (C8752m.this.m36005b1(this.f33425a, c1693eM35977J0, false, false)) {
                    C8752m.this.f33395s.m19713m(this.f33425a, C8752m.m35909K0(c1693eM35977J0, false), C8752m.this.m35981M0(c1693eM35977J0, false), C8752m.m35911L0(c1693eM35977J0, false));
                } else {
                    C9721q.m38948h("rbx.purchaseflow", "Unable to find skuDetails: " + this.f33425a);
                }
                String strM35887e = C8747j0.m35887e(this.f33426b);
                if (C8752m.this.f33383g.containsKey(strM35887e)) {
                    C8752m.this.f33383g.remove(strM35887e);
                }
            } else {
                if (C8737e0.m35868m(this.f33425a)) {
                    C8752m.this.f33395s.m19717q("Play-Points-Consume-Purchase-Fail");
                }
                C8752m.this.m36026v1();
                C8752m c8752m = C8752m.this;
                c8752m.m36015l1(c8752m.m36025v0(this.f33426b), C8736e.b.CONSUME_ERROR, "OnAcknowledgePurchaseResponse failure");
            }
            C9721q.m38948h("rbx.purchaseflow", "End consume flow.");
        }
    }

    /* JADX INFO: renamed from: nj.m$o */
    public enum o {
        NONE,
        CONNECTING,
        READY
    }

    /* JADX INFO: renamed from: nj.m$p */
    public class p {

        /* JADX INFO: renamed from: a */
        public String f33432a;

        /* JADX INFO: renamed from: b */
        public String f33433b;

        public p(String str, String str2) {
            this.f33432a = str;
            this.f33433b = str2;
        }

        @NonNull
        public String toString() {
            return "{ productType: " + this.f33433b + ", providerProductId: " + this.f33432a + " }";
        }
    }

    /* JADX INFO: renamed from: nj.m$q */
    public interface q {
        /* JADX INFO: renamed from: a */
        void mo35880a(List<C1693e> list);
    }

    /* JADX INFO: renamed from: nj.m$r */
    public interface r {
        /* JADX INFO: renamed from: a */
        void mo36035a();
    }

    public C8752m(InterfaceC8743h0 interfaceC8743h0, InterfaceC8071f interfaceC8071f, C3861g c3861g) {
        o oVar = o.NONE;
        this.f33378b = oVar;
        this.f33379c = oVar;
        this.f33380d = oVar;
        this.f33381e = new Hashtable<>();
        this.f33382f = new Hashtable<>();
        this.f33383g = new Hashtable<>();
        this.f33384h = false;
        this.f33385i = null;
        this.f33387k = null;
        this.f33388l = null;
        this.f33389m = null;
        this.f33390n = BuildConfig.FLAVOR;
        this.f33392p = 0L;
        this.f33393q = true;
        this.f33394r = null;
        this.f33398v = new Hashtable<>();
        this.f33400x = null;
        this.f33401y = null;
        this.f33402z = null;
        this.f33373A = null;
        this.f33374B = null;
        this.f33375C = new j();
        this.f33376D = new k();
        this.f33377a = interfaceC8743h0;
        this.f33396t = interfaceC8071f;
        this.f33395s = c3861g;
    }

    /* JADX INFO: renamed from: F0 */
    public static C8752m m35902F0(Context context) {
        if (f33368E == null) {
            f33368E = new C8752m(new C8730b(), new C8073h(), C3861g.m19667b());
            f33368E.m35996U1(AbstractC1689a.m9180f(context).m9191c(f33368E.f33376D).m9190b(C12456i.m47996c().m48000b().m48001c().m47999a()).m9189a());
            f33368E.m35994T1(new C8731b0(context));
        }
        return f33368E;
    }

    /* JADX INFO: renamed from: G0 */
    public static List<String> m35904G0() {
        String strMo7203T3 = C1336h.m7066a().mo7203T3();
        if (strMo7203T3.isEmpty()) {
            return f33369F;
        }
        if (f33370G == null) {
            f33370G = Arrays.asList(strMo7203T3.split(","));
        }
        return f33370G;
    }

    /* JADX INFO: renamed from: K0 */
    public static String m35909K0(C1693e c1693e, boolean z10) {
        if (z10) {
            List<C1693e.e> listM9340f = c1693e.m9340f();
            Objects.requireNonNull(listM9340f);
            return listM9340f.get(0).m9356c().m9353a().get(0).m9350a();
        }
        C1693e.b bVarM9336b = c1693e.m9336b();
        Objects.requireNonNull(bVarM9336b);
        return bVarM9336b.m9344a();
    }

    /* JADX INFO: renamed from: L0 */
    public static long m35911L0(C1693e c1693e, boolean z10) {
        if (z10) {
            List<C1693e.e> listM9340f = c1693e.m9340f();
            Objects.requireNonNull(listM9340f);
            return listM9340f.get(0).m9356c().m9353a().get(0).m9351b();
        }
        C1693e.b bVarM9336b = c1693e.m9336b();
        Objects.requireNonNull(bVarM9336b);
        return bVarM9336b.m9346c();
    }

    /* JADX INFO: renamed from: N0 */
    public static List<String> m35914N0() {
        String strMo7138K0 = C1336h.m7066a().mo7138K0();
        if (strMo7138K0.isEmpty()) {
            return f33371H;
        }
        if (f33372I == null) {
            f33372I = Arrays.asList(strMo7138K0.split(","));
        }
        return f33372I;
    }

    /* JADX INFO: renamed from: T0 */
    private boolean m35921T0() {
        return this.f33383g.size() > 0;
    }

    /* JADX INFO: renamed from: A0 */
    public void m35961A0(long j10, String str, boolean z10) {
        this.f33392p = j10;
        m35963B0(str, z10);
    }

    /* JADX INFO: renamed from: A1 */
    public final void m35962A1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19724x();
    }

    /* JADX INFO: renamed from: B0 */
    public void m35963B0(String str, boolean z10) {
        this.f33390n = str;
        C9721q.m38942b("rbx.purchaseflow", "attemptGrantPendingPurchases isAppResume:" + z10);
        if (!m36001X0()) {
            C9721q.m38942b("rbx.purchaseflow", "attemptGrantPendingPurchases failed: purchasing is not setup");
            return;
        }
        if (m35995U0()) {
            C9721q.m38942b("rbx.purchaseflow", "attemptGrantPendingPurchases failed: purchase already pending");
            return;
        }
        if (z10) {
            m35984O0();
            return;
        }
        if (!m35921T0()) {
            if (this.f33384h) {
                return;
            }
            m35984O0();
            this.f33384h = true;
            return;
        }
        C9721q.m38942b("rbx.purchaseflow", "Found cached pending purchase. Count = " + this.f33383g.size());
        m35984O0();
    }

    /* JADX INFO: renamed from: B1 */
    public final void m35964B1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19717q("Payments-Protocol-Query-Product-Details-Failed");
    }

    /* JADX INFO: renamed from: C0 */
    public final void m35965C0(C12462k c12462k) {
        String strM36025v0 = m36025v0(c12462k);
        if (C1336h.m7066a().mo7393u0() || !C8737e0.m35867l(strM36025v0)) {
            C9721q.m38948h("rbx.purchaseflow", "Consuming Purchase");
            this.f33377a.mo35841g(C12440e.m47983b().m47987b(c12462k.m48022g()).m47986a(), new n(strM36025v0, c12462k));
        } else if (C8737e0.m35868m(strM36025v0)) {
            this.f33395s.m19717q("Play-Points-Not-Consume-Purchase");
        }
    }

    /* JADX INFO: renamed from: C1 */
    public final void m35966C1(boolean z10) {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19688Q(z10);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m35967D0() {
        InterfaceC8100o interfaceC8100o = this.f33397u;
        if (interfaceC8100o != null) {
            interfaceC8100o.mo7034c();
        }
        C2998a c2998a = new C2998a(this.f33396t);
        String str = this.f33394r;
        String str2 = (str == null || str.isEmpty()) ? null : this.f33394r;
        if (this.f33393q) {
            c2998a.m15759e(C1250b1.m6779c1(), this.f33387k, this.f33389m, str2, this.f33375C);
        } else {
            c2998a.m15757c(C1250b1.m6779c1(), this.f33387k, this.f33389m, str2, this.f33375C);
        }
    }

    /* JADX INFO: renamed from: D1 */
    public final void m35968D1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19689R();
    }

    /* JADX INFO: renamed from: E0 */
    public final void m35969E0(ValidatePurchaseResponsePayload validatePurchaseResponsePayload) {
        String strM9355b;
        InterfaceC8100o interfaceC8100o = this.f33397u;
        if (interfaceC8100o != null) {
            interfaceC8100o.mo7035d();
        }
        this.f33395s.m19712l("PurchaseStarted.");
        C1693e c1693eM35977J0 = m35977J0(this.f33387k, this.f33391o);
        if (m36004a1(this.f33387k, c1693eM35977J0, this.f33391o)) {
            ArrayList arrayList = new ArrayList();
            if (this.f33391o) {
                if (C1336h.m7066a().mo7260b4()) {
                    strM9355b = m36027w0(c1693eM35977J0);
                    if (strM9355b == null) {
                        m36015l1(this.f33387k, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "No matching or base plan offer available for subscription product: " + this.f33387k);
                        return;
                    }
                } else {
                    strM9355b = c1693eM35977J0.m9340f().get(0).m9355b();
                }
                arrayList.add(C1691c.b.m9305b().m9314c(c1693eM35977J0).m9313b(strM9355b).m9312a());
            } else {
                arrayList.add(C1691c.b.m9305b().m9314c(c1693eM35977J0).m9312a());
            }
            C1691c.a aVarM9304d = C1691c.m9278b().m9302b((validatePurchaseResponsePayload == null || validatePurchaseResponsePayload.getUserId() == null || validatePurchaseResponsePayload.getUserId().longValue() <= 0) ? this.f33390n : String.valueOf(validatePurchaseResponsePayload.getUserId())).m9304d(arrayList);
            String str = this.f33399w;
            if (str != null) {
                aVarM9304d.m9303c(str);
                this.f33395s.m19717q("Android-Purchase-Initiated-With-Charge-Request-Id");
            } else if (validatePurchaseResponsePayload == null || validatePurchaseResponsePayload.getCheckoutSessionId() == null) {
                C9721q.m38951k("rbx.purchaseflow", "Both mCurrentChargeRequestId and mCurrentCheckoutSessionId is null.");
                this.f33395s.m19717q("Android-Purchase-Initiated-Without-Obfuscated-Profile-Id");
            } else {
                aVarM9304d.m9303c(validatePurchaseResponsePayload.getCheckoutSessionId());
                this.f33395s.m19717q("Android-Purchase-Initiated-With-Checkout-Session-Id");
            }
            C1691c c1691cM9301a = aVarM9304d.m9301a();
            if (this.f33386j.getIntent() == null) {
                this.f33386j.setIntent(new Intent());
            }
            if (this.f33377a.mo35842h(this.f33386j, c1691cM9301a).m9330c() != 0) {
                m36015l1(this.f33387k, C8736e.b.FAILED_PURCHASE_RESPONSE, "BillingClient.launchBillingFlow failed");
            }
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final void m35970E1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19690S(this.f33393q, false);
    }

    /* JADX INFO: renamed from: F1 */
    public final void m35971F1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19691T(this.f33393q, false);
    }

    /* JADX INFO: renamed from: G1 */
    public final void m35972G1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19698a0(this.f33393q, false);
    }

    /* JADX INFO: renamed from: H0 */
    public final String m35973H0(List<C12462k> list) {
        Iterator<C12462k> it = list.iterator();
        String str = BuildConfig.FLAVOR;
        while (it.hasNext()) {
            str = str + m36025v0(it.next()) + "; ";
        }
        return str;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m35974H1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19692U(this.f33393q, false);
    }

    /* JADX INFO: renamed from: I0 */
    public final String m35975I0(C12462k c12462k) {
        try {
            Long.parseLong(c12462k.m48016a().m47977b());
            return c12462k.m48016a().m47977b();
        } catch (Exception unused) {
            C9721q.m38951k("rbx.purchaseflow", "PaymentsProtocol: purchase.getAccountIdentifiers().getObfuscatedProfileId() did not return an integer and is not a valid checkoutSessionId.");
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final void m35976I1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19693V(this.f33393q, false);
    }

    /* JADX INFO: renamed from: J0 */
    public final C1693e m35977J0(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (z10 && this.f33382f.containsKey(str)) {
            return this.f33382f.get(str);
        }
        if (!z10 && this.f33381e.containsKey(str)) {
            return this.f33381e.get(str);
        }
        C9721q.m38945e("rbx.purchaseflow", "Unable to get product details for productId: " + str);
        return null;
    }

    /* JADX INFO: renamed from: J1 */
    public final void m35978J1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19694W(this.f33393q, false);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m35979K1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19695X(this.f33393q, false);
    }

    /* JADX INFO: renamed from: L1 */
    public final void m35980L1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19696Y(this.f33393q, false);
    }

    /* JADX INFO: renamed from: M0 */
    public final String m35981M0(C1693e c1693e, boolean z10) {
        if (z10) {
            List<C1693e.e> listM9340f = c1693e.m9340f();
            Objects.requireNonNull(listM9340f);
            return listM9340f.get(0).m9356c().m9353a().get(0).m9352c();
        }
        C1693e.b bVarM9336b = c1693e.m9336b();
        Objects.requireNonNull(bVarM9336b);
        return bVarM9336b.m9347d();
    }

    /* JADX INFO: renamed from: M1 */
    public final void m35982M1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19697Z(this.f33393q, false);
    }

    /* JADX INFO: renamed from: N1 */
    public final void m35983N1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19699b0(this.f33393q, false);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m35984O0() {
        C9721q.m38948h("rbx.purchaseflow", "Do Google Purchase GrantPending");
        if (!C1336h.m7066a().mo7088D()) {
            m36021r1("inapp");
            m36021r1("subs");
        } else if (m35999W0()) {
            C12474o c12474oM48041a = C12474o.m48036b().m48042b("inapp").m48041a();
            C12474o c12474oM48041a2 = C12474o.m48036b().m48042b("subs").m48041a();
            m35966C1(false);
            this.f33377a.mo35840f(c12474oM48041a, new c());
            m35966C1(true);
            this.f33377a.mo35840f(c12474oM48041a2, new d());
        }
    }

    /* JADX INFO: renamed from: O1 */
    public final void m35985O1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19700c0();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m35986P0(C12462k c12462k, int i10) {
        C9721q.m38948h("rbx.purchaseflow", "Acknowledge error, response code: " + i10 + ", skipping client side acknowledge purchase.");
        this.f33395s.m19717q("Android-Purchase-With-Checkout-Session-Id-Acknowledge-Error-Ignore");
        String strM35887e = C8747j0.m35887e(c12462k);
        if (this.f33383g.containsKey(strM35887e)) {
            this.f33383g.remove(strM35887e);
        }
        String strM36025v0 = m36025v0(c12462k);
        if (!m36002Y0(c12462k)) {
            C1693e c1693eM35977J0 = m35977J0(strM36025v0, false);
            if (m36005b1(strM36025v0, c1693eM35977J0, false, false)) {
                this.f33395s.m19713m(strM36025v0, m35909K0(c1693eM35977J0, false), m35981M0(c1693eM35977J0, false), m35911L0(c1693eM35977J0, false));
            } else {
                C9721q.m38948h("rbx.purchaseflow", "Unable to find skuDetails: " + strM36025v0);
            }
        }
        m36014k1(strM36025v0, C8736e.b.SUCCESS);
    }

    /* JADX INFO: renamed from: P1 */
    public final void m35987P1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19701d0();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m35988Q0(C1692d c1692d, List<C12462k> list) {
        int iM9330c = c1692d.m9330c();
        if (iM9330c != 0) {
            C9721q.m38941a("Failed QueryPurchases. BillingResult: " + c1692d);
            return;
        }
        for (C12462k c12462k : list) {
            int iM48021f = c12462k.m48021f();
            if (iM48021f == 0) {
                m35987P1();
            } else if (iM48021f == 1) {
                C9721q.m38942b("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolGrantPendingPurchases for purchase " + c12462k);
                IAPPurchaseManager.nativeSetPurchaseTokenAndPackageNamePaymentsProtocol(c12462k.m48022g(), c12462k.m48019d());
                IAPPurchaseManager.nativeFinishPaymentsProtocolPurchase(m36025v0(c12462k), iM9330c, C1336h.m7066a().mo7297g2() ? m35975I0(c12462k) : c12462k.m48016a().m47976a());
            } else if (iM48021f == 2) {
                m35968D1();
            }
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m35989Q1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19702e0(this.f33393q, false);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m35990R0(List<C12462k> list, final boolean z10) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final Hashtable hashtable = new Hashtable();
        for (C12462k c12462k : list) {
            String strM36025v0 = m36025v0(c12462k);
            boolean zM36002Y0 = m36002Y0(c12462k);
            if (m35977J0(strM36025v0, zM36002Y0) != null) {
                m35992S0(c12462k, z10);
            } else {
                if (zM36002Y0) {
                    arrayList2.add(new p(strM36025v0, "subs"));
                } else {
                    arrayList.add(new p(strM36025v0, "inapp"));
                }
                hashtable.put(strM36025v0, c12462k);
            }
        }
        q qVar = new q() { // from class: nj.i
            @Override // p310nj.C8752m.q
            /* JADX INFO: renamed from: a */
            public final void mo35880a(List list2) {
                this.f33350a.m36006c1(hashtable, z10, list2);
            }
        };
        if (!arrayList.isEmpty()) {
            m36019p1(arrayList, qVar);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        m36019p1(arrayList2, qVar);
    }

    /* JADX INFO: renamed from: R1 */
    public final void m35991R1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19704f0(this.f33393q, false);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m35992S0(C12462k c12462k, boolean z10) {
        C9721q.m38948h("rbx.purchaseflow", "Handle single purchase. Product id: " + m36025v0(c12462k) + ". Order id: " + c12462k.m48017b() + ". isAcknowledged: " + c12462k.m48024i());
        int iM48021f = c12462k.m48021f();
        if (iM48021f == 0) {
            m35987P1();
        } else if (iM48021f == 2) {
            m35968D1();
        }
        if (c12462k.m48021f() != 1) {
            return;
        }
        this.f33383g.put(C8747j0.m35887e(c12462k), c12462k);
        if (!C8737e0.m35868m(m36025v0(c12462k))) {
            C12424a c12424aM48016a = c12462k.m48016a();
            String strM47976a = c12424aM48016a.m47976a();
            String strM47977b = c12424aM48016a.m47977b();
            String str = this.f33390n;
            if (str == null || !str.equals(strM47976a)) {
                long j10 = this.f33392p;
                if ((j10 <= 0 || !Long.toString(j10).equals(strM47976a)) && (strM47977b == null || strM47977b.equals(BuildConfig.FLAVOR))) {
                    m36028w1();
                    if (C1336h.m7066a().mo7145L0()) {
                        String str2 = this.f33390n;
                        if (str2 == null) {
                            m35962A1();
                        } else if (!str2.equals(strM47976a)) {
                            m36034z1();
                        }
                        long j11 = this.f33392p;
                        if (j11 <= 0) {
                            m36030x1();
                            return;
                        } else {
                            if (Long.toString(j11).equals(strM47976a)) {
                                return;
                            }
                            m36032y1();
                            return;
                        }
                    }
                    return;
                }
            }
        }
        m36000W1(c12462k, C8747j0.m35887e(c12462k), z10);
    }

    /* JADX INFO: renamed from: S1 */
    public final void m35993S1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19706g0(this.f33393q, false);
    }

    /* JADX INFO: renamed from: T1 */
    public void m35994T1(C8731b0 c8731b0) {
        this.f33385i = c8731b0;
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m35995U0() {
        return this.f33387k != null;
    }

    /* JADX INFO: renamed from: U1 */
    public void m35996U1(AbstractC1689a abstractC1689a) {
        o oVar = this.f33378b;
        if (oVar == o.READY) {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client is already setup");
            return;
        }
        o oVar2 = o.CONNECTING;
        if (oVar == oVar2) {
            C9721q.m38948h("rbx.purchaseflow", "Google Billing Client is already connecting");
            return;
        }
        this.f33377a.mo35839e(abstractC1689a);
        this.f33378b = oVar2;
        C9721q.m38948h("rbx.purchaseflow", "Connecting Google Billing's Client");
        this.f33377a.mo35843i(new f());
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m35997V0(String str) {
        return m35914N0().contains(str);
    }

    /* JADX INFO: renamed from: V1 */
    public final boolean m35998V1(String str, String str2, Activity activity, long j10, InterfaceC8100o interfaceC8100o, boolean z10) {
        C9721q.m38948h("rbx.purchaseflow", "startPurchase productId: " + str2 + ", isSubscriptionPurchase: " + z10 + "isInApp: " + this.f33393q);
        this.f33390n = str;
        if (!m35999W0()) {
            return false;
        }
        this.f33397u = interfaceC8100o;
        this.f33392p = j10;
        this.f33387k = str2;
        this.f33386j = activity;
        this.f33391o = m35997V0(str2);
        i iVar = new i(str2);
        if (this.f33391o) {
            m36022s1(iVar);
            return true;
        }
        m36020q1(iVar);
        return true;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m35999W0() {
        return !this.f33390n.isEmpty() && m36001X0();
    }

    /* JADX INFO: renamed from: W1 */
    public final void m36000W1(C12462k c12462k, String str, boolean z10) {
        boolean zM35868m = C8737e0.m35868m(m36025v0(c12462k));
        C8731b0 c8731b0 = this.f33385i;
        boolean z11 = c8731b0 != null && c8731b0.m35846c(str);
        if (!c12462k.m48024i() || (zM35868m && !z11)) {
            m36013j1(c12462k, z10);
        } else {
            m36033z0(c12462k, C8736e.b.ALREADY_ACKNOWLEDGED, new RobloxPurchaseInfo());
        }
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m36001X0() {
        InterfaceC8743h0 interfaceC8743h0 = this.f33377a;
        return interfaceC8743h0 != null && this.f33378b == o.READY && interfaceC8743h0.mo35835a();
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m36002Y0(C12462k c12462k) {
        String strM36025v0 = m36025v0(c12462k);
        return m35997V0(strM36025v0) || !(m35904G0().contains(strM36025v0) || C8737e0.m35868m(strM36025v0));
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m36003Z0(String str) {
        String str2 = this.f33387k;
        if (str2 == null || str == null) {
            return false;
        }
        return str2.equals(str);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: a */
    public boolean mo32914a(final String str, final long j10, final String str2, final String str3, final Activity activity) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolStartPurchase.");
        this.f33395s.m19712l("PurchaseStarted.");
        final boolean zM35997V0 = m35997V0(str);
        if (zM35997V0 && this.f33377a.mo35836b("subscriptions").m9330c() != 0) {
            return false;
        }
        if (this.f33377a.mo35836b("fff").m9330c() != 0) {
            m35974H1();
            return false;
        }
        IAPPurchaseManager.nativeSetUserId(j10);
        this.f33392p = j10;
        this.f33390n = str2;
        this.f33387k = str;
        String str4 = zM35997V0 ? "subs" : "inapp";
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1694f.b.m9363b().m9371b(str).m9372c(str4).m9370a());
        this.f33377a.mo35837c(C1694f.m9357a().m9362b(arrayList).m9361a(), new InterfaceC12459j() { // from class: nj.f
            @Override // p524w7.InterfaceC12459j
            /* JADX INFO: renamed from: a */
            public final void mo35874a(C1692d c1692d, C12471n c12471n) {
                this.f33330a.m36010g1(zM35997V0, j10, str2, str, activity, str3, c1692d, c12471n);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m36004a1(String str, C1693e c1693e, boolean z10) {
        return m36005b1(str, c1693e, z10, true);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: b */
    public boolean mo32915b(String str, String str2, Activity activity, long j10, InterfaceC8100o interfaceC8100o) {
        this.f33393q = false;
        return m35998V1(str, str2, activity, j10, interfaceC8100o, false);
    }

    /* JADX INFO: renamed from: b1 */
    public final boolean m36005b1(String str, C1693e c1693e, boolean z10, boolean z11) {
        if (c1693e == null) {
            C9721q.m38948h("rbx.purchaseflow", "Product details not found after query.");
            if (z11) {
                m36015l1(str, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "Product details not found");
            }
            return false;
        }
        if (z10 && c1693e.m9340f() == null) {
            if (z11) {
                m36015l1(this.f33387k, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "Product subscription offer details not found");
            }
            return false;
        }
        if (z10 || c1693e.m9336b() != null) {
            return true;
        }
        if (z11) {
            m36015l1(this.f33387k, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "Product subscription offer details not found");
        }
        return false;
    }

    /* JADX INFO: renamed from: c1 */
    public final /* synthetic */ void m36006c1(Map map, boolean z10, List list) {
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
                    m35992S0((C12462k) map.get(strM9338d), z10);
                } else {
                    C9721q.m38945e("rbx.purchaseflow", "Cannot find purchase associated with product details. ProductId: " + strM9338d);
                }
            }
        }
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: d */
    public boolean mo32917d(long j10, String str, String str2, Activity activity, final boolean z10, InterfaceC8100o interfaceC8100o) {
        final C8732c c8732c = new C8732c(str2);
        if (!c8732c.m35848b()) {
            C9721q.m38945e("rbx.purchaseflow", "Purchase request is invalid. Raw payload: " + str2);
            return false;
        }
        if (c8732c.m35849c() && this.f33377a.mo35836b("subscriptions").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "Google Billing Client does not support subscription purchases.");
            return false;
        }
        C9721q.m38948h("rbx.purchaseflow", "Initiated purchase. Params: " + c8732c);
        this.f33390n = Long.toString(j10);
        if (!m35999W0()) {
            C9721q.m38945e("rbx.purchaseflow", "Purchasing is not enabled. Params: " + c8732c);
            return false;
        }
        this.f33392p = j10;
        this.f33387k = c8732c.m35852f();
        this.f33399w = c8732c.m35847a();
        this.f33374B = c8732c.m35850d();
        this.f33386j = activity;
        this.f33393q = !z10;
        this.f33397u = interfaceC8100o;
        this.f33391o = c8732c.m35849c();
        if (c8732c.m35849c()) {
            this.f33398v.put(c8732c.m35852f(), str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p(c8732c.m35852f(), c8732c.m35853g()));
        m36019p1(arrayList, new q() { // from class: nj.l
            @Override // p310nj.C8752m.q
            /* JADX INFO: renamed from: a */
            public final void mo35880a(List list) {
                this.f33364a.m36012i1(c8732c, z10, list);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: d1 */
    public final /* synthetic */ void m36007d1(C1692d c1692d, List list) {
        if (c1692d.m9330c() != 0) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: Failed QueryPurchases. BillingResult: " + c1692d);
            return;
        }
        this.f33395s.m19712l("PaymentsProtocol: QueryInAppPurchases. ItemsCount: " + list.size() + ". Items: " + m35973H0(list));
        m35988Q0(c1692d, list);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: e */
    public String mo32918e(String str) {
        boolean zM35997V0 = m35997V0(str);
        this.f33391o = zM35997V0;
        C1693e c1693eM35977J0 = m35977J0(str, zM35997V0);
        return !m36004a1(str, c1693eM35977J0, this.f33391o) ? BuildConfig.FLAVOR : m35981M0(c1693eM35977J0, this.f33391o);
    }

    /* JADX INFO: renamed from: e1 */
    public final /* synthetic */ void m36008e1(C1692d c1692d, List list) {
        if (c1692d.m9330c() != 0) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: Failed QueryPurchases. BillingResult: " + c1692d);
            return;
        }
        this.f33395s.m19712l("PaymentsProtocol: QuerySubsPurchases. ItemsCount: " + list.size() + ". Items: " + m35973H0(list));
        m35988Q0(c1692d, list);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: f */
    public boolean mo32919f(String str, String str2, Activity activity, InterfaceC8100o interfaceC8100o, boolean z10) {
        this.f33393q = true;
        return m35998V1(str, str2, activity, 0L, interfaceC8100o, z10);
    }

    /* JADX INFO: renamed from: f1 */
    public final /* synthetic */ void m36009f1(C8732c c8732c, long j10, String str, String str2, Activity activity, List list) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: trying with dynamic query.");
        if (list == null || list.isEmpty()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: dynamic query dynamicProductDetailsList is empty.");
            return;
        }
        this.f33391o = this.f33373A.equals("subs");
        C1693e c1693e = (C1693e) list.get(0);
        if (!m36005b1(this.f33402z, c1693e, this.f33391o, false)) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: invalid dynamic productDetails.");
            return;
        }
        String strM35981M0 = m35981M0(c1693e, c8732c.m35849c());
        this.f33389m = strM35981M0;
        IAPPurchaseManager.nativeSetProviderCurrencyCode(strM35981M0);
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolStartPurchase with payload string opening billing.");
        m36017n1(c1693e, this.f33391o, j10, str, str2, activity, c8732c.m35847a(), BuildConfig.FLAVOR);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: g */
    public boolean mo32920g(final String str, final long j10, final String str2, final Activity activity, String str3) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolStartPurchase with payload string.");
        this.f33395s.m19712l("PurchaseStarted.");
        final C8732c c8732c = new C8732c(str3);
        if (c8732c.m35849c() && this.f33377a.mo35836b("subscriptions").m9330c() != 0) {
            return false;
        }
        if (this.f33377a.mo35836b("fff").m9330c() != 0) {
            m35974H1();
            return false;
        }
        IAPPurchaseManager.nativeSetUserId(j10);
        this.f33392p = j10;
        this.f33390n = str2;
        this.f33387k = str;
        this.f33402z = c8732c.m35852f();
        this.f33373A = c8732c.m35853g();
        this.f33400x = c8732c.m35847a();
        this.f33374B = c8732c.m35850d();
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: " + this.f33402z + ", " + this.f33373A);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p(this.f33402z, this.f33373A));
        m36019p1(arrayList, new q() { // from class: nj.k
            @Override // p310nj.C8752m.q
            /* JADX INFO: renamed from: a */
            public final void mo35880a(List list) {
                this.f33358a.m36009f1(c8732c, j10, str2, str, activity, list);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: g1 */
    public final /* synthetic */ void m36010g1(boolean z10, long j10, String str, String str2, Activity activity, String str3, C1692d c1692d, C12471n c12471n) {
        List<C1693e> listM48035a = c12471n.m48035a();
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: queryProductDetailsAsync.");
        if (c1692d.m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "PaymentsProtocol: Failed to get product details. BillingResult: " + c1692d);
            if (C1336h.m7066a().mo7145L0()) {
                m35964B1();
                return;
            }
            return;
        }
        if (listM48035a.isEmpty()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: productDetailsList is empty.");
            return;
        }
        Iterator<C1693e> it = listM48035a.iterator();
        C1693e next = null;
        while (it.hasNext()) {
            next = it.next();
            next.m9339e().equals("subs");
        }
        m36017n1(next, z10, j10, str, str2, activity, BuildConfig.FLAVOR, str3);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: h */
    public boolean mo32921h(String str, long j10, long j11) {
        boolean z10;
        if (((int) j10) != 0) {
            m35982M1();
            IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.FAILED_PURCHASE_RESPONSE, this.f33387k));
            z10 = false;
        } else {
            m35983N1();
            IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.SUCCESS, this.f33387k));
            z10 = true;
        }
        if (C1336h.m7066a().mo7401v1()) {
            String str2 = this.f33401y;
            if (str2 == null) {
                str2 = BuildConfig.FLAVOR;
            }
            NativeGLInterface.nativeInGamePurchaseFinishedV2(z10, j11, str, str2);
        } else {
            NativeGLInterface.nativeInGamePurchaseFinished(z10, j11, str);
        }
        return true;
    }

    /* JADX INFO: renamed from: h1 */
    public final /* synthetic */ void m36011h1(List list, q qVar, C1692d c1692d, C12471n c12471n) {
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
                    this.f33382f.put(c1693e.m9338d(), c1693e);
                } else {
                    this.f33381e.put(c1693e.m9338d(), c1693e);
                }
            }
            C9721q.m38948h("rbx.purchaseflow", "queryProductDetails Success. Products: " + list);
        }
        qVar.mo35880a(listM48035a);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: i */
    public boolean mo32922i(String str) {
        this.f33400x = str;
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: i1 */
    public final /* synthetic */ void m36012i1(C8732c c8732c, boolean z10, List list) {
        if (list == null || list.isEmpty()) {
            m36015l1(c8732c.m35852f(), C8736e.b.FAILED_PRODUCT_NOT_FOUND, "Product details not found");
            return;
        }
        C1693e c1693e = (C1693e) list.get(0);
        if (m36004a1(c8732c.m35852f(), c1693e, c8732c.m35849c())) {
            this.f33389m = m35981M0(c1693e, c8732c.m35849c());
            this.f33395s.m19707h0(new C8098m(this.f33390n, c8732c.m35852f(), !z10));
            m35969E0(null);
        }
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: j */
    public void mo32923j(InterfaceC4315s0 interfaceC4315s0) {
        this.f33397u = interfaceC4315s0;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m36013j1(C12462k c12462k, boolean z10) {
        if (this.f33397u != null && m36003Z0(m36025v0(c12462k))) {
            this.f33397u.mo7033b();
        }
        new C8103r(this.f33396t).m32940b(C1250b1.m6782d1(), new C8734d(c12462k, z10, this.f33393q), new l(c12462k));
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: k */
    public void mo32924k(boolean z10) {
        this.f33393q = z10;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m36014k1(String str, C8736e.b bVar) {
        C8736e.b bVar2 = C8736e.b.SUCCESS;
        if (bVar == bVar2) {
            m35983N1();
        } else if (bVar == C8736e.b.USER_CANCELLED) {
            m35980L1();
        } else if (bVar == C8736e.b.ALREADY_ACKNOWLEDGED) {
            m35979K1();
        } else {
            m35982M1();
        }
        if (this.f33397u != null && m36003Z0(str)) {
            InterfaceC8100o interfaceC8100o = this.f33397u;
            if (interfaceC8100o instanceof InterfaceC4315s0) {
                if (this.f33392p != 0) {
                    String str2 = this.f33401y;
                    if (str2 == null) {
                        str2 = BuildConfig.FLAVOR;
                    }
                    String str3 = str2;
                    if (this.f33398v.containsKey(str)) {
                        ((InterfaceC4315s0) this.f33397u).mo15752a(bVar == bVar2, this.f33392p, this.f33398v.get(str), str3);
                        return;
                    }
                    ((InterfaceC4315s0) this.f33397u).mo15752a(bVar == bVar2, this.f33392p, this.f33387k, str3);
                } else {
                    C9721q.m38951k("rbx.purchaseflow", "Ignore calling inGamePurchaseFinished: mUserId=" + this.f33392p + ". mProductId=" + this.f33387k + ".. checkoutSessionId=" + this.f33401y + ".");
                }
            } else if (interfaceC8100o != null) {
                interfaceC8100o.mo7036e(new C8736e(bVar, this.f33387k));
            }
        }
        if (m36003Z0(str)) {
            m36023t1();
        }
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: l */
    public boolean mo32925l(String str, String str2, Activity activity, InterfaceC8100o interfaceC8100o, boolean z10, String str3) {
        this.f33393q = true;
        if (str3 != null) {
            this.f33394r = str3;
        }
        C9721q.m38948h("rbx.purchaseflow", "startInAppPurchase productId: " + str2 + ", isSubscriptionPurchase: " + z10 + ", paymentSessionId: " + this.f33394r);
        return m35998V1(str, str2, activity, 0L, interfaceC8100o, z10);
    }

    /* JADX INFO: renamed from: l1 */
    public final void m36015l1(String str, C8736e.b bVar, String str2) {
        if (str2 != null && str2.length() > 0) {
            this.f33395s.m19712l(str2);
        }
        m36014k1(str, bVar);
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: m */
    public boolean mo32926m(String str) {
        this.f33401y = str;
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: m1 */
    public void m36016m1(long j10, String str, boolean z10) {
        if (j10 > 0) {
            IAPPurchaseManager.nativeSetUserId(j10);
        }
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolGrantPendingPurchases attempt.");
        if (!m36001X0()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolGrantPendingPurchases failed because purchasing is not setup.");
            return;
        }
        if (m35995U0()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolGrantPendingPurchases failed because purchase is currently in progress.");
            return;
        }
        if (!z10 && this.f33384h) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolGrantPendingPurchases failed because it should only be triggered if queried history is stale or during app resume.");
            return;
        }
        if (!C1336h.m7066a().mo7088D()) {
            m36018o1("inapp");
            m36018o1("subs");
            this.f33384h = true;
            return;
        }
        C12474o c12474oM48041a = C12474o.m48036b().m48042b("inapp").m48041a();
        C12474o c12474oM48041a2 = C12474o.m48036b().m48042b("subs").m48041a();
        m35966C1(false);
        this.f33377a.mo35840f(c12474oM48041a, new InterfaceC12465l() { // from class: nj.g
            @Override // p524w7.InterfaceC12465l
            /* JADX INFO: renamed from: a */
            public final void mo35879a(C1692d c1692d, List list) {
                this.f33347a.m36007d1(c1692d, list);
            }
        });
        m35966C1(true);
        this.f33377a.mo35840f(c12474oM48041a2, new InterfaceC12465l() { // from class: nj.h
            @Override // p524w7.InterfaceC12465l
            /* JADX INFO: renamed from: a */
            public final void mo35879a(C1692d c1692d, List list) {
                this.f33349a.m36008e1(c1692d, list);
            }
        });
        this.f33384h = true;
    }

    @Override // p295mj.InterfaceC8096k
    /* JADX INFO: renamed from: n */
    public void mo32927n(int i10) {
        C2998a.e eVar;
        if (i10 == 200) {
            C9721q.m38948h("rbx.purchaseflow", "Validation successful");
            eVar = C2998a.e.OK;
            this.f33395s.m19673B();
        } else if (i10 == 429) {
            C9721q.m38945e("rbx.purchaseflow", "Service has been rate limited to user.");
            eVar = C2998a.e.LIMIT;
            this.f33395s.m19678G();
        } else if (i10 == 500) {
            C9721q.m38945e("rbx.purchaseflow", "Server Error");
            eVar = C2998a.e.UNKNOWN_ERROR;
            this.f33395s.m19679H();
        } else if (i10 == 400) {
            C9721q.m38945e("rbx.purchaseflow", "Service has thrown an uknown exception.");
            eVar = C2998a.e.ERROR;
            this.f33395s.m19674C();
        } else if (i10 == 401) {
            C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request. Auth cookie is needed.");
            eVar = C2998a.e.ERROR;
            this.f33395s.m19675D();
        } else if (i10 == 403) {
            C9721q.m38945e("rbx.purchaseflow", "Unauthorized to make request. XSRF token is needed.");
            eVar = C2998a.e.ERROR;
            this.f33395s.m19676E();
        } else if (i10 != 404) {
            C9721q.m38945e("rbx.purchaseflow", "Validation unknown error: " + i10);
            eVar = C2998a.e.UNKNOWN_ERROR;
            this.f33395s.m19681J();
        } else {
            C9721q.m38945e("rbx.purchaseflow", "{validateModel} is invalid.");
            eVar = C2998a.e.ERROR;
            this.f33395s.m19677F();
        }
        int i11 = e.f33408a[eVar.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                m35971F1();
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.VALIDATION_ERROR, this.f33387k));
                return;
            }
            if (i11 == 3) {
                m35976I1();
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.VALIDATION_RETRY, this.f33387k));
            } else if (i11 == 4) {
                m35972G1();
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.VALIDATION_LIMIT, this.f33387k));
            } else if (i11 != 5) {
                m35978J1();
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.UNKNOWN, this.f33387k));
            } else {
                m35972G1();
                IAPPurchaseManager.paymentsProtocolPurchaseFinished(new C8736e(C8736e.b.VALIDATION_LIMIT_UNDER_13, this.f33387k));
            }
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final void m36017n1(C1693e c1693e, boolean z10, long j10, String str, String str2, Activity activity, String str3, String str4) {
        String strM9355b;
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolOpenBillingFlow");
        ArrayList arrayList = new ArrayList();
        if (z10) {
            if (C1336h.m7066a().mo7260b4()) {
                strM9355b = m36027w0(c1693e);
                if (strM9355b == null) {
                    m36015l1(str2, C8736e.b.FAILED_PRODUCT_NOT_FOUND, "No matching or base plan offer available for subscription product: " + str2);
                    return;
                }
            } else {
                strM9355b = c1693e.m9340f().get(0).m9355b();
            }
            arrayList.add(C1691c.b.m9305b().m9314c(c1693e).m9313b(strM9355b).m9312a());
        } else {
            arrayList.add(C1691c.b.m9305b().m9314c(c1693e).m9312a());
        }
        if (j10 > 0) {
            str = Long.toString(j10);
        }
        C1691c.a aVarM9304d = C1691c.m9278b().m9302b(str).m9304d(arrayList);
        if (!C1336h.m7066a().mo7297g2()) {
            String str5 = this.f33400x;
            if (str5 != null) {
                aVarM9304d.m9303c(str5);
                this.f33395s.m19717q("Android-Purchase-Initiated-With-Charge-Request-Id");
            } else {
                String str6 = this.f33401y;
                if (str6 != null) {
                    aVarM9304d.m9303c(str6);
                    this.f33395s.m19717q("Android-Purchase-Initiated-With-Checkout-Session-Id");
                } else {
                    C9721q.m38951k("rbx.purchaseflow", "Both mStoredChargeRequestId and mCurrentCheckoutSessionId are null.");
                    this.f33395s.m19717q("Android-Purchase-Initiated-Without-Obfuscated-Profile-Id");
                }
            }
        } else if (str3 != null && !str3.isEmpty()) {
            aVarM9304d.m9303c(str3);
            this.f33395s.m19717q("Android-Purchase-Initiated-With-Charge-Request-Id");
        } else if (str4 == null || str4.isEmpty()) {
            C9721q.m38951k("rbx.purchaseflow", "Both chargeRequestId and checkoutSessionId are empty.");
            this.f33395s.m19717q("Android-Purchase-Initiated-Without-Obfuscated-Profile-Id");
        } else {
            aVarM9304d.m9303c(str4);
            this.f33395s.m19717q("Android-Purchase-Initiated-With-Checkout-Session-Id");
        }
        C1691c c1691cM9301a = aVarM9304d.m9301a();
        this.f33388l = str2;
        if (this.f33377a.mo35842h(activity, c1691cM9301a).m9330c() != 0) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: launchBillingFlow failed!");
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m36018o1(String str) {
        if (m35999W0()) {
            this.f33377a.mo35840f(C12474o.m48036b().m48042b(str).m48041a(), new b());
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m36019p1(final List<p> list, final q qVar) {
        if (this.f33377a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            m35974H1();
            qVar.mo35880a(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (p pVar : list) {
            arrayList.add(C1694f.b.m9363b().m9371b(pVar.f33432a).m9372c(pVar.f33433b).m9370a());
        }
        this.f33377a.mo35837c(C1694f.m9357a().m9362b(arrayList).m9361a(), new InterfaceC12459j() { // from class: nj.j
            @Override // p524w7.InterfaceC12459j
            /* JADX INFO: renamed from: a */
            public final void mo35874a(C1692d c1692d, C12471n c12471n) {
                this.f33355a.m36011h1(list, qVar, c1692d, c12471n);
            }
        });
    }

    /* JADX INFO: renamed from: q1 */
    public final void m36020q1(r rVar) {
        C9721q.m38942b("rbx.purchaseflow", "Attempt queryInAppProduct");
        if (this.f33377a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            m35974H1();
            if (rVar != null) {
                rVar.mo36035a();
                return;
            }
            return;
        }
        o oVar = this.f33379c;
        if (oVar == o.READY) {
            C9721q.m38942b("rbx.purchaseflow", "queryInAppProduct is setup already");
            if (rVar != null) {
                rVar.mo36035a();
                return;
            }
            return;
        }
        if (oVar != o.NONE) {
            C9721q.m38942b("rbx.purchaseflow", "queryInAppProduct is pending");
            return;
        }
        List<String> listM35904G0 = m35904G0();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM35904G0.iterator();
        while (it.hasNext()) {
            arrayList.add(C1694f.b.m9363b().m9371b(it.next()).m9372c("inapp").m9370a());
        }
        C1694f c1694fM9361a = C1694f.m9357a().m9362b(arrayList).m9361a();
        this.f33379c = o.CONNECTING;
        this.f33377a.mo35837c(c1694fM9361a, new g(rVar));
    }

    /* JADX INFO: renamed from: r1 */
    public final void m36021r1(String str) {
        if (m35999W0()) {
            this.f33377a.mo35840f(C12474o.m48036b().m48042b(str).m48041a(), new a(str));
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final void m36022s1(r rVar) {
        C9721q.m38942b("rbx.purchaseflow", "Attempt querySubsProduct");
        if (this.f33377a.mo35836b("subscriptions").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "Google Billing Client does not support subscription purchases.");
            return;
        }
        if (this.f33377a.mo35836b("fff").m9330c() != 0) {
            C9721q.m38945e("rbx.purchaseflow", "ProductDetails feature is not supported.");
            m35974H1();
            if (rVar != null) {
                rVar.mo36035a();
                return;
            }
            return;
        }
        C9721q.m38942b("rbx.purchaseflow", "Attempt querySubsProduct");
        o oVar = this.f33380d;
        if (oVar == o.READY) {
            C9721q.m38942b("rbx.purchaseflow", "querySubsProduct is setup already");
            if (rVar != null) {
                rVar.mo36035a();
                return;
            }
            return;
        }
        if (oVar != o.NONE) {
            C9721q.m38942b("rbx.purchaseflow", "querySubsProduct is pending");
            return;
        }
        List<String> listM35914N0 = m35914N0();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM35914N0.iterator();
        while (it.hasNext()) {
            arrayList.add(C1694f.b.m9363b().m9371b(it.next()).m9372c("subs").m9370a());
        }
        C1694f c1694fM9361a = C1694f.m9357a().m9362b(arrayList).m9361a();
        this.f33380d = o.CONNECTING;
        C9721q.m38942b("rbx.purchaseflow", "Querying SUBS ProductDetails. Count = " + arrayList.size());
        this.f33377a.mo35837c(c1694fM9361a, new h(rVar));
    }

    /* JADX INFO: renamed from: t1 */
    public final void m36023t1() {
        this.f33386j = null;
        this.f33397u = null;
        this.f33387k = null;
        this.f33392p = 0L;
        this.f33399w = null;
        this.f33389m = null;
        this.f33393q = true;
        this.f33394r = null;
        this.f33400x = null;
        this.f33401y = null;
        this.f33402z = null;
        this.f33373A = null;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m36024u1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19715o(this.f33393q);
    }

    /* JADX INFO: renamed from: v0 */
    public String m36025v0(C12462k c12462k) {
        return C8730b.m35834k(c12462k);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m36026v1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19716p(this.f33393q);
    }

    /* JADX INFO: renamed from: w0 */
    public final String m36027w0(C1693e c1693e) {
        List<String> list = this.f33374B;
        if (list != null && !list.isEmpty()) {
            String strM35890h = C8747j0.m35890h(c1693e, this.f33374B);
            if (strM35890h != null) {
                return strM35890h;
            }
            this.f33395s.m19717q("Android-Subscription-Offer-Id-Not-Found");
            if (C1336h.m7066a().mo7089D0()) {
                return null;
            }
        }
        String strM35883a = C8747j0.m35883a(c1693e);
        if (strM35883a != null) {
            return strM35883a;
        }
        this.f33395s.m19717q("Android-Subscription-Offer-No-Base-Plan-Available");
        return null;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m36028w1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19720t();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m36029x0(C12462k c12462k, PurchaseVerificationResponse purchaseVerificationResponse) {
        boolean zM35868m = C8737e0.m35868m(m36025v0(c12462k));
        if (!c12462k.m48024i() || zM35868m) {
            C9721q.m38948h("rbx.purchaseflow", "Acknowledging Purchase");
            m36031y0(c12462k, new m(c12462k, zM35868m, purchaseVerificationResponse));
        } else {
            C9721q.m38948h("rbx.purchaseflow", "Attempted to acknowledge an acknowledged purchase.");
            m36033z0(c12462k, C8736e.b.ALREADY_ACKNOWLEDGED, C8755n0.m36071b(purchaseVerificationResponse));
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m36030x1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19721u();
    }

    /* JADX INFO: renamed from: y0 */
    public final void m36031y0(C12462k c12462k, InterfaceC12432c interfaceC12432c) {
        C9721q.m38948h("rbx.purchaseflow", "Start acknowledging Purchase");
        this.f33377a.mo35838d(C12428b.m47978b().m47982b(c12462k.m48022g()).m47981a(), interfaceC12432c);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m36032y1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19722v();
    }

    /* JADX INFO: renamed from: z0 */
    public final void m36033z0(C12462k c12462k, C8736e.b bVar, RobloxPurchaseInfo robloxPurchaseInfo) {
        C9721q.m38948h("rbx.purchaseflow", "Acknowledged Purchase");
        if (m36002Y0(c12462k)) {
            this.f33383g.remove(C8747j0.m35887e(c12462k));
            m36014k1(m36025v0(c12462k), bVar);
            return;
        }
        String strM36025v0 = m36025v0(c12462k);
        String strM35887e = C8747j0.m35887e(c12462k);
        boolean zM35868m = C8737e0.m35868m(strM36025v0);
        C8731b0 c8731b0 = this.f33385i;
        boolean z10 = c8731b0 != null && c8731b0.m35846c(strM35887e);
        if (zM35868m) {
            if (z10) {
                this.f33395s.m19717q("Play-Points-Not-Show-Confirmation-Screen");
            } else {
                this.f33395s.m19717q("Play-Points-Show-Confirmation-Screen");
                C1693e c1693eM35977J0 = m35977J0(strM36025v0, false);
                NativeGLInterface.nativeOOAPPurchaseFinished(OOAPPurchaseFinishedParams.builder().mo16225g(strM36025v0).mo16223e(strM36025v0).mo16227i(0).mo16221c(c1693eM35977J0.m9335a()).mo16222d(C8747j0.m35885c(c1693eM35977J0)).mo16224f(C8747j0.m35888f(c1693eM35977J0)).mo16220b(C8747j0.m35884b(c1693eM35977J0)).mo16226h(C8755n0.m36070a(robloxPurchaseInfo)).mo16219a());
                C8731b0 c8731b1 = this.f33385i;
                if (c8731b1 != null) {
                    c8731b1.m35844a(strM35887e);
                }
            }
        }
        m35965C0(c12462k);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m36034z1() {
        if (C12588b.m48187a()) {
            return;
        }
        this.f33395s.m19723w();
    }
}
