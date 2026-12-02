package dj;

import android.content.Context;
import androidx.annotation.NonNull;
import backtraceio.library.models.BacktraceAttributeConsts;
import bh.C1250b1;
import bh.C1312u0;
import bh.C1314v;
import bh.C1326z;
import com.roblox.engine.jni.NativeGLInterface;
import p294mi.AsyncTaskC8083r;
import p295mj.C8098m;
import p340ok.C9707d0;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.InterfaceC9705c0;
import p459ti.C11388a;

/* JADX INFO: renamed from: dj.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3861g {

    /* JADX INFO: renamed from: d */
    public static C3861g f16212d;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC9705c0 f16213a;

    /* JADX INFO: renamed from: b */
    public long f16214b;

    /* JADX INFO: renamed from: c */
    public C8098m f16215c;

    public C3861g(@NonNull InterfaceC9705c0 interfaceC9705c0) {
        this.f16213a = interfaceC9705c0;
    }

    /* JADX INFO: renamed from: a */
    public static void m19666a(String str) {
        C1312u0.m6895h(str, "sessionCheck");
    }

    /* JADX INFO: renamed from: b */
    public static C3861g m19667b() {
        C3861g c3861g = f16212d;
        if (c3861g != null) {
            return c3861g;
        }
        synchronized (C3861g.class) {
            try {
                if (f16212d == null) {
                    f16212d = new C3861g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f16212d;
    }

    /* JADX INFO: renamed from: c */
    public static String m19668c(boolean z10) {
        if (C1250b1.m6809q0()) {
            return z10 ? "Quest-ROBLOXPlayer-Session-Inferred-Crash" : "Quest-ROBLOXPlayer-Session-Inferred-Success";
        }
        return z10 ? "Android-ROBLOXPlayer-Session-Inferred-Crash" : "Android-ROBLOXPlayer-Session-Inferred-Success";
    }

    /* JADX INFO: renamed from: d */
    public static String m19669d(String str) {
        String str2;
        String[] strArrSplit = str.split("\\.");
        String str3 = strArrSplit.length >= 2 ? strArrSplit[1] : "Unknown";
        if (C1250b1.m6809q0()) {
            str2 = "Quest-AppStartup-Version-";
        } else if (C9724t.m38976g()) {
            str2 = "Amazon-AppStartup-Version-";
        } else {
            str2 = C9724t.m38979j() ? "Galaxy-AppStartup-Version-" : "Android-AppStartup-Version-";
        }
        return str2 + str3;
    }

    /* JADX INFO: renamed from: e */
    public static String m19670e() {
        if (C1250b1.m6809q0()) {
            return "Quest-AppStartup-Version-Total";
        }
        if (C9724t.m38976g()) {
            return "Amazon-AppStartup-Version-Total";
        }
        return C9724t.m38979j() ? "Galaxy-AppStartup-Version-Total" : "Android-AppStartup-Version-Total";
    }

    /* JADX INFO: renamed from: h */
    public static void m19671h(String str, int i10) {
        new AsyncTaskC8083r(C1250b1.m6820w() + C1250b1.m6818v(str, i10)).m32904c();
    }

    /* JADX INFO: renamed from: A */
    public void m19672A() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Request" : "Android-Payments-Api-V1-Precheck-Request");
    }

    /* JADX INFO: renamed from: B */
    public void m19673B() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-200" : "Android-Payments-Api-V1-Precheck-Response-200");
    }

    /* JADX INFO: renamed from: C */
    public void m19674C() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-400" : "Android-Payments-Api-V1-Precheck-Response-400");
    }

    /* JADX INFO: renamed from: D */
    public void m19675D() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-401" : "Android-Payments-Api-V1-Precheck-Response-401");
    }

    /* JADX INFO: renamed from: E */
    public void m19676E() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-403" : "Android-Payments-Api-V1-Precheck-Response-403");
    }

    /* JADX INFO: renamed from: F */
    public void m19677F() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-404" : "Android-Payments-Api-V1-Precheck-Response-404");
    }

    /* JADX INFO: renamed from: G */
    public void m19678G() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-429" : "Android-Payments-Api-V1-Precheck-Response-429");
    }

    /* JADX INFO: renamed from: H */
    public void m19679H() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-500" : "Android-Payments-Api-V1-Precheck-Response-500");
    }

    /* JADX INFO: renamed from: I */
    public void m19680I() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-503" : "Android-Payments-Api-V1-Precheck-Response-503");
    }

    /* JADX INFO: renamed from: J */
    public void m19681J() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-Unknown" : "Android-Payments-Api-V1-Precheck-Response-Unknown");
    }

    /* JADX INFO: renamed from: K */
    public void m19682K() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Request" : "Android-Payments-Api-V1-Verify-Request");
    }

    /* JADX INFO: renamed from: L */
    public void m19683L() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Response-200" : "Android-Payments-Api-V1-Verify-Response-200");
    }

    /* JADX INFO: renamed from: M */
    public void m19684M() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Response-400" : "Android-Payments-Api-V1-Verify-Response-400");
    }

    /* JADX INFO: renamed from: N */
    public void m19685N() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Response-401" : "Android-Payments-Api-V1-Verify-Response-401");
    }

    /* JADX INFO: renamed from: O */
    public void m19686O() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Response-500" : "Android-Payments-Api-V1-Verify-Response-500");
    }

    /* JADX INFO: renamed from: P */
    public void m19687P() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Verify-Response-Unknown" : "Android-Payments-Api-V1-Verify-Response-Unknown");
    }

    /* JADX INFO: renamed from: Q */
    public void m19688Q(boolean z10) {
        m19717q(z10 ? "Android-Payments-PaymentsProtocolUseQueryPurchases-Subs" : "Android-Payments-PaymentsProtocolUseQueryPurchases-InApp");
    }

    /* JADX INFO: renamed from: R */
    public void m19689R() {
        m19717q("Android-Payments-Pending-Purchase");
    }

    /* JADX INFO: renamed from: S */
    public void m19690S(boolean z10, boolean z11) {
        String str;
        if (z10) {
            str = z11 ? "Amazon-Payments-PrecheckBalanceError-InApp" : "Android-Payments-PrecheckBalanceError-InApp";
        } else {
            str = z11 ? "Amazon-Payments-PrecheckBalanceError-InGame" : "Android-Payments-PrecheckBalanceError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: T */
    public void m19691T(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PrecheckError-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PrecheckError-InApp" : "Android-Payments-PrecheckError-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PrecheckError-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PrecheckError-InGame" : "Android-Payments-PrecheckError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: U */
    public void m19692U(boolean z10, boolean z11) {
        String str;
        if (z10) {
            str = z11 ? "Amazon-Payments-PrecheckProductDetailsNotSupported-InApp" : "Android-Payments-PrecheckProductDetailsNotSupported-InApp";
        } else {
            str = z11 ? "Amazon-Payments-PrecheckProductDetailsNotSupported-InGame" : "Android-Payments-PrecheckProductDetailsNotSupported-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: V */
    public void m19693V(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PrecheckRetry-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PrecheckRetry-InApp" : "Android-Payments-PrecheckRetry-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PrecheckRetry-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PrecheckRetry-InGame" : "Android-Payments-PrecheckRetry-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: W */
    public void m19694W(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PrecheckUnknownError-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PrecheckUnknownError-InApp" : "Android-Payments-PrecheckUnknownError-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PrecheckUnknownError-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkYWay-Payments-PrecheckUnknownError-InGame" : "Android-Payments-PrecheckUnknownError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: X */
    public void m19695X(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PurchaseAlreadyAcknowledged-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseAlreadyAcknowledged-InApp" : "Android-Payments-PurchaseAlreadyAcknowledged-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PurchaseAlreadyAcknowledged-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseAlreadyAcknowledged-InGame" : "Android-Payments-PurchaseAlreadyAcknowledged-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: Y */
    public void m19696Y(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PurchaseCancelled-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseCancelled-InApp" : "Android-Payments-PurchaseCancelled-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PurchaseCancelled-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseCancelled-InGame" : "Android-Payments-PurchaseCancelled-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: Z */
    public void m19697Z(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PurchaseFailed-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseFailed-InApp" : "Android-Payments-PurchaseFailed-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PurchaseFailed-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseFailed-InGame" : "Android-Payments-PurchaseFailed-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: a0 */
    public void m19698a0(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PurchaseFlooded-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseFlooded-InApp" : "Android-Payments-PurchaseFlooded-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PurchaseFlooded-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseFlooded-InGame" : "Android-Payments-PurchaseFlooded-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: b0 */
    public void m19699b0(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-PurchaseSuccess-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseSuccess-InApp" : "Android-Payments-PurchaseSuccess-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-PurchaseSuccess-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-PurchaseSuccess-InGame" : "Android-Payments-PurchaseSuccess-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: c0 */
    public void m19700c0() {
        m19717q("Android-Payments-Unacknowledged-Purchase-Failure");
    }

    /* JADX INFO: renamed from: d0 */
    public void m19701d0() {
        m19717q("Android-Payments-Unknown-State-Purchase");
    }

    /* JADX INFO: renamed from: e0 */
    public void m19702e0(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-VerificationEmptyError-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationEmptyError-InApp" : "Android-Payments-VerificationEmptyError-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-VerificationEmptyError-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationEmptyError-InGame" : "Android-Payments-VerificationEmptyError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: f */
    public void m19703f() {
        if (C9724t.m38976g()) {
            m19717q("Mobile-DownloadCount-Amazon");
        } else if (C9724t.m38979j()) {
            m19717q("Mobile-DownloadCount-Galaxy");
        } else {
            m19717q("Mobile-DownloadCount-Android");
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m19704f0(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-VerificationError-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationError-InApp" : "Android-Payments-VerificationError-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-VerificationError-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationError-InGame" : "Android-Payments-VerificationError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: g */
    public void m19705g() {
        m19717q(m19670e());
        m19717q(m19669d(C1250b1.m6785e1()));
    }

    /* JADX INFO: renamed from: g0 */
    public void m19706g0(boolean z10, boolean z11) {
        String str;
        if (z10) {
            if (z11) {
                str = "Amazon-Payments-VerificationUnknownError-InApp";
            } else {
                str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationUnknownError-InApp" : "Android-Payments-VerificationUnknownError-InApp";
            }
        } else if (z11) {
            str = "Amazon-Payments-VerificationUnknownError-InGame";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-VerificationUnknownError-InGame" : "Android-Payments-VerificationUnknownError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: h0 */
    public void m19707h0(C8098m c8098m) {
        this.f16215c = c8098m;
    }

    /* JADX INFO: renamed from: i */
    public void m19708i(boolean z10) {
        new C11388a("Android-RobloxPlayer-SessionReport-Inferred").m44502d("Session", z10 ? BacktraceAttributeConsts.CrashAttributeType : "Success").m44505g();
        m19717q(m19668c(z10));
    }

    /* JADX INFO: renamed from: i0 */
    public void m19709i0() {
        long jMo38908b = this.f16213a.mo38908b();
        long j10 = this.f16214b;
        long j11 = jMo38908b - j10;
        if (j10 == 0 || j11 >= 3600000) {
            m19705g();
            this.f16214b = jMo38908b;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m19710j(Context context) {
        if (context != null) {
            C1326z.m6945h().m6949d().mo15284c(context);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m19711k(Context context, long j10) {
        if (context != null) {
            C1326z.m6945h().m6949d().mo15288e(context, j10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m19712l(String str) {
        C9721q.m38948h("rbx.purchaseflow", str);
        C8098m c8098m = this.f16215c;
        if (c8098m != null) {
            c8098m.f30291d++;
            new C11388a("Android-PurchaseFlow").m44509m(true).m44502d("Username", this.f16215c.f30288a).m44503e("InAppPurchase", this.f16215c.f30290c).m44502d("ProductId", this.f16215c.f30289b).m44502d(BacktraceAttributeConsts.MessageAttributeType, this.f16215c.f30291d + "- " + str).m44504f("Rooted", Boolean.valueOf(C1314v.m6917g().m6921h())).m44505g();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m19713m(String str, String str2, String str3, long j10) {
        C1326z.m6945h().m6949d().mo15290f(str, str2, str3, j10, C9724t.m38976g());
    }

    /* JADX INFO: renamed from: n */
    public void m19714n(boolean z10) {
        m19717q(z10 ? "Android-Payments-AcknowledgeCompleteError-InApp" : "Android-Payments-AcknowledgeCompleteError-InGame");
    }

    /* JADX INFO: renamed from: o */
    public void m19715o(boolean z10) {
        m19717q(z10 ? "Android-Payments-AcknowledgeError-InApp" : "Android-Payments-AcknowledgeError-InGame");
    }

    /* JADX INFO: renamed from: p */
    public void m19716p(boolean z10) {
        String str;
        if (z10) {
            str = C9724t.m38979j() ? "MilkyWay-Payments-ConsumeError-InApp" : "Android-Payments-ConsumeError-InApp";
        } else {
            str = C9724t.m38979j() ? "MilkyWay-Payments-ConsumeError-InGame" : "Android-Payments-ConsumeError-InGame";
        }
        m19717q(str);
    }

    /* JADX INFO: renamed from: q */
    public void m19717q(String str) {
        m19671h(str, 1);
    }

    /* JADX INFO: renamed from: r */
    public void m19718r(String str, long j10) {
        new AsyncTaskC8083r(C1250b1.m6824y() + C1250b1.m6822x(str, j10)).m32904c();
        m19719s(str, j10);
    }

    /* JADX INFO: renamed from: s */
    public void m19719s(String str, long j10) {
        NativeGLInterface.nativeReportToDiagByCountryCode("Mobile", str, j10);
    }

    /* JADX INFO: renamed from: t */
    public void m19720t() {
        m19717q("Android-Payments-Incorrect-User-Purchase");
    }

    /* JADX INFO: renamed from: u */
    public void m19721u() {
        m19717q("Android-Payments-Incorrect-User-Purchase-Userid-Invalid");
    }

    /* JADX INFO: renamed from: v */
    public void m19722v() {
        m19717q("Android-Payments-Incorrect-User-Purchase-Userid-Mismatch");
    }

    /* JADX INFO: renamed from: w */
    public void m19723w() {
        m19717q("Android-Payments-Incorrect-User-Purchase-Username-Mismatch");
    }

    /* JADX INFO: renamed from: x */
    public void m19724x() {
        m19717q("Android-Payments-Incorrect-User-Purchase-Username-Null");
    }

    /* JADX INFO: renamed from: y */
    public void m19725y(boolean z10) {
        m19717q(z10 ? "Android-Payments-NotifyPurchaseFinishedInvalidUserIdError-InApp" : "Android-Payments-NotifyPurchaseFinishedInvalidUserIdError-InGame");
    }

    /* JADX INFO: renamed from: z */
    public void m19726z() {
        m19717q(C9724t.m38979j() ? "MilkyWay-Payments-Api-V1-Precheck-Response-Payload-Parse-Error" : "Android-Payments-Api-V1-Precheck-Response-Payload-Parse-Error");
    }

    public C3861g() {
        this(new C9707d0());
    }
}
