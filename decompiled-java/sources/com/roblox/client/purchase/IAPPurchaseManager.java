package com.roblox.client.purchase;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import bh.C1326z;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.engine.jni.autovalue.PreparePaymentParams;
import com.roblox.engine.jni.autovalue.ProcessPaymentParams;
import dj.C3861g;
import java.util.HashMap;
import p105ei.InterfaceC4315s0;
import p295mj.AbstractC8101p;
import p295mj.C8097l;
import p295mj.InterfaceC8086a;
import p295mj.InterfaceC8095j;
import p295mj.InterfaceC8100o;
import p310nj.C8729a0;
import p310nj.C8752m;
import p311nk.C8770c;
import p340ok.C9721q;
import p340ok.C9724t;
import p365pj.ValidatePurchaseResponsePayload;
import p389qj.C10279a;
import p389qj.C10280b;
import pk.C10059b;
import pk.C10060c;

/* JADX INFO: loaded from: classes2.dex */
public class IAPPurchaseManager {

    /* JADX INFO: renamed from: h */
    public static InterfaceC8086a f11926h = null;

    /* JADX INFO: renamed from: i */
    public static boolean f11927i = false;

    /* JADX INFO: renamed from: j */
    public static ProgressDialog f11928j = null;

    /* JADX INFO: renamed from: k */
    public static Activity f11929k = null;

    /* JADX INFO: renamed from: l */
    public static String f11930l = "buyRobuxPage";

    /* JADX INFO: renamed from: m */
    public static String f11931m = "buyUpsell";

    /* JADX INFO: renamed from: n */
    public static String f11932n = "buyDevSub";

    /* JADX INFO: renamed from: c */
    public final boolean f11935c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8086a f11936d;

    /* JADX INFO: renamed from: e */
    public Handler f11937e;

    /* JADX INFO: renamed from: a */
    public long f11933a = 0;

    /* JADX INFO: renamed from: b */
    public String f11934b = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f */
    public InterfaceC4315s0 f11938f = new C2996f();

    /* JADX INFO: renamed from: g */
    public InterfaceC4315s0 f11939g = new C2996f();

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$a */
    public class RunnableC2991a implements Runnable {
        public RunnableC2991a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.m15745r(C1303r0.f5372A1);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$b */
    public class RunnableC2992b implements Runnable {
        public RunnableC2992b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.m15745r(C1303r0.f5372A1);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$c */
    public class RunnableC2993c implements Runnable {
        public RunnableC2993c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.m15745r(C1303r0.f5375B1);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$d */
    public class RunnableC2994d implements Runnable {
        public RunnableC2994d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.m15745r(C1303r0.f5372A1);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$e */
    public class RunnableC2995e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC8101p f11944a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CharSequence f11945b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Activity f11946c;

        public RunnableC2995e(AbstractC8101p abstractC8101p, CharSequence charSequence, Activity activity) {
            this.f11944a = abstractC8101p;
            this.f11945b = charSequence;
            this.f11946c = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11944a.mo32937f()) {
                IAPPurchaseManager.m15730t(this.f11945b, this.f11946c);
                return;
            }
            if (IAPPurchaseManager.f11927i) {
                IAPPurchaseManager.f11926h.mo6935V(this.f11945b.toString());
                return;
            }
            if (!C1336h.m7066a().mo7331l1()) {
                IAPPurchaseManager.f11926h.mo15558q0().m15331V(this.f11945b.toString());
                return;
            }
            AbstractActivityC2942b abstractActivityC2942bMo15558q0 = IAPPurchaseManager.f11926h.mo15558q0();
            if (abstractActivityC2942bMo15558q0 instanceof AbstractActivityC2931a) {
                ((AbstractActivityC2931a) abstractActivityC2942bMo15558q0).m15331V(this.f11945b.toString());
            } else {
                C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolPurchaseFinished stored_mActivityInterface.getRobloxActivity() is null.");
                C3861g.m19667b().m19717q("Payments-Protocol-Purchase-Finished-Null-Activity");
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$f */
    public class C2996f implements InterfaceC4315s0 {

        /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$f$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC8101p f11948a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CharSequence f11949b;

            public a(AbstractC8101p abstractC8101p, CharSequence charSequence) {
                this.f11948a = abstractC8101p;
                this.f11949b = charSequence;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11948a.mo32937f()) {
                    IAPPurchaseManager.this.m15746s(this.f11949b);
                } else {
                    IAPPurchaseManager.this.m15744q(this.f11949b.toString());
                }
            }
        }

        public C2996f() {
        }

        @Override // p105ei.InterfaceC4315s0
        /* JADX INFO: renamed from: a */
        public void mo15752a(boolean z10, long j10, String str, String str2) {
            IAPPurchaseManager.this.m15749x(z10, j10, str, str2);
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            Activity activityMo15538e0 = IAPPurchaseManager.this.f11935c ? IAPPurchaseManager.this.f11936d.mo15538e0() : IAPPurchaseManager.this.f11936d.mo15558q0();
            if (activityMo15538e0 == null) {
                return;
            }
            IAPPurchaseManager.this.m15736E(new a(abstractC8101p, abstractC8101p.mo32936d() ? IAPPurchaseManager.this.m15747v(C1303r0.f5378C1) : abstractC8101p.mo32935c(activityMo15538e0)));
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.purchase.IAPPurchaseManager$g */
    public class C2997g implements InterfaceC8100o {

        /* JADX INFO: renamed from: a */
        public final long f11951a;

        /* JADX INFO: renamed from: b */
        public final String f11952b;

        /* JADX INFO: renamed from: c */
        public final String f11953c;

        public C2997g(long j10, String str, String str2) {
            this.f11951a = j10;
            this.f11952b = str;
            this.f11953c = str2;
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(final AbstractC8101p abstractC8101p) {
            String strMo32913b;
            if (!(abstractC8101p instanceof InterfaceC8095j) || (strMo32913b = ((InterfaceC8095j) abstractC8101p).mo32913b()) == null) {
                strMo32913b = BuildConfig.FLAVOR;
            }
            String str = strMo32913b;
            if (IAPPurchaseManager.f11930l.equals(this.f11953c)) {
                final Activity activityMo15538e0 = IAPPurchaseManager.this.f11935c ? IAPPurchaseManager.this.f11936d.mo15538e0() : IAPPurchaseManager.this.f11936d.mo15558q0();
                if (activityMo15538e0 != null) {
                    IAPPurchaseManager.this.m15736E(new Runnable() { // from class: mj.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f30284a.m15754g(activityMo15538e0, abstractC8101p);
                        }
                    });
                }
            } else {
                IAPPurchaseManager.this.f11938f.mo7036e(abstractC8101p);
            }
            IAPPurchaseManager.this.m15749x(abstractC8101p.mo32936d(), this.f11951a, this.f11952b, str);
        }

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ void m15754g(Activity activity, AbstractC8101p abstractC8101p) {
            C8097l.m32929c(activity, abstractC8101p, this.f11952b);
        }
    }

    public IAPPurchaseManager(InterfaceC8086a interfaceC8086a, boolean z10) {
        this.f11936d = interfaceC8086a;
        this.f11935c = z10;
        f11926h = interfaceC8086a;
        f11927i = z10;
        this.f11937e = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: M */
    public static void m15713M(Context context, boolean z10) {
        if (!C9724t.m38977h()) {
            if (C9724t.m38979j()) {
                String strM36087k = C8770c.m36077c().m36087k();
                long jM36086j = C8770c.m36077c().m36086j();
                C9721q.m38948h("rbx.purchaseflow", "tryGrantPendingPurchases: username = " + strM36087k + ", userId = " + jM36086j);
                if (TextUtils.isEmpty(strM36087k)) {
                    return;
                }
                if (C1336h.m7066a().mo7136J5()) {
                    C10280b.m41188a(context);
                    throw null;
                }
                if (jM36086j > 0) {
                    C10279a.m41187a(context);
                    throw null;
                }
                C10279a.m41187a(context);
                throw null;
            }
            return;
        }
        String strM36087k2 = C8770c.m36077c().m36087k();
        long jM36086j2 = C8770c.m36077c().m36086j();
        if (TextUtils.isEmpty(strM36087k2)) {
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "tryGrantPendingPurchases: username = " + strM36087k2 + ", userId = " + jM36086j2);
        if (C1336h.m7066a().mo7139K1()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: tryGrantPendingPurchases");
            if (jM36086j2 > 0) {
                C8729a0.m35777R(context).m35796K(jM36086j2, z10);
                return;
            } else {
                C8729a0.m35777R(context).m35797L(z10);
                return;
            }
        }
        if (C1336h.m7066a().mo7382s3() && C1336h.m7066a().mo7364q()) {
            C8752m.m35902F0(context).m36016m1(jM36086j2, strM36087k2, z10);
        } else if (jM36086j2 > 0) {
            C8752m.m35902F0(context).m35961A0(jM36086j2, strM36087k2, z10);
        } else {
            C8752m.m35902F0(context).m35963B0(strM36087k2, z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m15717d(boolean z10) {
        Activity activity = f11929k;
        if (activity == null || activity.isFinishing() || f11929k.isDestroyed()) {
            return;
        }
        if (f11928j == null) {
            Activity activity2 = f11929k;
            f11928j = m15731u(activity2, null, activity2.getString(C1303r0.f5415P));
        }
        if (z10) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay show.");
            f11928j.show();
        } else {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay hide.");
            f11928j.dismiss();
        }
    }

    @Keep
    public static String getPlatformPaymentMethod() {
        if (C9724t.m38977h()) {
            return "GooglePlayStore";
        }
        return (C9724t.m38979j() && C1336h.m7066a().mo7136J5()) ? "MilkyWayStore" : BuildConfig.FLAVOR;
    }

    @Keep
    public static String getPlatformPaymentProviderType() {
        if (C9724t.m38977h()) {
            return "GooglePlayStore";
        }
        return (C9724t.m38979j() && C1336h.m7066a().mo7136J5()) ? "MilkyWayStore" : BuildConfig.FLAVOR;
    }

    @Keep
    public static boolean invokeStore(String str, String str2) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: invokeStore attempt.");
        if (C9724t.m38977h()) {
            Activity activityMo15538e0 = f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0();
            C8752m.m35902F0(activityMo15538e0).mo32914a(str, C8770c.m36077c().m36086j(), C8770c.m36077c().m36087k(), str2, activityMo15538e0);
            return false;
        }
        if (!C9724t.m38979j()) {
            return false;
        }
        C10280b.m41188a(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0());
        C8770c.m36077c().m36086j();
        C8770c.m36077c().m36087k();
        throw null;
    }

    @Keep
    public static void invokeStoreV2(String str, long j10, String str2) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: invokeStoreV2 attempt:" + str + ", " + j10 + ", " + str2);
        if (C9724t.m38977h()) {
            Activity activityMo15538e0 = f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0();
            C8729a0.m35777R(activityMo15538e0).m35801Q(activityMo15538e0, new ValidatePurchaseResponsePayload(Long.valueOf(j10), str2, null), null, null);
        }
    }

    public static native void nativeBeginPaymentsProtocolPurchase(String str);

    public static native HashMap<String, String> nativeBeginPaymentsProtocolPurchaseV2(PreparePaymentParams preparePaymentParams);

    public static native void nativeFinishPaymentsProtocolPurchase(String str, int i10, String str2);

    public static native void nativeFinishPaymentsProtocolPurchaseV2(ProcessPaymentParams processPaymentParams);

    public static native void nativeInvokeStore(String str, long j10, String str2);

    public static native void nativePerformSubscriptionPurchase(String str, String str2, String str3, String str4);

    public static native void nativeSetMetricsPurchaseType(String str);

    public static native void nativeSetPaymentSessionId(String str);

    public static native void nativeSetPaymentsProtocolIsInApp(boolean z10);

    public static native void nativeSetProviderCurrencyCode(String str);

    public static native void nativeSetPurchaseTokenAndPackageNamePaymentsProtocol(String str, String str2);

    public static native void nativeSetUserId(long j10);

    @Keep
    public static boolean paymentsProtocolConcludeTransaction(String str, long j10, long j11) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolConcludeTransaction attempt.");
        if (C9724t.m38977h()) {
            C8752m.m35902F0(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0()).mo32921h(str, j10, C8770c.m36077c().m36086j());
            return true;
        }
        if (!C9724t.m38979j()) {
            return false;
        }
        C10280b.m41188a(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0());
        C8770c.m36077c().m36086j();
        throw null;
    }

    @Keep
    public static void paymentsProtocolHandlePreparePaymentErrorCode(int i10) {
        if (C1336h.m7066a().mo7154M2()) {
            if (C9724t.m38977h()) {
                C8752m.m35902F0(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0()).mo32927n(i10);
            } else if (C9724t.m38979j()) {
                C10280b.m41188a(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0());
                throw null;
            }
        }
    }

    @Keep
    public static void paymentsProtocolProcessPaymentCallback(long[] jArr, int i10, String str, String str2) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: paymentsProtocolProcessPaymentCallback attempt.");
        if (C9724t.m38977h()) {
            C8729a0.m35777R(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0()).m35821q0(jArr, i10, str, str2);
        }
    }

    @Keep
    public static void paymentsProtocolPurchaseFinished(AbstractC8101p abstractC8101p) {
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolPurchaseFinished attempt.");
        Activity activityMo15538e0 = f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0();
        if (activityMo15538e0 == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC2995e(abstractC8101p, abstractC8101p.mo32935c(activityMo15538e0), activityMo15538e0));
    }

    @Keep
    public static void paymentsProtocolSetProgressBarDisplay(final boolean z10) {
        if (C1336h.m7066a().mo7356o5()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay attempt.");
            if (z10 || f11929k != null) {
                if (f11929k == null) {
                    C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: initializing mPaymentsProtocolActivity");
                    f11929k = f11926h.mo15558q0();
                }
                Activity activity = f11929k;
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: mj.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            IAPPurchaseManager.m15717d(z10);
                        }
                    });
                }
            }
        }
    }

    @Keep
    public static boolean setCheckoutSessionId(String str) {
        if (C9724t.m38977h()) {
            return C8752m.m35902F0(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0()).mo32926m(str);
        }
        if (!C9724t.m38979j() || !C1336h.m7066a().mo7136J5()) {
            return false;
        }
        C10280b.m41188a(f11927i ? f11926h.mo15538e0() : f11926h.mo15558q0());
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public static void m15730t(CharSequence charSequence, Activity activity) {
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = new DialogInterfaceC0220a.a(activity).m784a();
        TextView textView = new TextView(activity);
        String string = activity.getString(C1303r0.f5429W);
        int iIndexOf = charSequence.toString().indexOf(string);
        C10059b.m40153b(textView, charSequence.toString(), new C10060c(activity, null, string, iIndexOf, iIndexOf + string.length()));
        textView.setTextSize(20.0f);
        textView.setEllipsize(null);
        dialogInterfaceC0220aM784a.m783w(textView, 150, 100, 150, 100);
        dialogInterfaceC0220aM784a.setCanceledOnTouchOutside(true);
        try {
            dialogInterfaceC0220aM784a.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* JADX INFO: renamed from: u */
    public static ProgressDialog m15731u(Context context, String str, String str2) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle(str);
        progressDialog.setMessage(str2);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(true);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setOnCancelListener(null);
        return progressDialog;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m15732A() {
        m15745r(C1303r0.f5387F1);
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m15733B() {
        m15745r(C1303r0.f5372A1);
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m15734C() {
        m15745r(C1303r0.f5387F1);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m15735D() {
        m15745r(C1303r0.f5372A1);
    }

    /* JADX INFO: renamed from: E */
    public void m15736E(Runnable runnable) {
        this.f11937e.post(runnable);
    }

    /* JADX INFO: renamed from: F */
    public void m15737F(long j10, String str) {
        m15741J(j10, str, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: G */
    public void m15738G(long j10, String str, String str2) {
        m15742K(j10, str, str2, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: H */
    public void m15739H(long j10, String str, NativePurchaseContext nativePurchaseContext) {
        String strPaymentSessionId = nativePurchaseContext.paymentSessionId();
        if (strPaymentSessionId == null) {
            strPaymentSessionId = BuildConfig.FLAVOR;
        }
        m15743L(j10, str, strPaymentSessionId, nativePurchaseContext.purchaseType(), nativePurchaseContext.isInApp());
    }

    /* JADX INFO: renamed from: I */
    public void m15740I(long j10, String str, String str2) {
        C9721q.m38948h("rbx.purchaseflow", "promptNativePurchaseWithPayload: userId = " + j10 + ", roblox-native-productId = " + str);
        this.f11933a = j10;
        if (C9724t.m38980k()) {
            C9721q.m38945e("rbx.purchaseflow", "Luobu purchasing not enabled");
            m15748w(false, j10, str);
            return;
        }
        Activity activityMo15538e0 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
        if (C9724t.m38979j()) {
            if (!C1336h.m7066a().mo7136J5()) {
                C10279a.m41187a(activityMo15538e0);
                throw null;
            }
            m15736E(new RunnableC2993c());
            m15748w(false, j10, str);
            return;
        }
        if (C1336h.m7066a().mo7139K1()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchaseWithPayload.");
            if (C8729a0.m35777R(activityMo15538e0).mo32917d(j10, str, str2, activityMo15538e0, true, this.f11938f)) {
                return;
            }
            m15736E(new Runnable() { // from class: mj.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30282a.m15750y();
                }
            });
            m15748w(false, j10, str);
            return;
        }
        if (!C1336h.m7066a().mo7382s3()) {
            if (C8752m.m35902F0(activityMo15538e0).mo32917d(j10, str, str2, activityMo15538e0, true, this.f11938f)) {
                return;
            }
            m15736E(new RunnableC2994d());
            m15748w(false, j10, str);
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: promptNativePurchaseWithPayload.");
        nativeSetMetricsPurchaseType(f11932n);
        C8752m c8752mM35902F0 = C8752m.m35902F0(activityMo15538e0);
        c8752mM35902F0.mo32924k(false);
        if (C1336h.m7066a().mo7213V()) {
            c8752mM35902F0.mo32923j(this.f11938f);
        }
        nativeSetPaymentsProtocolIsInApp(false);
        nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        nativeSetUserId(j10);
        c8752mM35902F0.mo32920g(str, j10, C8770c.m36077c().m36087k(), activityMo15538e0, str2);
    }

    /* JADX INFO: renamed from: J */
    public void m15741J(long j10, String str, String str2) {
        m15743L(j10, str, str2, f11931m, false);
    }

    /* JADX INFO: renamed from: K */
    public void m15742K(long j10, String str, String str2, String str3) {
        C9721q.m38948h("rbx.purchaseflow", "promptNativePurchase: player = " + j10 + ", productId = " + str);
        this.f11933a = j10;
        this.f11934b = str;
        if (C9724t.m38980k()) {
            Activity activityMo15538e0 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
            if (activityMo15538e0 == null || activityMo15538e0.isFinishing()) {
                return;
            }
            C1326z.m6945h().m6954j(activityMo15538e0).m38890b(activityMo15538e0, str, j10, this.f11938f);
            return;
        }
        if (C9724t.m38979j()) {
            Activity activityMo15538e1 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
            if (!C1336h.m7066a().mo7136J5()) {
                C10279a.m41187a(activityMo15538e1);
                throw null;
            }
            nativeSetMetricsPurchaseType(f11931m);
            C10280b.m41188a(activityMo15538e1);
            throw null;
        }
        Activity activityMo15538e2 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
        if (C1336h.m7066a().mo7139K1()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchase.");
            if (C8729a0.m35777R(activityMo15538e2).mo32915b(str2, str, activityMo15538e2, j10, this.f11938f)) {
                return;
            }
            m15736E(new Runnable() { // from class: mj.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30283a.m15751z();
                }
            });
            m15748w(false, j10, str);
            return;
        }
        if (!C1336h.m7066a().mo7382s3()) {
            if (C8752m.m35902F0(activityMo15538e2).mo32915b(str2, str, activityMo15538e2, j10, this.f11938f)) {
                return;
            }
            m15736E(new RunnableC2991a());
            m15748w(false, j10, str);
            return;
        }
        nativeSetMetricsPurchaseType(f11931m);
        C8752m c8752mM35902F0 = C8752m.m35902F0(activityMo15538e2);
        c8752mM35902F0.mo32922i(null);
        c8752mM35902F0.mo32924k(false);
        if (C1336h.m7066a().mo7213V()) {
            c8752mM35902F0.mo32923j(this.f11938f);
        }
        nativeSetPaymentsProtocolIsInApp(false);
        if (C1336h.m7066a().mo7167O1()) {
            nativeSetPaymentSessionId(str3);
        } else {
            nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        }
        nativeSetProviderCurrencyCode(c8752mM35902F0.mo32918e(str));
        nativeBeginPaymentsProtocolPurchase(str);
    }

    /* JADX INFO: renamed from: L */
    public final void m15743L(long j10, String str, String str2, String str3, boolean z10) {
        C9721q.m38948h("rbx.purchaseflow", "promptNativePurchase: userId = " + j10 + ", productId = " + str);
        this.f11933a = j10;
        this.f11934b = str;
        if (C9724t.m38980k()) {
            Activity activityMo15538e0 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
            if (activityMo15538e0 == null || activityMo15538e0.isFinishing()) {
                return;
            }
            if (C1336h.m7066a().mo7086C4() && z10) {
                C1326z.m6945h().m6954j(activityMo15538e0).m38889a(activityMo15538e0, str, new C2997g(j10, str, str3));
                return;
            } else {
                C1326z.m6945h().m6954j(activityMo15538e0).m38890b(activityMo15538e0, str, j10, this.f11938f);
                return;
            }
        }
        if (C9724t.m38979j()) {
            Activity activityMo15538e1 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
            if (C1336h.m7066a().mo7136J5()) {
                nativeSetMetricsPurchaseType(f11931m);
                C10280b.m41188a(activityMo15538e1);
                throw null;
            }
            C10279a.m41187a(activityMo15538e1);
            if (!C1336h.m7066a().mo7086C4() || !z10) {
                Long.toString(j10);
                throw null;
            }
            m15736E(new Runnable() { // from class: mj.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30278a.m15732A();
                }
            });
            m15748w(false, j10, str);
            return;
        }
        Activity activityMo15538e2 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
        if (C1336h.m7066a().mo7139K1()) {
            C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchase.");
            if (C8729a0.m35777R(activityMo15538e2).mo32915b(Long.toString(j10), str, activityMo15538e2, j10, this.f11938f)) {
                return;
            }
            m15736E(new Runnable() { // from class: mj.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30279a.m15733B();
                }
            });
            m15748w(false, j10, str);
            return;
        }
        if (!C1336h.m7066a().mo7382s3()) {
            C8752m c8752mM35902F0 = C8752m.m35902F0(activityMo15538e2);
            if (!C1336h.m7066a().mo7086C4() || !z10) {
                if (c8752mM35902F0.mo32915b(Long.toString(j10), str, activityMo15538e2, j10, this.f11938f)) {
                    return;
                }
                m15736E(new RunnableC2992b());
                m15748w(false, j10, str);
                return;
            }
            if (c8752mM35902F0 == null) {
                m15736E(new Runnable() { // from class: mj.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f30280a.m15734C();
                    }
                });
                m15748w(false, j10, str);
                return;
            } else {
                if (c8752mM35902F0.mo32925l(C8770c.m36077c().m36087k(), str, activityMo15538e2, new C2997g(j10, str, str3), false, str2)) {
                    return;
                }
                m15736E(new Runnable() { // from class: mj.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f30281a.m15735D();
                    }
                });
                m15748w(false, j10, str);
                return;
            }
        }
        if (C1336h.m7066a().mo7086C4()) {
            nativeSetMetricsPurchaseType(str3);
        } else {
            nativeSetMetricsPurchaseType(f11931m);
        }
        C8752m c8752mM35902F1 = C8752m.m35902F0(activityMo15538e2);
        c8752mM35902F1.mo32922i(null);
        if (C1336h.m7066a().mo7086C4()) {
            c8752mM35902F1.mo32924k(z10);
        } else {
            c8752mM35902F1.mo32924k(false);
        }
        if (C1336h.m7066a().mo7213V()) {
            c8752mM35902F1.mo32923j(this.f11938f);
        }
        if (C1336h.m7066a().mo7086C4()) {
            nativeSetPaymentsProtocolIsInApp(z10);
        } else {
            nativeSetPaymentsProtocolIsInApp(false);
        }
        if (C1336h.m7066a().mo7167O1()) {
            nativeSetPaymentSessionId(str2);
        } else {
            nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        }
        nativeSetProviderCurrencyCode(c8752mM35902F1.mo32918e(str));
        nativeBeginPaymentsProtocolPurchase(str);
    }

    /* JADX INFO: renamed from: q */
    public final void m15744q(String str) {
        if (this.f11935c) {
            this.f11936d.mo6935V(str);
        } else {
            this.f11936d.mo15558q0().m15331V(str);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m15745r(int i10) {
        if (this.f11935c) {
            this.f11936d.mo6934T(i10);
        } else {
            this.f11936d.mo15558q0().m15330T(i10);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m15746s(CharSequence charSequence) {
        Activity activityMo15538e0 = this.f11935c ? this.f11936d.mo15538e0() : this.f11936d.mo15558q0();
        if (activityMo15538e0 == null) {
            return;
        }
        m15730t(charSequence, activityMo15538e0);
    }

    /* JADX INFO: renamed from: v */
    public String m15747v(int i10) {
        return this.f11935c ? this.f11936d.mo15538e0().getString(i10) : this.f11936d.mo15558q0().getString(i10);
    }

    /* JADX INFO: renamed from: w */
    public final void m15748w(boolean z10, long j10, String str) {
        m15749x(z10, j10, str, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: x */
    public final void m15749x(boolean z10, long j10, String str, String str2) {
        C9721q.m38948h("rbx.purchaseflow", "In-App purchase finished: success = " + z10 + ", player=" + j10 + ", productId=" + str + ", checkoutSessionId=" + str2);
        if (this.f11933a == 0) {
            C9721q.m38948h("rbx.purchaseflow", "AppShellFragment.inAppPurchaseFinished: userId == 0.");
            return;
        }
        C9721q.m38948h("rbx.purchaseflow", "Native call. Success=" + z10 + ", player=" + j10 + ", productId=" + str + ", checkoutSessionId" + str2);
        if (C1336h.m7066a().mo7401v1()) {
            if (str2 == null) {
                str2 = BuildConfig.FLAVOR;
            }
            NativeGLInterface.nativeInGamePurchaseFinishedV2(z10, j10, str, str2);
        } else {
            NativeGLInterface.nativeInGamePurchaseFinished(z10, j10, str);
        }
        this.f11934b = BuildConfig.FLAVOR;
        this.f11933a = 0L;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m15750y() {
        m15745r(C1303r0.f5372A1);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m15751z() {
        m15745r(C1303r0.f5372A1);
    }
}
