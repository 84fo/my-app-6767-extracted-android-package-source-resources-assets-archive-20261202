package com.roblox.client;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1250b1;
import bh.C1267f2;
import bh.C1271g2;
import bh.C1282k0;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1323y;
import bh.C1324y0;
import bh.C1326z;
import bi.C1336h;
import bm.C1345a;
import bn.EnumC1361o;
import cm.EnumC1675a;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.C2943c;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.protocols.webview.DomainAllowListChecker;
import dj.C3856b;
import dj.C3862h;
import hk.C6210b;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p031bl.C1343a;
import p031bl.C1344b;
import p078di.C3854m;
import p079dl.C3868e;
import p079dl.C3871h;
import p104eh.C4271u0;
import p121f4.ActivityC4929v;
import p133fh.C5219c;
import p143g.AbstractC5477d;
import p143g.InterfaceC5475b;
import p158h.C6069h;
import p261l2.C7418b;
import p294mi.C8075j;
import p294mi.InterfaceC8078m;
import p295mj.AbstractC8101p;
import p295mj.InterfaceC8095j;
import p295mj.InterfaceC8100o;
import p302n5.C8607d;
import p310nj.C8729a0;
import p310nj.C8752m;
import p311nk.C8770c;
import p340ok.C9709e0;
import p340ok.C9721q;
import p340ok.C9724t;
import p388qi.C10277a;
import p388qi.C10278b;
import p389qj.C10279a;
import p389qj.C10280b;
import p532wh.C12588b;
import p598ym.C13292a;
import p598ym.C13298g;
import p624zi.C13859a;

/* JADX INFO: renamed from: com.roblox.client.c */
/* JADX INFO: loaded from: classes2.dex */
public class C2943c extends C1324y0 implements C8607d.j {

    /* JADX INFO: renamed from: O0 */
    public String f11595O0;

    /* JADX INFO: renamed from: P0 */
    public ProgressDialog f11596P0;

    /* JADX INFO: renamed from: Q0 */
    public FrameLayout f11597Q0;

    /* JADX INFO: renamed from: R0 */
    public boolean f11598R0;

    /* JADX INFO: renamed from: S0 */
    public j f11599S0;

    /* JADX INFO: renamed from: T0 */
    public i f11600T0;

    /* JADX INFO: renamed from: U0 */
    public ValueCallback<Uri[]> f11601U0;

    /* JADX INFO: renamed from: Z0 */
    public C5219c f11606Z0;

    /* JADX INFO: renamed from: a1 */
    public PermissionRequest f11607a1;

    /* JADX INFO: renamed from: H0 */
    public TextView f11588H0 = null;

    /* JADX INFO: renamed from: I0 */
    public C10278b f11589I0 = null;

    /* JADX INFO: renamed from: J0 */
    public C8607d f11590J0 = null;

    /* JADX INFO: renamed from: K0 */
    public String f11591K0 = null;

    /* JADX INFO: renamed from: L0 */
    public int f11592L0 = 0;

    /* JADX INFO: renamed from: M0 */
    public int f11593M0 = 0;

    /* JADX INFO: renamed from: N0 */
    public String f11594N0 = null;

    /* JADX INFO: renamed from: V0 */
    public boolean f11602V0 = false;

    /* JADX INFO: renamed from: W0 */
    public boolean f11603W0 = false;

    /* JADX INFO: renamed from: X0 */
    public boolean f11604X0 = true;

    /* JADX INFO: renamed from: Y0 */
    public String f11605Y0 = null;

    /* JADX INFO: renamed from: b1 */
    public final AbstractC5477d<String> f11608b1 = mo20193h(new C6069h(), new InterfaceC5475b() { // from class: bh.d1
        @Override // p143g.InterfaceC5475b
        /* JADX INFO: renamed from: a */
        public final void mo5368a(Object obj) {
            this.f5147a.m15377n3((Boolean) obj);
        }
    });

    /* JADX INFO: renamed from: c1 */
    public final InterfaceC8100o f11609c1 = new c();

    /* JADX INFO: renamed from: d1 */
    public final InterfaceC8100o f11610d1 = new d();

    /* JADX INFO: renamed from: e1 */
    public final InterfaceC8100o f11611e1 = new e();

    /* JADX INFO: renamed from: f1 */
    public final InterfaceC8100o f11612f1 = new f();

    /* JADX INFO: renamed from: com.roblox.client.c$a */
    public class a implements C10277a.b {
        public a() {
        }

        @Override // p388qi.C10277a.b
        /* JADX INFO: renamed from: a */
        public void mo15390a(String str) {
            if (C2943c.this.f11600T0 != null) {
                C2943c.this.f11600T0.mo15138a(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$b */
    public class b extends WebChromeClient {

        /* JADX INFO: renamed from: com.roblox.client.c$b$a */
        public class a extends WebViewClient {
            public a() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C2943c.this.m15381r3(str);
            }
        }

        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            if (!z11) {
                return super.onCreateWindow(webView, z10, z11, message);
            }
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new a());
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            for (String str : permissionRequest.getResources()) {
                if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    int iM30981a = C7418b.m30981a(C2943c.this.m23516p(), C1326z.m6945h().m6955k().mo7510k(EnumC1361o.CAMERA));
                    if (C1336h.m7066a().mo7198S5()) {
                        if (iM30981a == 0) {
                            C9721q.m38948h("rbx.web", "Camera permission already granted");
                            permissionRequest.grant(new String[]{str});
                        } else {
                            C9721q.m38948h("rbx.web", "Camera permission not granted, requesting via ActivityResultLauncher");
                            C2943c.this.f11607a1 = permissionRequest;
                            C2943c.this.f11608b1.m24957b("android.permission.CAMERA");
                        }
                    } else if (iM30981a != 0) {
                        C9721q.m38948h("rbx.web", "No permission granted for camera");
                        permissionRequest.deny();
                    } else {
                        C9721q.m38948h("rbx.web", "Permission granted for camera");
                        permissionRequest.grant(new String[]{str});
                    }
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            C2943c.this.mo15387x3(webView, i10);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            C2943c.this.f11601U0 = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            C2943c.this.startActivityForResult(Intent.createChooser(intent, "Select Picture"), 20123);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$c */
    public class c implements InterfaceC8100o {
        public c() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
            C2943c.this.m15359F3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
            C2943c.this.m15359F3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
            C2943c.this.m15370g3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C2943c.this.mo15362Y2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$d */
    public class d implements InterfaceC8100o {
        public d() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
            C2943c.this.m15359F3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
            C2943c.this.m15359F3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
            C2943c.this.m15370g3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C2943c.this.mo15362Y2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$e */
    public class e implements InterfaceC8100o {
        public e() {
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
            C9721q.m38948h("rbx.amazon.purchaseflow", "onPurchaseFinishedListener: Result=" + abstractC8101p + ".");
            C2943c.this.mo15362Y2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$f */
    public class f implements InterfaceC8100o {
        public f() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
            C2943c.this.m15359F3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C2943c.this.mo15362Y2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$g */
    public static /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11620a;

        static {
            int[] iArr = new int[DomainAllowListChecker.EnumC3155a.values().length];
            f11620a = iArr;
            try {
                iArr[DomainAllowListChecker.EnumC3155a.FirstParty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11620a[DomainAllowListChecker.EnumC3155a.SecondParty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11620a[DomainAllowListChecker.EnumC3155a.ThirdParty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11620a[DomainAllowListChecker.EnumC3155a.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$h */
    public class h {
        public h() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo15138a(String str);
    }

    /* JADX INFO: renamed from: com.roblox.client.c$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        default void m15391a() {
        }

        /* JADX INFO: renamed from: b */
        default void mo15392b(String str) {
        }

        /* JADX INFO: renamed from: c */
        default void mo15393c(String str, String str2) {
            C13298g.m50776G().m50802o(str2, "failed", "unhandled_by_host");
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.c$k */
    public class k extends WebViewClient {

        /* JADX INFO: renamed from: a */
        public String f11622a = null;

        /* JADX INFO: renamed from: com.roblox.client.c$k$a */
        public class a implements InterfaceC8078m {
            public a() {
            }

            @Override // p294mi.InterfaceC8078m
            /* JADX INFO: renamed from: a */
            public void mo7044a(C8075j c8075j) {
            }
        }

        public k() {
        }

        /* JADX INFO: renamed from: d */
        public final boolean m15397d(final WebView webView, final String str, boolean z10, boolean z11) {
            String strM38918c;
            C9721q.m38948h("rbx.web", "-> " + str);
            if (str == null) {
                C9721q.m38945e("rbx.web", "RWF.shouldOverrideUrlLoading() urlString is null!");
                C4271u0.m20975v(C4271u0.c.URL_NULL);
                return false;
            }
            final ActivityC4929v activityC4929vM23516p = C2943c.this.m23516p();
            if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing()) {
                C9721q.m38948h("rbx.web", "RWF.shouldOverrideUrlLoading() activity is null or finishing");
                C4271u0.m20975v(C4271u0.c.ACTIVITY_FINISHING);
                return true;
            }
            if (C2943c.this.mo6938u2()) {
                C4271u0.m20975v(C4271u0.c.NETWORK_DISCONNECTED);
                return true;
            }
            if (C2943c.this.m15369f3(str)) {
                C4271u0.m20975v(C4271u0.c.WEB_LINK);
                return true;
            }
            if (!DomainAllowListChecker.f12797a.enableDomainAllowListChecker() && C2943c.this.m15382s3(str)) {
                C9721q.m38948h("rbx.web", "Navigating social media Link...");
                C4271u0.m20975v(C4271u0.c.SOCIAL_MEDIA);
                return true;
            }
            if (str.equalsIgnoreCase(C1250b1.m6827z0())) {
                if (C2943c.this.f11599S0 != null) {
                    C2943c.this.f11599S0.m15391a();
                }
                C4271u0.m20975v(C4271u0.c.PASSWORD_RESET);
                return true;
            }
            if (C1250b1.m6801m0(str) && !C2943c.this.f11598R0) {
                C9721q.m38948h("rbx.web", "RWF.shouldOverrideUrlLoading() The URL is a LOGIN type!");
                C2943c c2943c = C2943c.this;
                c2943c.m6944z2(C13859a.m52459c(c2943c.mo17065v(), C1303r0.f5479o, new Object[0]), 1);
                C3856b.m19640f().m19647i(activityC4929vM23516p, C3856b.d.LOGOUT_BY_401_ERROR_IN_WEB);
                C1250b1.m6761V(str);
                C3862h.m19727e().m19733d(new a());
                C4271u0.m20975v(C4271u0.c.SESSION_EXPIRED);
                return true;
            }
            String queryParameter = null;
            C2943c.this.f11589I0.setOnTouchListener(null);
            C2943c.this.m15358E3(str, true);
            if (!str.contains("mobile-app-upgrades/buy?")) {
                String strM6856a = C1271g2.m6856a(str, z10);
                if (strM6856a == null && C1336h.m7066a().mo7152M0() && C1271g2.m6858c(str, z11)) {
                    strM6856a = C13298g.m50776G().m50798k(str, "android_webview");
                }
                final String str2 = strM6856a;
                C13298g.k kVar = new C13298g.k() { // from class: bh.n1
                    @Override // p598ym.C13298g.k
                    /* JADX INFO: renamed from: a */
                    public final void mo6828a(boolean z12) {
                        this.f5315a.m15400g(str2, str, activityC4929vM23516p, webView, z12);
                    }
                };
                if (!C1336h.m7066a().mo7152M0() || str2 == null) {
                    C13298g.m50776G().m50806s(str, kVar);
                } else {
                    C13298g.m50776G().m50803p(str2, kVar);
                }
                return true;
            }
            C4271u0.m20975v(C4271u0.c.PURCHASE);
            String strM36087k = C8770c.m36077c().m36087k();
            Uri uri = Uri.parse(str);
            String queryParameter2 = uri.getQueryParameter("id");
            if (C9724t.m38979j()) {
                C9721q.m38948h("rbx.purchaseflow", "RobloxWebDialogFragment to start an in-app purchase. Username = " + strM36087k);
                if (C1336h.m7066a().mo7136J5()) {
                    C10280b.m41188a(activityC4929vM23516p);
                    C2943c.this.mo6934T(C1303r0.f5387F1);
                } else {
                    C10279a.m41187a(activityC4929vM23516p);
                    C2943c.this.mo6934T(C1303r0.f5387F1);
                }
            } else {
                if (C1336h.m7066a().mo7172P()) {
                    String queryParameter3 = uri.getQueryParameter("ctx");
                    String queryParameter4 = uri.getQueryParameter(Payload.TYPE);
                    String strM38918c2 = C9709e0.m38918c(uri, "paymentSessionId");
                    if (queryParameter3 != null && queryParameter4 != null && queryParameter3.equals("subscription")) {
                        C9721q.m38948h("rbx.purchaseflow", "RobloxWebDialogFragment to start an in-app subscription purchase.");
                        IAPPurchaseManager.nativePerformSubscriptionPurchase(queryParameter4, queryParameter2, "GooglePlayStore", strM38918c2);
                        return true;
                    }
                }
                if (C1336h.m7066a().mo7139K1()) {
                    C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocol: tryStartInAppPurchase in RobloxWebDialogFragment.");
                    C8729a0 c8729a0M35777R = C8729a0.m35777R(activityC4929vM23516p);
                    C1312u0.m6891d(C2943c.this.mo15366c3(), "purchaseStart" + queryParameter2);
                    c8729a0M35777R.mo32916c(queryParameter2, uri, strM36087k, activityC4929vM23516p, C2943c.this.f11609c1, new Runnable() { // from class: bh.m1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5237a.m15398e();
                        }
                    });
                } else if (C1336h.m7066a().mo7382s3()) {
                    IAPPurchaseManager.nativeSetMetricsPurchaseType(IAPPurchaseManager.f11930l);
                    if (!C1336h.m7066a().mo7340m3() || (strM38918c = C9709e0.m38918c(uri, "paymentSessionId")) == null) {
                        strM38918c = BuildConfig.FLAVOR;
                    }
                    C8752m c8752mM35902F0 = C8752m.m35902F0(activityC4929vM23516p);
                    c8752mM35902F0.mo32922i(null);
                    c8752mM35902F0.mo32924k(true);
                    IAPPurchaseManager.nativeSetPaymentsProtocolIsInApp(true);
                    IAPPurchaseManager.nativeSetPaymentSessionId(strM38918c);
                    IAPPurchaseManager.nativeSetProviderCurrencyCode(c8752mM35902F0.mo32918e(queryParameter2));
                    IAPPurchaseManager.nativeBeginPaymentsProtocolPurchase(queryParameter2);
                } else {
                    C8752m c8752mM35902F1 = C8752m.m35902F0(activityC4929vM23516p);
                    if (c8752mM35902F1 == null) {
                        C2943c.this.mo6934T(C1303r0.f5387F1);
                    } else {
                        C1312u0.m6891d(C2943c.this.mo15366c3(), "purchaseStart" + queryParameter2);
                        try {
                            queryParameter = uri.getQueryParameter("recurring");
                        } catch (NullPointerException unused) {
                            C9721q.m38948h("rbx.purchaseflow", "NullPointerException thrown while parsing recurring parameter for purchase url");
                        } catch (UnsupportedOperationException unused2) {
                            C9721q.m38948h("rbx.purchaseflow", "UnsupportedOperationException thrown while parsing recurring parameter for purchase url");
                        }
                        if (!c8752mM35902F1.mo32919f(strM36087k, queryParameter2, activityC4929vM23516p, C2943c.this.f11609c1, Boolean.valueOf(queryParameter).booleanValue())) {
                            C2943c.this.mo6934T(C1303r0.f5372A1);
                        }
                    }
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ void m15398e() {
            C2943c.this.mo6934T(C1303r0.f5372A1);
        }

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ void m15399f(ActivityC4929v activityC4929v, String str, WebView webView) {
            if (activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
                return;
            }
            C2943c.this.f11588H0.setText(str);
            webView.loadUrl(str);
        }

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ void m15400g(String str, final String str2, final ActivityC4929v activityC4929v, final WebView webView, boolean z10) {
            if (!z10) {
                if (str != null) {
                    C13298g.m50776G().m50802o(str, "success", "handled_in_webview");
                }
                if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                    C2943c.this.m15388y3(str2);
                    return;
                } else {
                    C4271u0.m20975v(C4271u0.c.DEFAULT_LOAD);
                    activityC4929v.runOnUiThread(new Runnable() { // from class: bh.o1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5353a.m15399f(activityC4929v, str2, webView);
                        }
                    });
                    return;
                }
            }
            C4271u0.m20975v(C4271u0.c.DEEPLINK_INTERCEPT);
            C13298g c13298gM50776G = C13298g.m50776G();
            if (str == null) {
                str = c13298gM50776G.m50798k(str2, "android_webview");
            }
            boolean z11 = (str == null || str.isEmpty()) ? false : true;
            if (C1336h.m7066a().mo7174P1()) {
                if (!z11) {
                    C2943c.this.f11599S0.mo15392b(str2);
                    return;
                } else {
                    c13298gM50776G.m50782A(str2, "android_webview", false);
                    C2943c.this.f11599S0.mo15393c(str2, str);
                    return;
                }
            }
            if (z11) {
                c13298gM50776G.m50782A(str2, "android_webview", false);
                C8426c.m34652d().m34659j(C2943c.this.new h());
                c13298gM50776G.m50799l(str);
            } else {
                C8426c.m34652d().m34659j(C2943c.this.new h());
                C13298g.m50776G().m50795h(str2, "android_webview", false);
                C13298g.m50776G().m50800m(str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
            C3871h.m19797j().m19802n(C1250b1.m6788g());
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            C2943c.this.mo15385v3(str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C2943c.this.f11590J0.setRefreshing(false);
            C9721q.m38948h("rbx.web", "onPageFinished. url=" + str);
            C2943c.this.m15386w3(str);
            if (C1336h.m7066a().mo7215V1()) {
                C3871h.m19797j().m19802n(C1250b1.m6788g());
            }
            if (C1336h.m7066a().mo7353o2() && !webView.hasFocus()) {
                webView.requestFocus();
            }
            if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                this.f11622a = null;
            }
            if (C3854m.m19633b().m19634a(str)) {
                C2943c.this.f11589I0.reload();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C9721q.m38948h("rbx.web", "-> " + str);
            C2943c.this.mo15383t3(str);
            C2943c.this.f11590J0.setRefreshing(true);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                C9721q.m38951k("rbx.web", "onReceivedMainFrameError: suppressing impression. error=" + webResourceError.getErrorCode() + ": " + ((Object) webResourceError.getDescription()));
                C2943c.this.mo15384u3();
                if (C1267f2.m6850j(RobloxApplication.m15178f())) {
                    return;
                }
                C4271u0.m20975v(C4271u0.c.NETWORK_DISCONNECTED);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (!DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                return m15397d(webView, webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
            }
            String string = webResourceRequest.getUrl().toString();
            if (!string.equals(this.f11622a) || webResourceRequest.hasGesture()) {
                this.f11622a = string;
                return m15397d(webView, string, webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
            }
            C9721q.m38948h("rbx.web", "Skipping duplicate shouldOverrideUrlLoading call for URL: " + string);
            return true;
        }
    }

    /* JADX INFO: renamed from: J2 */
    public static /* synthetic */ void m15341J2(DomainAllowListChecker.EnumC3155a enumC3155a) {
        int i10 = g.f11620a[enumC3155a.ordinal()];
        if (i10 == 1) {
            C4271u0.m20975v(C4271u0.c.FIRST_PARTY_LOAD);
            return;
        }
        if (i10 == 2) {
            C4271u0.m20975v(C4271u0.c.SECOND_PARTY_LOAD);
        } else if (i10 == 3 || i10 == 4) {
            C4271u0.m20975v(C4271u0.c.THIRD_PARTY_EXTERNAL);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: A0 */
    public void mo7007A0(int i10, int i11, Intent intent) {
        if (i10 == 20123) {
            if (i11 == -1) {
                this.f11601U0.onReceiveValue(new Uri[]{intent.getData()});
            } else {
                C9721q.m38948h("rbx.web", "Result of file chooser invalid.");
                this.f11601U0.onReceiveValue(null);
            }
        }
    }

    /* JADX INFO: renamed from: A3 */
    public void m15355A3(boolean z10) {
        this.f11603W0 = z10;
    }

    /* JADX INFO: renamed from: B3 */
    public void m15356B3(i iVar) {
        this.f11600T0 = iVar;
    }

    /* JADX INFO: renamed from: C3 */
    public void m15357C3(j jVar) {
        this.f11599S0 = jVar;
    }

    /* JADX INFO: renamed from: D3 */
    public void mo6964D3(boolean z10) {
        this.f11604X0 = z10;
    }

    /* JADX INFO: renamed from: E3 */
    public final void m15358E3(String str, boolean z10) {
        if (str.contains("sponsored")) {
            this.f11589I0.getSettings().setBuiltInZoomControls(z10);
        } else {
            this.f11589I0.getSettings().setBuiltInZoomControls(!z10);
        }
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        C1344b.m7474a().m34663n(this);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            String string = bundleM23527t.getString("DEFAULT_URL", null);
            C9721q.m38942b("rbx.web", "onCreate: default-URL = " + string + ".");
            if (string != null) {
                if (string.contains("/giftcards?")) {
                    string = string.replace("/giftcards?", "/shopgiftcards?");
                }
                C9721q.m38942b("rbx.web", "onCreate: default-URL = " + string + ".");
                this.f11594N0 = string;
                if (this.f11591K0 == null) {
                    this.f11591K0 = string;
                    if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                        this.f11605Y0 = string;
                    }
                }
            }
            this.f11595O0 = bundleM23527t.getString("WEB_VIEW_TAG", null);
            this.f11602V0 = bundleM23527t.getBoolean("USE_APP_HYBRID");
        }
        this.f11606Z0 = new C5219c(mo17065v());
    }

    /* JADX INFO: renamed from: F3 */
    public final void m15359F3() {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5206a.m15379p3(activityC4929vM23516p);
                }
            });
        }
    }

    /* JADX INFO: renamed from: G3 */
    public final void m15360G3(AbstractC8101p abstractC8101p) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null) {
            return;
        }
        CharSequence charSequenceMo32935c = abstractC8101p.mo32935c(activityC4929vM23516p);
        if (abstractC8101p.mo32937f()) {
            m6939v2(charSequenceMo32935c);
        } else {
            mo6935V(charSequenceMo32935c.toString());
        }
    }

    /* JADX INFO: renamed from: H3 */
    public void mo6965H3(C1345a c1345a) {
        Boolean bool = c1345a.f5757c;
        if (bool != null) {
            mo6964D3(bool.booleanValue());
        }
        Boolean bool2 = c1345a.f5759e;
        if (bool2 != null) {
            m15355A3(bool2.booleanValue());
        }
    }

    /* JADX INFO: renamed from: I3 */
    public C4271u0.b mo6839I3() {
        return C4271u0.b.WEB_DIALOG_FRAGMENT;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1294o0.f5335i, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(C1291n0.f5288l0);
        this.f11588H0 = (TextView) viewInflate.findViewById(C1291n0.f5312x0);
        k kVar = new k();
        this.f11589I0 = m15364a3();
        if (C1336h.m7066a().mo7360p2()) {
            this.f11589I0.setCommandListener(new C1323y());
        }
        viewGroup2.addView(this.f11589I0, new ViewGroup.LayoutParams(-1, -1));
        this.f11589I0.setTag(this.f11595O0);
        this.f11589I0.setWebViewClient(kVar);
        this.f11589I0.getSettings().setSupportMultipleWindows(true);
        this.f11589I0.setWebChromeClient(new b());
        try {
            this.f11589I0.getSettings().setJavaScriptEnabled(true);
            this.f11589I0.getSettings().setDomStorageEnabled(true);
            this.f11589I0.getSettings().setUserAgentString(C1250b1.m6773a1());
            this.f11589I0.getSettings().setCacheMode(-1);
            this.f11589I0.setHorizontalScrollBarEnabled(false);
            this.f11589I0.setVerticalScrollBarEnabled(false);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (C12588b.m48187a()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (this.f11591K0 != null) {
            if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                m15389z3(this.f11591K0, true);
            } else {
                C4271u0.m20975v(C4271u0.c.DEFAULT_LOAD);
                this.f11589I0.loadUrl(this.f11591K0);
            }
            this.f11591K0 = null;
        }
        C8607d c8607d = (C8607d) viewInflate.findViewById(C1291n0.f5288l0);
        this.f11590J0 = c8607d;
        c8607d.setOnRefreshListener(this);
        C8607d c8607d2 = this.f11590J0;
        int i10 = C1282k0.f5183b;
        int i11 = C1282k0.f5196o;
        c8607d2.setColorSchemeResources(i10, i10, i11, i11);
        this.f11597Q0 = (FrameLayout) viewInflate.findViewById(C1291n0.f5290m0);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            this.f11592L0 = bundleM23527t.getInt("dialogHeight", 0);
            this.f11593M0 = bundleM23527t.getInt("dialogWidth", 0);
            this.f11590J0.setEnabled(false);
            this.f11598R0 = bundleM23527t.getBoolean("USING_LOGIN_WEB_URL", false);
            this.f11604X0 = bundleM23527t.getBoolean("VISIBLE", true);
            this.f11603W0 = bundleM23527t.getBoolean("BACK_NAVIGATION_DISABLED", false);
        }
        mo6938u2();
        this.f11589I0.mo41181h();
        return viewInflate;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: K0 */
    public void mo7015K0() {
        C1344b.m7474a().m34665p(this);
        if (C1336h.m7066a().mo7198S5() && this.f11607a1 != null) {
            C9721q.m38948h("rbx.web", "onDestroy: Cleaning up pending permission request");
            this.f11607a1.deny();
            this.f11607a1 = null;
        }
        super.mo7015K0();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        super.mo7016M0();
        this.f11589I0.mo41182i();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: P0 */
    public void mo7018P0(boolean z10) {
        super.mo7018P0(z10);
        if (z10 || !C3854m.m19633b().m19634a(this.f11589I0.getUrl())) {
            return;
        }
        this.f11589I0.reload();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        C10278b c10278b = this.f11589I0;
        if (c10278b != null) {
            c10278b.onPause();
        }
    }

    /* JADX INFO: renamed from: X2 */
    public final void m15361X2(final String str) {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing() || activityC4929vM23516p.isDestroyed()) {
            return;
        }
        activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.f1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5160a.m15373j3(activityC4929vM23516p, str);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Y2 */
    public void mo15362Y2(final AbstractC8101p abstractC8101p) {
        if (C1336h.m7066a().mo7401v1() && (abstractC8101p instanceof InterfaceC8095j)) {
            InterfaceC8095j interfaceC8095j = (InterfaceC8095j) abstractC8101p;
            String strMo32913b = interfaceC8095j.mo32913b();
            if (!strMo32913b.isEmpty()) {
                NativeGLInterface.nativeMarketplacePurchaseFinished(abstractC8101p.mo32936d(), interfaceC8095j.mo32912a().toString(), strMo32913b);
            }
        }
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.g1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5165a.m15374k3(activityC4929vM23516p, abstractC8101p);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Z2 */
    public final ProgressDialog m15363Z2(Context context, String str, String str2) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle(str);
        progressDialog.setMessage(str2);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(true);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setOnCancelListener(null);
        return progressDialog;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        Window window;
        super.mo6969a1();
        if (m23413h2() != null && this.f11592L0 != 0 && (window = m23413h2().getWindow()) != null) {
            int i10 = this.f11593M0;
            if (i10 == 0) {
                window.setLayout(-2, this.f11592L0);
            } else {
                window.setLayout(i10, this.f11592L0);
            }
        }
        C10278b c10278b = this.f11589I0;
        if (c10278b != null) {
            c10278b.onResume();
        }
    }

    /* JADX INFO: renamed from: a3 */
    public C10278b m15364a3() {
        C10278b c10277a = this.f11602V0 ? new C10277a(mo17065v(), new a()) : new C10278b(mo17065v());
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19756A(C1250b1.m6747O());
        }
        return c10277a;
    }

    /* JADX INFO: renamed from: b3 */
    public final void m15365b3(final String str, boolean z10) {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing() || activityC4929vM23516p.isDestroyed()) {
            return;
        }
        activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5154a.m15375l3(activityC4929vM23516p, str);
            }
        });
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
    }

    /* JADX INFO: renamed from: c3 */
    public String mo15366c3() {
        return "undefinedWebContext";
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
    }

    /* JADX INFO: renamed from: d3 */
    public String m15367d3() {
        C10278b c10278b = this.f11589I0;
        return c10278b == null ? this.f11591K0 : c10278b.getUrl();
    }

    @Override // p302n5.C8607d.j
    /* JADX INFO: renamed from: e */
    public void mo7029e() {
        if (m23516p() != null) {
            if (((AbstractActivityC2931a) m23516p()).m15188N1()) {
                this.f11590J0.setRefreshing(false);
            } else {
                this.f11589I0.reload();
            }
        }
    }

    /* JADX INFO: renamed from: e3 */
    public boolean mo15368e3() {
        C10278b c10278b = this.f11589I0;
        if (c10278b == null || !c10278b.canGoBack()) {
            return false;
        }
        m15358E3(this.f11589I0.getUrl(), false);
        this.f11589I0.goBack();
        return true;
    }

    /* JADX INFO: renamed from: f3 */
    public final boolean m15369f3(String str) {
        Intent intent;
        if (str.startsWith("mailto:")) {
            intent = new Intent("android.intent.action.SENDTO", Uri.parse(str));
        } else {
            intent = str.startsWith("tel:") ? new Intent("android.intent.action.DIAL", Uri.parse(str)) : null;
        }
        if (intent == null) {
            return false;
        }
        if (C9724t.m38970a(mo17065v(), intent)) {
            m23484X1(intent);
            return true;
        }
        m6942y2(C1303r0.f5425U, 1);
        return true;
    }

    @Override // bh.C1324y0, lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        super.mo6937g0(enumC1675a);
        this.f11589I0.setBackgroundColor(this.f11606Z0.mo19623a(C8770c.m36077c().m36083g()));
    }

    /* JADX INFO: renamed from: g3 */
    public final void m15370g3() {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.h1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5173a.m15376m3(activityC4929vM23516p);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h3 */
    public boolean m15371h3() {
        return this.f11603W0;
    }

    /* JADX INFO: renamed from: i3 */
    public final /* synthetic */ void m15372i3(ActivityC4929v activityC4929v, DialogInterface dialogInterface) {
        if (TextUtils.isEmpty(this.f11589I0.getUrl())) {
            activityC4929v.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: j3 */
    public final /* synthetic */ void m15373j3(final ActivityC4929v activityC4929v, final String str) {
        new DialogInterfaceC0220a.a(activityC4929v).m787d(false).m799p(C1303r0.f5492s0).m790g(C1303r0.f5489r0).m792i(C1303r0.f5488r, null).m796m(C1303r0.f5491s, new DialogInterface.OnClickListener() { // from class: bh.j1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                ActivityC4929v activityC4929v2 = activityC4929v;
                String str2 = str;
                new C13292a("rbx.web").m50770e(activityC4929v2, str2, str2);
            }
        }).m794k(new DialogInterface.OnDismissListener() { // from class: bh.k1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f5197a.m15372i3(activityC4929v, dialogInterface);
            }
        }).m801r();
    }

    /* JADX INFO: renamed from: k3 */
    public final /* synthetic */ void m15374k3(ActivityC4929v activityC4929v, AbstractC8101p abstractC8101p) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        m15370g3();
        m15360G3(abstractC8101p);
    }

    /* JADX INFO: renamed from: l3 */
    public final /* synthetic */ void m15375l3(ActivityC4929v activityC4929v, String str) {
        if (activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        this.f11588H0.setText(str);
        this.f11589I0.loadUrl(str);
    }

    /* JADX INFO: renamed from: m3 */
    public final /* synthetic */ void m15376m3(ActivityC4929v activityC4929v) {
        ProgressDialog progressDialog;
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed() || (progressDialog = this.f11596P0) == null || !progressDialog.isShowing()) {
            return;
        }
        this.f11596P0.dismiss();
    }

    /* JADX INFO: renamed from: n3 */
    public final /* synthetic */ void m15377n3(Boolean bool) {
        C9721q.m38948h("rbx.web", "Camera permission result: " + bool);
        if (this.f11607a1 == null) {
            C9721q.m38951k("rbx.web", "Camera permission callback received but no pending request");
            return;
        }
        if (bool.booleanValue()) {
            C9721q.m38948h("rbx.web", "Camera permission granted by user, granting to webview");
            this.f11607a1.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
        } else {
            C9721q.m38948h("rbx.web", "Camera permission denied by user, denying to webview");
            this.f11607a1.deny();
        }
        this.f11607a1 = null;
    }

    /* JADX INFO: renamed from: o3 */
    public final /* synthetic */ void m15378o3(boolean z10, String str, DomainAllowListChecker.EnumC3155a enumC3155a) {
        int i10 = g.f11620a[enumC3155a.ordinal()];
        if (i10 == 1) {
            if (z10) {
                C4271u0.m20975v(C4271u0.c.FIRST_PARTY_LOAD);
            }
            m15365b3(str, false);
        } else if (i10 == 2) {
            if (z10) {
                C4271u0.m20975v(C4271u0.c.SECOND_PARTY_LOAD);
            }
            m15365b3(str, true);
        } else if (i10 == 3 || i10 == 4) {
            if (z10) {
                C4271u0.m20975v(C4271u0.c.THIRD_PARTY_EXTERNAL);
            }
            m15361X2(str);
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onEmitRbHybridEvent(C1343a c1343a) {
        if (this.f11589I0 != null) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: p3 */
    public final /* synthetic */ void m15379p3(ActivityC4929v activityC4929v) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        if (this.f11596P0 == null) {
            this.f11596P0 = m15363Z2(activityC4929v, null, m23494d0(C1303r0.f5415P));
        }
        this.f11596P0.show();
    }

    /* JADX INFO: renamed from: q3 */
    public void m15380q3(String str) {
        C4271u0.m20976w(mo6839I3(), str);
        if (this.f11589I0 == null) {
            this.f11591K0 = str;
        } else if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
            m15389z3(str, true);
        } else {
            C4271u0.m20975v(C4271u0.c.DEFAULT_LOAD);
            this.f11589I0.loadUrl(str);
        }
        if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
            this.f11605Y0 = str;
        }
    }

    /* JADX INFO: renamed from: r3 */
    public final void m15381r3(String str) {
        if (str == null) {
            return;
        }
        DomainAllowListChecker domainAllowListChecker = DomainAllowListChecker.f12797a;
        if (domainAllowListChecker.isKnownTrustedDomain(str, this.f11605Y0)) {
            C4271u0.m20975v(C4271u0.c.FIRST_PARTY_LOAD);
        } else {
            domainAllowListChecker.checkDomainAllowList(str, this.f11605Y0, new DomainAllowListChecker.Callback() { // from class: bh.i1
                @Override // com.roblox.protocols.webview.DomainAllowListChecker.Callback
                public final void onResult(DomainAllowListChecker.EnumC3155a enumC3155a) {
                    C2943c.m15341J2(enumC3155a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: s3 */
    public final boolean m15382s3(String str) {
        C6210b c6210b = new C6210b("rbx.web");
        if (!c6210b.m26898b(str)) {
            return false;
        }
        c6210b.m26897a(m23516p(), str, str);
        return true;
    }

    /* JADX INFO: renamed from: t3 */
    public void mo15383t3(String str) {
    }

    /* JADX INFO: renamed from: u3 */
    public void mo15384u3() {
    }

    /* JADX INFO: renamed from: v3 */
    public void mo15385v3(String str) {
    }

    /* JADX INFO: renamed from: w3 */
    public void m15386w3(String str) {
    }

    /* JADX INFO: renamed from: x3 */
    public void mo15387x3(WebView webView, int i10) {
    }

    /* JADX INFO: renamed from: y3 */
    public void m15388y3(String str) {
        m15389z3(str, false);
    }

    /* JADX INFO: renamed from: z3 */
    public final void m15389z3(final String str, final boolean z10) {
        DomainAllowListChecker domainAllowListChecker = DomainAllowListChecker.f12797a;
        if (!domainAllowListChecker.isKnownTrustedDomain(str, this.f11605Y0)) {
            domainAllowListChecker.checkDomainAllowList(str, this.f11605Y0, new DomainAllowListChecker.Callback() { // from class: bh.c1
                @Override // com.roblox.protocols.webview.DomainAllowListChecker.Callback
                public final void onResult(DomainAllowListChecker.EnumC3155a enumC3155a) {
                    this.f5136a.m15378o3(z10, str, enumC3155a);
                }
            });
            return;
        }
        if (z10) {
            C4271u0.m20975v(C4271u0.c.FIRST_PARTY_LOAD);
        }
        m15365b3(str, false);
    }
}
