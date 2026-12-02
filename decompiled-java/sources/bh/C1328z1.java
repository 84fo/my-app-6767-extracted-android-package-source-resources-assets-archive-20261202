package bh;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0220a;
import androidx.core.graphics.C0339c;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import bi.C1336h;
import bn.EnumC1361o;
import cm.EnumC1675a;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.components.RobloxToolbar;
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
import p121f4.ComponentCallbacksC4919q;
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
import p479ui.C11708g;
import p532wh.C12588b;
import p536wl.AndroidColorToken;
import p536wl.C12617b;
import p536wl.InterfaceC12618c;
import p598ym.C13292a;
import p598ym.C13298g;
import p624zi.C13859a;
import pk.C10059b;
import pk.C10060c;

/* JADX INFO: renamed from: bh.z1 */
/* JADX INFO: loaded from: classes2.dex */
public class C1328z1 extends ComponentCallbacksC4919q implements C8607d.j {

    /* JADX INFO: renamed from: m0 */
    public String f5691m0;

    /* JADX INFO: renamed from: n0 */
    public ProgressDialog f5692n0;

    /* JADX INFO: renamed from: o0 */
    public FrameLayout f5693o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f5694p0;

    /* JADX INFO: renamed from: q0 */
    public ValueCallback<Uri[]> f5695q0;

    /* JADX INFO: renamed from: t0 */
    public ImageView f5698t0;

    /* JADX INFO: renamed from: f0 */
    public TextView f5684f0 = null;

    /* JADX INFO: renamed from: g0 */
    public C10278b f5685g0 = null;

    /* JADX INFO: renamed from: h0 */
    public C8607d f5686h0 = null;

    /* JADX INFO: renamed from: i0 */
    public String f5687i0 = null;

    /* JADX INFO: renamed from: j0 */
    public int f5688j0 = 0;

    /* JADX INFO: renamed from: k0 */
    public int f5689k0 = 0;

    /* JADX INFO: renamed from: l0 */
    public String f5690l0 = null;

    /* JADX INFO: renamed from: r0 */
    public boolean f5696r0 = false;

    /* JADX INFO: renamed from: s0 */
    public boolean f5697s0 = false;

    /* JADX INFO: renamed from: u0 */
    public boolean f5699u0 = false;

    /* JADX INFO: renamed from: v0 */
    public boolean f5700v0 = true;

    /* JADX INFO: renamed from: w0 */
    public InterfaceC12618c f5701w0 = C12617b.tokens;

    /* JADX INFO: renamed from: x0 */
    public String f5702x0 = null;

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC8100o f5703y0 = new b();

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC8100o f5704z0 = new c();

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC8100o f5682A0 = new d();

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC8100o f5683B0 = new e();

    /* JADX INFO: renamed from: bh.z1$a */
    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            if (!z11) {
                return super.onCreateWindow(webView, z10, z11, message);
            }
            ((WebView.WebViewTransport) message.obj).setWebView(new WebView(webView.getContext()));
            message.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            for (String str : permissionRequest.getResources()) {
                if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (C7418b.m30981a(C1328z1.this.m23516p(), C1326z.m6945h().m6955k().mo7510k(EnumC1361o.CAMERA)) != 0) {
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
            C1328z1.this.m7026Y2(webView, i10);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            C1328z1.this.f5695q0 = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            C1328z1.this.startActivityForResult(Intent.createChooser(intent, "Select Picture"), 20123);
            return true;
        }
    }

    /* JADX INFO: renamed from: bh.z1$b */
    public class b implements InterfaceC8100o {
        public b() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
            C1328z1.this.m6984d3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
            C1328z1.this.m6984d3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
            C1328z1.this.m6972I2();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C1328z1.this.mo7032x2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: bh.z1$c */
    public class c implements InterfaceC8100o {
        public c() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: b */
        public void mo7033b() {
            C1328z1.this.m6984d3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: c */
        public void mo7034c() {
            C1328z1.this.m6984d3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
            C1328z1.this.m6972I2();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C1328z1.this.mo7032x2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: bh.z1$d */
    public class d implements InterfaceC8100o {
        public d() {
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
            C1328z1.this.mo7032x2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: bh.z1$e */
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
            C1328z1.this.m6984d3();
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: d */
        public void mo7035d() {
        }

        @Override // p295mj.InterfaceC8100o
        /* JADX INFO: renamed from: e */
        public void mo7036e(AbstractC8101p abstractC8101p) {
            C1328z1.this.mo7032x2(abstractC8101p);
        }
    }

    /* JADX INFO: renamed from: bh.z1$f */
    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5710a;

        static {
            int[] iArr = new int[DomainAllowListChecker.EnumC3155a.values().length];
            f5710a = iArr;
            try {
                iArr[DomainAllowListChecker.EnumC3155a.FirstParty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5710a[DomainAllowListChecker.EnumC3155a.SecondParty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5710a[DomainAllowListChecker.EnumC3155a.ThirdParty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5710a[DomainAllowListChecker.EnumC3155a.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: bh.z1$g */
    public class g {
        public g() {
        }
    }

    /* JADX INFO: renamed from: bh.z1$h */
    public interface h {
    }

    /* JADX INFO: renamed from: bh.z1$i */
    public class i extends WebViewClient {

        /* JADX INFO: renamed from: a */
        public String f5712a = null;

        /* JADX INFO: renamed from: bh.z1$i$a */
        public class a implements InterfaceC8078m {
            public a() {
            }

            @Override // p294mi.InterfaceC8078m
            /* JADX INFO: renamed from: a */
            public void mo7044a(C8075j c8075j) {
            }
        }

        public i() {
        }

        /* JADX INFO: renamed from: d */
        public final boolean m7040d(final WebView webView, final String str, boolean z10, boolean z11) {
            String queryParameter;
            String queryParameter2;
            C9721q.m38948h("rbx.web", "-> " + str);
            if (str == null) {
                C9721q.m38945e("rbx.web", "RWF.shouldOverrideUrlLoading() urlString is null!");
                return false;
            }
            final ActivityC4929v activityC4929vM23516p = C1328z1.this.m23516p();
            if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing()) {
                C9721q.m38948h("rbx.web", "RWF.shouldOverrideUrlLoading() activity is null or finishing");
                return true;
            }
            try {
                if (C1328z1.this.m7010D2().m15188N1()) {
                    return true;
                }
            } catch (C1315v0 unused) {
                C1328z1.m6977U2();
            }
            if (C1328z1.this.m6971H2(str)) {
                return true;
            }
            if (!DomainAllowListChecker.f12797a.enableDomainAllowListChecker() && C1328z1.this.m6978V2(str)) {
                C9721q.m38948h("rbx.web", "Navigating social media Link...");
                return true;
            }
            if (str.equalsIgnoreCase(C1250b1.m6827z0())) {
                C1328z1.m6996o2(C1328z1.this);
                return true;
            }
            if (C1250b1.m6801m0(str) && !C1328z1.this.f5694p0) {
                C9721q.m38948h("rbx.web", "RWF.shouldOverrideUrlLoading() The URL is a LOGIN type!");
                try {
                    C1328z1.this.m7010D2().m15329L1(C13859a.m52459c(C1328z1.this.mo17065v(), C1303r0.f5479o, new Object[0]), 1);
                } catch (C1315v0 unused2) {
                    C1328z1.m6977U2();
                }
                C3856b.m19640f().m19647i(activityC4929vM23516p, C3856b.d.LOGOUT_BY_401_ERROR_IN_WEB);
                C1250b1.m6761V(str);
                C3862h.m19727e().m19733d(new a());
                return true;
            }
            String queryParameter3 = null;
            C1328z1.this.f5685g0.setOnTouchListener(null);
            C1328z1.this.m6982c3(str, true);
            if (!str.contains("mobile-app-upgrades/buy?")) {
                String strM6856a = C1271g2.m6856a(str, z10);
                if (strM6856a == null && C1336h.m7066a().mo7152M0() && C1271g2.m6858c(str, z11)) {
                    strM6856a = C13298g.m50776G().m50798k(str, "android_webview");
                }
                final String str2 = strM6856a;
                C13298g.k kVar = new C13298g.k() { // from class: bh.b2
                    @Override // p598ym.C13298g.k
                    /* JADX INFO: renamed from: a */
                    public final void mo6828a(boolean z12) {
                        this.f5128a.m7043g(str2, str, activityC4929vM23516p, webView, z12);
                    }
                };
                if (!C1336h.m7066a().mo7152M0() || str2 == null) {
                    C13298g.m50776G().m50806s(str, kVar);
                } else {
                    C13298g.m50776G().m50803p(str2, kVar);
                }
                return true;
            }
            AbstractActivityC2931a abstractActivityC2931a = (AbstractActivityC2931a) activityC4929vM23516p;
            String strM36087k = C8770c.m36077c().m36087k();
            Uri uri = Uri.parse(str);
            String queryParameter4 = uri.getQueryParameter("id");
            if (!C9724t.m38979j()) {
                if (C1336h.m7066a().mo7172P()) {
                    String queryParameter5 = uri.getQueryParameter("ctx");
                    String queryParameter6 = uri.getQueryParameter(Payload.TYPE);
                    String strM38918c = C9709e0.m38918c(uri, "paymentSessionId");
                    if (queryParameter5 != null && queryParameter6 != null && queryParameter5.equals("subscription")) {
                        C9721q.m38948h("rbx.purchaseflow", "RobloxWebFragment to start an in-app subscription purchase.");
                        IAPPurchaseManager.nativePerformSubscriptionPurchase(queryParameter6, queryParameter4, "GooglePlayStore", strM38918c);
                        return true;
                    }
                }
                if (C1336h.m7066a().mo7139K1()) {
                    C9721q.m38948h("rbx.purchaseflow", "PaymentsProtocolV2: tryStartInAppPurchase.");
                    C8729a0 c8729a0M35777R = C8729a0.m35777R(abstractActivityC2931a);
                    C1312u0.m6891d(C1328z1.this.mo7012F2(), "purchaseStart" + queryParameter4);
                    c8729a0M35777R.mo32916c(queryParameter4, uri, strM36087k, abstractActivityC2931a, C1328z1.this.f5703y0, new Runnable() { // from class: bh.a2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5104a.m7041e();
                        }
                    });
                } else if (C1336h.m7066a().mo7382s3()) {
                    IAPPurchaseManager.nativeSetMetricsPurchaseType(IAPPurchaseManager.f11930l);
                    try {
                        queryParameter2 = uri.getQueryParameter("paymentSessionId");
                    } catch (NullPointerException unused3) {
                        C9721q.m38948h("rbx.purchaseflow", "NullPointerException thrown while parsing paymentSession parameter for purchase url");
                        queryParameter2 = BuildConfig.FLAVOR;
                    } catch (UnsupportedOperationException unused4) {
                        C9721q.m38948h("rbx.purchaseflow", "UnsupportedOperationException thrown while parsing paymentSession parameter for purchase url");
                        queryParameter2 = BuildConfig.FLAVOR;
                    }
                    C8752m c8752mM35902F0 = C8752m.m35902F0(abstractActivityC2931a);
                    c8752mM35902F0.mo32922i(null);
                    c8752mM35902F0.mo32924k(true);
                    IAPPurchaseManager.nativeSetPaymentsProtocolIsInApp(true);
                    IAPPurchaseManager.nativeSetPaymentSessionId(queryParameter2);
                    IAPPurchaseManager.nativeSetProviderCurrencyCode(c8752mM35902F0.mo32918e(queryParameter4));
                    IAPPurchaseManager.nativeBeginPaymentsProtocolPurchase(queryParameter4);
                } else {
                    C8752m c8752mM35902F1 = C8752m.m35902F0(abstractActivityC2931a);
                    if (c8752mM35902F1 == null) {
                        try {
                            C1328z1.this.m7010D2().m15330T(C1303r0.f5387F1);
                        } catch (C1315v0 unused5) {
                            C1328z1.m6977U2();
                        }
                    } else {
                        C1312u0.m6891d(C1328z1.this.mo7012F2(), "purchaseStart" + queryParameter4);
                        try {
                            queryParameter = uri.getQueryParameter("recurring");
                        } catch (NullPointerException unused6) {
                            C9721q.m38948h("rbx.purchaseflow", "NullPointerException thrown while parsing recurring parameter for purchase url");
                            queryParameter = null;
                        } catch (UnsupportedOperationException unused7) {
                            C9721q.m38948h("rbx.purchaseflow", "UnsupportedOperationException thrown while parsing recurring parameter for purchase url");
                            queryParameter = null;
                        }
                        boolean zBooleanValue = Boolean.valueOf(queryParameter).booleanValue();
                        try {
                            queryParameter3 = uri.getQueryParameter("paymentSessionId");
                        } catch (NullPointerException unused8) {
                            C9721q.m38948h("rbx.purchaseflow", "NullPointerException thrown while parsing paymentSession parameter for purchase url");
                        } catch (UnsupportedOperationException unused9) {
                            C9721q.m38948h("rbx.purchaseflow", "UnsupportedOperationException thrown while parsing paymentSession parameter for purchase url");
                        }
                        if (!c8752mM35902F1.mo32925l(strM36087k, queryParameter4, abstractActivityC2931a, C1328z1.this.f5703y0, zBooleanValue, queryParameter3)) {
                            try {
                                C1328z1.this.m7010D2().m15330T(C1303r0.f5372A1);
                            } catch (C1315v0 unused10) {
                                C1328z1.m6977U2();
                            }
                        }
                    }
                }
            } else if (C1336h.m7066a().mo7136J5()) {
                if (C1336h.m7066a().mo7251a3()) {
                    C9709e0.m38918c(uri, "paymentSessionId");
                } else {
                    try {
                        uri.getQueryParameter("paymentSessionId");
                    } catch (NullPointerException unused11) {
                        C9721q.m38948h("rbx.purchaseflow", "NullPointerException thrown while parsing paymentSession parameter for purchase url");
                    } catch (UnsupportedOperationException e10) {
                        C9721q.m38946f("rbx.purchaseflow", "UnsupportedOperationException thrown while parsing paymentSession parameter for purchase url " + str, e10);
                    }
                }
                C10280b.m41188a(abstractActivityC2931a);
                try {
                    C1328z1.this.m7010D2().m15330T(C1303r0.f5375B1);
                } catch (C1315v0 unused12) {
                    C1328z1.m6977U2();
                }
            } else {
                C9721q.m38948h("rbx.purchaseflow", "RobloxWebFragment to start an in-app purchase. Username = " + strM36087k);
                C10279a.m41187a(abstractActivityC2931a);
                try {
                    C1328z1.this.m7010D2().m15330T(C1303r0.f5387F1);
                } catch (C1315v0 unused13) {
                    C1328z1.m6977U2();
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ void m7041e() {
            try {
                C1328z1.this.m7010D2().m15330T(C1303r0.f5372A1);
            } catch (C1315v0 unused) {
                C1328z1.m6977U2();
            }
        }

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ void m7042f(ActivityC4929v activityC4929v, String str, WebView webView) {
            if (activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
                return;
            }
            C1328z1.this.f5684f0.setText(str);
            webView.loadUrl(str);
        }

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ void m7043g(String str, final String str2, final ActivityC4929v activityC4929v, final WebView webView, boolean z10) {
            if (!z10) {
                if (str != null) {
                    C13298g.m50776G().m50802o(str, "success", "handled_in_webview");
                }
                if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                    C1328z1.this.m6979a3(str2);
                    return;
                } else {
                    activityC4929v.runOnUiThread(new Runnable() { // from class: bh.c2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5139a.m7042f(activityC4929v, str2, webView);
                        }
                    });
                    return;
                }
            }
            C13298g c13298gM50776G = C13298g.m50776G();
            if (str == null) {
                str = c13298gM50776G.m50798k(str2, "android_webview");
            }
            if (str == null || str.isEmpty()) {
                C8426c.m34652d().m34659j(C1328z1.this.new g());
                C13298g.m50776G().m50795h(str2, "android_webview", false);
                C13298g.m50776G().m50800m(str2);
            } else {
                c13298gM50776G.m50782A(str2, "android_webview", false);
                C8426c.m34652d().m34659j(C1328z1.this.new g());
                c13298gM50776G.m50799l(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
            C3871h.m19797j().m19802n(C1250b1.m6788g());
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C1328z1.this.f5686h0.setRefreshing(false);
            C9721q.m38948h("rbx.web", "onPageFinished. url=" + str);
            C1328z1.this.m7025X2(str);
            if (C1336h.m7066a().mo7215V1()) {
                C3871h.m19797j().m19802n(C1250b1.m6788g());
            }
            if (C1336h.m7066a().mo7353o2() && !webView.hasFocus()) {
                webView.requestFocus();
            }
            if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                this.f5712a = null;
            }
            if (C3854m.m19633b().m19634a(str)) {
                C1328z1.this.f5685g0.reload();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C9721q.m38948h("rbx.web", "-> " + str);
            C1328z1.this.m7024W2(str);
            C1328z1.this.f5686h0.setRefreshing(true);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (!DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                return m7040d(webView, webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
            }
            String string = webResourceRequest.getUrl().toString();
            if (!string.equals(this.f5712a) || webResourceRequest.hasGesture()) {
                this.f5712a = string;
                return m7040d(webView, string, webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
            }
            C9721q.m38948h("rbx.web", "Skipping duplicate shouldOverrideUrlLoading call for URL: " + string);
            return true;
        }
    }

    /* JADX INFO: renamed from: C2 */
    private void m6970C2(final String str, boolean z10) {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing() || activityC4929vM23516p.isDestroyed()) {
            return;
        }
        activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5640a.m6976N2(activityC4929vM23516p, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H2 */
    public boolean m6971H2(String str) {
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
        try {
            m7010D2().m15328K1(C1303r0.f5425U, 1);
        } catch (C1315v0 unused) {
            m6977U2();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I2 */
    public void m6972I2() {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.s1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5522a.m7017O2(activityC4929vM23516p);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K2 */
    public /* synthetic */ void m6973K2(ActivityC4929v activityC4929v, DialogInterface dialogInterface) {
        if (TextUtils.isEmpty(this.f5685g0.getUrl())) {
            activityC4929v.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L2 */
    public /* synthetic */ void m6974L2(final ActivityC4929v activityC4929v, final String str) {
        new DialogInterfaceC0220a.a(activityC4929v).m787d(false).m799p(C1303r0.f5492s0).m790g(C1303r0.f5489r0).m792i(C1303r0.f5488r, null).m796m(C1303r0.f5491s, new DialogInterface.OnClickListener() { // from class: bh.w1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                ActivityC4929v activityC4929v2 = activityC4929v;
                String str2 = str;
                new C13292a("rbx.web").m50770e(activityC4929v2, str2, str2);
            }
        }).m794k(new DialogInterface.OnDismissListener() { // from class: bh.x1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f5658a.m6973K2(activityC4929v, dialogInterface);
            }
        }).m801r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M2 */
    public /* synthetic */ void m6975M2(ActivityC4929v activityC4929v, AbstractC8101p abstractC8101p) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        m6972I2();
        m6986e3(abstractC8101p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N2 */
    public /* synthetic */ void m6976N2(ActivityC4929v activityC4929v, String str) {
        if (activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        this.f5684f0.setText(str);
        this.f5685g0.loadUrl(str);
    }

    /* JADX INFO: renamed from: U2 */
    public static void m6977U2() {
        C9721q.m38951k("roblox.app", "The activity containing this fragment must be of type RobloxActivity!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V2 */
    public boolean m6978V2(String str) {
        C6210b c6210b = new C6210b("rbx.web");
        if (!c6210b.m26898b(str)) {
            return false;
        }
        c6210b.m26897a(m23516p(), str, str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a3 */
    public void m6979a3(final String str) {
        DomainAllowListChecker domainAllowListChecker = DomainAllowListChecker.f12797a;
        if (domainAllowListChecker.isKnownTrustedDomain(str, this.f5702x0)) {
            m6970C2(str, false);
        } else {
            domainAllowListChecker.checkDomainAllowList(str, this.f5702x0, new DomainAllowListChecker.Callback() { // from class: bh.t1
                @Override // com.roblox.protocols.webview.DomainAllowListChecker.Callback
                public final void onResult(DomainAllowListChecker.EnumC3155a enumC3155a) {
                    this.f5636a.m7019P2(str, enumC3155a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c3 */
    public void m6982c3(String str, boolean z10) {
        if (str.contains("sponsored")) {
            this.f5685g0.getSettings().setBuiltInZoomControls(z10);
        } else {
            this.f5685g0.getSettings().setBuiltInZoomControls(!z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d3 */
    public void m6984d3() {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.y1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5674a.m7022S2(activityC4929vM23516p);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e3 */
    private void m6986e3(AbstractC8101p abstractC8101p) {
        boolean zContains;
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null) {
            return;
        }
        if (C1336h.m7066a().mo7363p5()) {
            zContains = C1336h.m7066a().mo7187R0().contains(((InterfaceC8095j) abstractC8101p).mo32912a());
        } else {
            zContains = false;
        }
        C9721q.m38942b("rbx.web", "isBonusItemEnabled = " + zContains);
        CharSequence charSequenceMo32935c = abstractC8101p.mo32935c(activityC4929vM23516p);
        if (abstractC8101p.mo32937f()) {
            m7005y2(charSequenceMo32935c);
            return;
        }
        try {
            if (!zContains) {
                m7010D2().m15331V(charSequenceMo32935c.toString());
                return;
            }
            m7010D2().m15323F1(m23494d0(C1303r0.f5381D1), m23494d0(C1303r0.f5384E1));
        } catch (C1315v0 unused) {
            m6977U2();
        }
    }

    /* JADX INFO: renamed from: o2 */
    public static /* bridge */ /* synthetic */ h m6996o2(C1328z1 c1328z1) {
        c1328z1.getClass();
        return null;
    }

    /* JADX INFO: renamed from: w2 */
    private void m7004w2(final String str) {
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null || activityC4929vM23516p.isFinishing() || activityC4929vM23516p.isDestroyed()) {
            return;
        }
        activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5651a.m6974L2(activityC4929vM23516p, str);
            }
        });
    }

    /* JADX INFO: renamed from: y2 */
    private synchronized void m7005y2(CharSequence charSequence) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null) {
            return;
        }
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = new DialogInterfaceC0220a.a(activityC4929vM23516p).m784a();
        TextView textView = new TextView(activityC4929vM23516p);
        String string = activityC4929vM23516p.getString(C1303r0.f5429W);
        int iIndexOf = charSequence.toString().indexOf(string);
        C10059b.m40153b(textView, charSequence.toString(), new C10060c(activityC4929vM23516p, null, string, iIndexOf, iIndexOf + string.length()));
        textView.setTextSize(20.0f);
        textView.setEllipsize(null);
        dialogInterfaceC0220aM784a.m783w(textView, 150, 100, 150, 100);
        dialogInterfaceC0220aM784a.setCanceledOnTouchOutside(true);
        try {
            dialogInterfaceC0220aM784a.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* JADX INFO: renamed from: z2 */
    private ProgressDialog m7006z2(Context context, String str, String str2) {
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
    /* JADX INFO: renamed from: A0 */
    public void mo7007A0(int i10, int i11, Intent intent) {
        if (i10 == 20123) {
            if (i11 == -1) {
                this.f5695q0.onReceiveValue(new Uri[]{intent.getData()});
            } else {
                C9721q.m38948h("rbx.web", "Result of file chooser invalid.");
                this.f5695q0.onReceiveValue(null);
            }
        }
    }

    /* JADX INFO: renamed from: A2 */
    public C10278b m7008A2() {
        C10278b c10277a = this.f5696r0 ? new C10277a(mo17065v()) : new C10278b(mo17065v());
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19756A(C1250b1.m6747O());
        }
        return c10277a;
    }

    /* JADX INFO: renamed from: B2 */
    public void m7009B2() {
        if (m23516p() != null) {
            m23516p().m23624l1().m23312a1();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: D2 */
    public AbstractActivityC2931a m7010D2() throws C1315v0 {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2931a) {
            return (AbstractActivityC2931a) activityC4929vM23516p;
        }
        throw new C1315v0();
    }

    /* JADX INFO: renamed from: E2 */
    public boolean m7011E2(String str, boolean z10) {
        Bundle bundleM23527t = m23527t();
        return bundleM23527t != null ? bundleM23527t.getBoolean(str, z10) : z10;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        C1344b.m7474a().m34663n(this);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            String string = bundleM23527t.getString("DEFAULT_URL", null);
            C9721q.m38942b("rbx.web", "onCreate: default-URL = " + string + ".");
            if (string != null) {
                this.f5690l0 = string;
                if (this.f5687i0 == null) {
                    this.f5687i0 = string;
                    if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                        this.f5702x0 = string;
                    }
                }
            }
            this.f5691m0 = bundleM23527t.getString("WEB_VIEW_TAG", null);
            this.f5696r0 = bundleM23527t.getBoolean("USE_APP_HYBRID");
        }
    }

    /* JADX INFO: renamed from: F2 */
    public String mo7012F2() {
        return "undefinedWebContext";
    }

    /* JADX INFO: renamed from: G2 */
    public boolean m7013G2() {
        C10278b c10278b = this.f5685g0;
        if (c10278b == null || !c10278b.canGoBack()) {
            return false;
        }
        m6982c3(this.f5685g0.getUrl(), false);
        this.f5685g0.goBack();
        return true;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10 = C1336h.m7066a().mo7124I0() && m7011E2("hideNativeHeader", false);
        this.f5697s0 = z10;
        View viewInflate = layoutInflater.inflate(z10 ? C1294o0.f5340n : C1294o0.f5339m, viewGroup, false);
        if (C1336h.m7066a().mo7127I3() && !this.f5697s0) {
            C11708g.m45370b(viewInflate);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(C1291n0.f5288l0);
        this.f5684f0 = (TextView) viewInflate.findViewById(C1291n0.f5312x0);
        i iVar = new i();
        this.f5685g0 = m7008A2();
        if (C1336h.m7066a().mo7360p2()) {
            this.f5685g0.setCommandListener(new C1323y());
        }
        viewGroup2.addView(this.f5685g0, new ViewGroup.LayoutParams(-1, -1));
        this.f5685g0.setTag(this.f5691m0);
        this.f5685g0.setWebViewClient(iVar);
        this.f5685g0.getSettings().setSupportMultipleWindows(true);
        this.f5685g0.setWebChromeClient(new a());
        this.f5685g0.getSettings().setJavaScriptEnabled(true);
        this.f5685g0.getSettings().setDomStorageEnabled(true);
        this.f5685g0.getSettings().setUserAgentString(C1250b1.m6773a1());
        this.f5685g0.getSettings().setCacheMode(-1);
        this.f5685g0.setHorizontalScrollBarEnabled(false);
        this.f5685g0.setVerticalScrollBarEnabled(false);
        if (C12588b.m48187a()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (this.f5687i0 != null) {
            if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
                m6979a3(this.f5687i0);
            } else {
                this.f5685g0.loadUrl(this.f5687i0);
            }
            this.f5687i0 = null;
        }
        C8607d c8607d = (C8607d) viewInflate.findViewById(C1291n0.f5288l0);
        this.f5686h0 = c8607d;
        c8607d.setOnRefreshListener(this);
        C8607d c8607d2 = this.f5686h0;
        int i10 = C1282k0.f5183b;
        int i11 = C1282k0.f5196o;
        c8607d2.setColorSchemeResources(i10, i10, i11, i11);
        this.f5693o0 = (FrameLayout) viewInflate.findViewById(C1291n0.f5290m0);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            this.f5688j0 = bundleM23527t.getInt("dialogHeight", 0);
            this.f5689k0 = bundleM23527t.getInt("dialogWidth", 0);
            if (!bundleM23527t.getBoolean("enablePullToRefresh", true)) {
                this.f5686h0.setEnabled(false);
            }
            this.f5694p0 = bundleM23527t.getBoolean("USING_LOGIN_WEB_URL", false);
            this.f5700v0 = bundleM23527t.getBoolean("VISIBLE", true);
            this.f5699u0 = bundleM23527t.getBoolean("BACK_NAVIGATION_DISABLED", false);
        }
        try {
            m7010D2().m15188N1();
        } catch (C1315v0 unused) {
            m6977U2();
        }
        this.f5685g0.mo41181h();
        if (this.f5697s0) {
            m7028b3(viewInflate);
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: J2 */
    public boolean m7014J2() {
        return this.f5699u0;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: K0 */
    public void mo7015K0() {
        C1344b.m7474a().m34665p(this);
        super.mo7015K0();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        super.mo7016M0();
        this.f5685g0.mo41182i();
    }

    /* JADX INFO: renamed from: O2 */
    public final /* synthetic */ void m7017O2(ActivityC4929v activityC4929v) {
        ProgressDialog progressDialog;
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed() || (progressDialog = this.f5692n0) == null || !progressDialog.isShowing()) {
            return;
        }
        this.f5692n0.dismiss();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: P0 */
    public void mo7018P0(boolean z10) {
        super.mo7018P0(z10);
        if (z10 || !C3854m.m19633b().m19634a(this.f5685g0.getUrl())) {
            return;
        }
        this.f5685g0.reload();
    }

    /* JADX INFO: renamed from: P2 */
    public final /* synthetic */ void m7019P2(String str, DomainAllowListChecker.EnumC3155a enumC3155a) {
        int i10 = f.f5710a[enumC3155a.ordinal()];
        if (i10 == 1) {
            m6970C2(str, false);
            return;
        }
        if (i10 == 2) {
            m6970C2(str, true);
        } else if (i10 == 3 || i10 == 4) {
            m7004w2(str);
        }
    }

    /* JADX INFO: renamed from: Q2 */
    public final /* synthetic */ void m7020Q2(View view) {
        m7009B2();
    }

    /* JADX INFO: renamed from: R2 */
    public final /* synthetic */ WindowInsetsCompat m7021R2(int i10, View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5698t0.getLayoutParams();
        layoutParams.topMargin = i10 + insets.top;
        this.f5698t0.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: S2 */
    public final /* synthetic */ void m7022S2(ActivityC4929v activityC4929v) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        if (this.f5692n0 == null) {
            this.f5692n0 = m7006z2(activityC4929v, null, m23494d0(C1303r0.f5415P));
        }
        this.f5692n0.show();
    }

    /* JADX INFO: renamed from: T2 */
    public void m7023T2(String str) {
        C4271u0.m20976w(mo7031g3(), str);
        if (this.f5685g0 == null) {
            this.f5687i0 = str;
        } else if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
            m6979a3(str);
        } else {
            this.f5685g0.loadUrl(str);
        }
        if (DomainAllowListChecker.f12797a.enableDomainAllowListChecker()) {
            this.f5702x0 = str;
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        C10278b c10278b = this.f5685g0;
        if (c10278b != null) {
            c10278b.onPause();
        }
    }

    /* JADX INFO: renamed from: W2 */
    public void m7024W2(String str) {
    }

    /* JADX INFO: renamed from: X2 */
    public void m7025X2(String str) {
    }

    /* JADX INFO: renamed from: Y2 */
    public void m7026Y2(WebView webView, int i10) {
    }

    /* JADX INFO: renamed from: Z2 */
    public final int m7027Z2(EnumC1675a enumC1675a) {
        int iM30983c;
        boolean z10 = enumC1675a == EnumC1675a.DARK;
        AndroidColorToken androidColorTokenMo48254b = this.f5701w0.mo48254b("Surface.Surface_0");
        if (androidColorTokenMo48254b != null) {
            iM30983c = z10 ? androidColorTokenMo48254b.getDark() : androidColorTokenMo48254b.getLight();
        } else {
            iM30983c = z10 ? C7418b.m30983c(mo17065v(), C1282k0.f5188g) : C7418b.m30983c(mo17065v(), C1282k0.f5196o);
        }
        return C0339c.m1924l(iM30983c, 235);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        C10278b c10278b = this.f5685g0;
        if (c10278b != null) {
            c10278b.onResume();
        }
    }

    /* JADX INFO: renamed from: b3 */
    public void m7028b3(View view) {
        ImageView imageView = (ImageView) view.findViewById(C1291n0.f5242D);
        this.f5698t0 = imageView;
        if (!this.f5697s0 || imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        this.f5698t0.setImageResource(new RobloxToolbar.C2949c().mo15430a(C8770c.m36077c().m36083g()));
        this.f5698t0.setOnClickListener(new View.OnClickListener() { // from class: bh.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5367a.m7020Q2(view2);
            }
        });
        m7030f3(C8770c.m36077c().m36083g());
        final int i10 = (int) (m23471S().getDisplayMetrics().density * 10.0f);
        C0400o0.m2222A0(view, new InterfaceC0419y() { // from class: bh.r1
            @Override // androidx.core.view.InterfaceC0419y
            /* JADX INFO: renamed from: J */
            public final WindowInsetsCompat mo1838J(View view2, WindowInsetsCompat windowInsetsCompat) {
                return this.f5515a.m7021R2(i10, view2, windowInsetsCompat);
            }
        });
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
    }

    @Override // p302n5.C8607d.j
    /* JADX INFO: renamed from: e */
    public void mo7029e() {
        if (m23516p() != null) {
            if (((AbstractActivityC2931a) m23516p()).m15188N1()) {
                this.f5686h0.setRefreshing(false);
            } else {
                this.f5685g0.reload();
            }
        }
    }

    /* JADX INFO: renamed from: f3 */
    public void m7030f3(EnumC1675a enumC1675a) {
        if (this.f5698t0 == null) {
            return;
        }
        int iM7027Z2 = m7027Z2(enumC1675a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(iM7027Z2);
        this.f5698t0.setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: g3 */
    public C4271u0.b mo7031g3() {
        return C4271u0.b.WEB_FRAGMENT;
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onEmitRbHybridEvent(C1343a c1343a) {
        if (this.f5685g0 != null) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x2 */
    public void mo7032x2(final AbstractC8101p abstractC8101p) {
        if (C1336h.m7066a().mo7401v1() && (abstractC8101p instanceof InterfaceC8095j)) {
            InterfaceC8095j interfaceC8095j = (InterfaceC8095j) abstractC8101p;
            String strMo32913b = interfaceC8095j.mo32913b();
            if (!strMo32913b.isEmpty()) {
                NativeGLInterface.nativeMarketplacePurchaseFinished(abstractC8101p.mo32936d(), interfaceC8095j.mo32912a().toString(), strMo32913b);
            }
        }
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: bh.p1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5362a.m6975M2(activityC4929vM23516p, abstractC8101p);
                }
            });
        }
    }
}
