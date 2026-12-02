package p078di;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1303r0;
import bi.C1336h;
import bm.C1345a;
import cm.EnumC1675a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.ActivityNativeMain;
import com.roblox.client.C2943c;
import com.roblox.client.components.RobloxToolbar;
import com.roblox.client.startup.MainGameActivity;
import fj.C5224d;
import fj.C5225e;
import fj.C5226f;
import fj.C5227g;
import fj.C5229i;
import java.net.URI;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p104eh.C4271u0;
import p121f4.ActivityC4929v;
import p309nh.C8723h;
import p311nk.C8770c;
import p340ok.C9721q;
import p593yh.C13262a;
import p593yh.C13270i;
import p594yi.C13274b;
import p594yi.C13280h;

/* JADX INFO: renamed from: di.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3845d extends C2943c {

    /* JADX INFO: renamed from: A1 */
    public C5226f f16111A1;

    /* JADX INFO: renamed from: B1 */
    public C5229i f16112B1;

    /* JADX INFO: renamed from: C1 */
    public ProgressDialog f16113C1;

    /* JADX INFO: renamed from: j1 */
    public String f16117j1;

    /* JADX INFO: renamed from: k1 */
    public boolean f16118k1;

    /* JADX INFO: renamed from: n1 */
    public JSONObject f16121n1;

    /* JADX INFO: renamed from: o1 */
    public boolean f16122o1;

    /* JADX INFO: renamed from: p1 */
    public RobloxToolbar f16123p1;

    /* JADX INFO: renamed from: q1 */
    public ImageView f16124q1;

    /* JADX INFO: renamed from: r1 */
    public RobloxToolbar.C2949c f16125r1;

    /* JADX INFO: renamed from: s1 */
    public C5224d f16126s1;

    /* JADX INFO: renamed from: t1 */
    public Menu f16127t1;

    /* JADX INFO: renamed from: g1 */
    public String f16114g1 = null;

    /* JADX INFO: renamed from: h1 */
    public boolean f16115h1 = false;

    /* JADX INFO: renamed from: i1 */
    public int f16116i1 = -1;

    /* JADX INFO: renamed from: l1 */
    public boolean f16119l1 = false;

    /* JADX INFO: renamed from: m1 */
    public boolean f16120m1 = false;

    /* JADX INFO: renamed from: u1 */
    public boolean f16128u1 = false;

    /* JADX INFO: renamed from: v1 */
    public boolean f16129v1 = false;

    /* JADX INFO: renamed from: w1 */
    public boolean f16130w1 = false;

    /* JADX INFO: renamed from: x1 */
    public boolean f16131x1 = true;

    /* JADX INFO: renamed from: y1 */
    public boolean f16132y1 = false;

    /* JADX INFO: renamed from: z1 */
    public View f16133z1 = null;

    /* JADX INFO: renamed from: di.d$a */
    public class a implements C13280h.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f16134a;

        public a(Activity activity) {
            this.f16134a = activity;
        }

        @Override // p594yi.C13280h.c
        /* JADX INFO: renamed from: a */
        public void mo19614a(boolean z10) {
            C9721q.m38949i("rbx.locale", "onAppLanguageChangeEvent(), Api call to get locale values");
            Activity activity = this.f16134a;
            if (activity == null || !activity.isFinishing()) {
                C3845d.this.m19600O3();
                if (z10) {
                    if (C1336h.m7066a().mo7174P1() && C1336h.m7066a().mo7078B3() && (this.f16134a instanceof MainGameActivity)) {
                        C13274b.m50707f().m50725u(this.f16134a);
                        return;
                    }
                    this.f16134a.recreate();
                    Activity activity2 = this.f16134a;
                    if (activity2 instanceof ActivityNativeMain) {
                        return;
                    }
                    activity2.finish();
                }
            }
        }
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: D3 */
    public void mo6964D3(boolean z10) {
        super.mo6964D3(z10);
        View view = this.f16133z1;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            this.f16116i1 = bundleM23527t.getInt("TITLE_ID", -1);
            this.f16117j1 = bundleM23527t.getString("TITLE_STRING");
            this.f16114g1 = bundleM23527t.getString("REPORTING_TAB_NAME");
            this.f16115h1 = bundleM23527t.getBoolean("HAS_PARENT");
            this.f16119l1 = bundleM23527t.getBoolean("HIDE_ACCESSORY_BUTTONS");
            this.f16118k1 = bundleM23527t.getBoolean("SHOW_DOMAIN_AS_TITLE");
            this.f16122o1 = bundleM23527t.getBoolean("CLOSE_FRAGMENT_ON_RESTORED");
            this.f16120m1 = bundleM23527t.getBoolean("hideNativeHeader", false);
            boolean z10 = bundleM23527t.getBoolean("BACK_NAVIGATION_DISABLED", true);
            this.f16131x1 = z10;
            if (z10) {
                this.f16128u1 = false;
                m15355A3(true);
            }
            try {
                this.f16121n1 = new JSONObject(bundleM23527t.getString("SEARCH_PARAMS", null));
            } catch (NullPointerException | JSONException unused) {
            }
        }
        if (bundle != null && this.f16122o1) {
            C9721q.m38948h("rbx.web", "onCreate: ... Closing this web fragment on restored.");
            ActivityC4929v activityC4929vM23516p = m23516p();
            if (activityC4929vM23516p != null) {
                activityC4929vM23516p.m23624l1().m23348r().mo23084m(this).mo23080h();
            }
        }
        if (this.f16121n1 == null) {
            this.f16121n1 = new JSONObject();
        }
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: H3 */
    public void mo6965H3(C1345a c1345a) {
        super.mo6965H3(c1345a);
        String str = c1345a.f5756b;
        if (str != null) {
            this.f16123p1.setTitle(str);
        }
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: I3 */
    public C4271u0.b mo6839I3() {
        return C4271u0.b.GENERIC_WEB_FRAGMENT;
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = (LinearLayout) layoutInflater.inflate(C1294o0.f5325E, viewGroup, false);
        this.f16125r1 = new RobloxToolbar.C2949c();
        RobloxToolbar robloxToolbar = (RobloxToolbar) linearLayout.findViewById(C1291n0.f5294o0);
        this.f16123p1 = robloxToolbar;
        if (this.f16120m1) {
            robloxToolbar.setVisibility(8);
        } else {
            robloxToolbar.m15429h0(new View.OnClickListener() { // from class: di.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f16108a.m19602Q3(view);
                }
            });
            this.f16123p1.setCloseButtonGravity(8388627);
        }
        FrameLayout frameLayout = (FrameLayout) linearLayout.findViewById(C1291n0.f5279h);
        frameLayout.addView(super.mo6840J0(layoutInflater, frameLayout, bundle));
        if (this.f16120m1) {
            ImageView imageView = (ImageView) linearLayout.findViewById(C1291n0.f5242D);
            this.f16124q1 = imageView;
            imageView.setVisibility(0);
            this.f16124q1.setImageResource(this.f16125r1.mo15430a(C8770c.m36077c().m36083g()));
            this.f16124q1.setOnClickListener(new View.OnClickListener() { // from class: di.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f16109a.m19603R3(view);
                }
            });
        }
        m19609X3(this.f16123p1.getMenu(), m23448H1().getMenuInflater());
        this.f16133z1 = linearLayout;
        if (!this.f11604X0) {
            mo6964D3(false);
        }
        return linearLayout;
    }

    @Override // com.roblox.client.C2943c, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        m19600O3();
        super.mo7016M0();
    }

    /* JADX INFO: renamed from: N3 */
    public final ProgressDialog m19599N3(Context context, String str) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle((CharSequence) null);
        progressDialog.setMessage(str);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setOnCancelListener(null);
        return progressDialog;
    }

    /* JADX INFO: renamed from: O3 */
    public final void m19600O3() {
        ProgressDialog progressDialog = this.f16113C1;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f16113C1.dismiss();
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: P0 */
    public void mo7018P0(boolean z10) {
        if (!z10) {
            this.f16132y1 = false;
        }
        super.mo7018P0(z10);
        if (z10) {
            return;
        }
        m19611Z3();
    }

    /* JADX INFO: renamed from: P3 */
    public void m19601P3(Menu menu, MenuInflater menuInflater) {
        C5224d c5224d = new C5224d(this);
        this.f16126s1 = c5224d;
        c5224d.m24249d(menu, menuInflater);
    }

    /* JADX INFO: renamed from: Q3 */
    public final /* synthetic */ void m19602Q3(View view) {
        m19606U3(C4271u0.a.CLOSE_BUTTON);
    }

    /* JADX INFO: renamed from: R3 */
    public final /* synthetic */ void m19603R3(View view) {
        m19606U3(C4271u0.a.CLOSE_BUTTON);
    }

    /* JADX INFO: renamed from: S3 */
    public final /* synthetic */ void m19604S3(View view) {
        boolean zMo15368e3 = !this.f16131x1 ? mo15368e3() : false;
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (zMo15368e3 || activityC4929vM23516p == null) {
            return;
        }
        activityC4929vM23516p.onBackPressed();
    }

    /* JADX INFO: renamed from: T3 */
    public void m19605T3(Activity activity, C13280h c13280h, C13280h.c cVar) {
        c13280h.m50748b(activity, true, cVar);
    }

    /* JADX INFO: renamed from: U3 */
    public void m19606U3(C4271u0.a aVar) {
        if (!this.f16132y1) {
            this.f16132y1 = true;
            C4271u0.m20970q(aVar);
        }
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: V3 */
    public void m19607V3(String str) {
        if (this.f16130w1) {
            return;
        }
        this.f16130w1 = true;
        C4271u0.m20971r(str);
    }

    /* JADX INFO: renamed from: W3 */
    public final void m19608W3(String str) {
        String string = BuildConfig.FLAVOR;
        try {
            URI uri = new URI(str);
            boolean zEqualsIgnoreCase = uri.getScheme().equalsIgnoreCase("https");
            String host = uri.getHost();
            if (host.startsWith("www.")) {
                host = host.substring(4);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zEqualsIgnoreCase ? "🔒 " : BuildConfig.FLAVOR);
            sb2.append(host);
            string = sb2.toString();
        } catch (Exception e10) {
            C9721q.m38946f("rbx.web", "Failed to parse domain for title", e10);
        }
        this.f16123p1.setTitle(string);
    }

    /* JADX INFO: renamed from: X3 */
    public void m19609X3(Menu menu, MenuInflater menuInflater) {
        this.f16127t1 = menu;
        if (this.f16119l1) {
            if (this.f16121n1.length() > 0) {
                m19610Y3(menu, menuInflater, 54);
            }
        } else {
            m19610Y3(menu, menuInflater, 34);
            new C5225e(this, this.f16114g1).m24258e(menu, menuInflater);
            m19601P3(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: Y3 */
    public void m19610Y3(Menu menu, MenuInflater menuInflater, int i10) {
        String strOptString = this.f16121n1.optString("searchType", null);
        if (strOptString != null) {
            this.f16112B1 = new C5227g(this, strOptString);
        }
        if (this.f16112B1 == null) {
            this.f16112B1 = new C5229i(this);
        }
        C5226f c5226f = new C5226f(this);
        this.f16111A1 = c5226f;
        c5226f.m24274n(menu);
        this.f16111A1.m24276p(this.f16123p1);
        this.f16111A1.m24275o(this.f16112B1);
        this.f16111A1.m24271k(menu, menuInflater);
        C8723h.m35748a(this.f16123p1, mo17065v(), C1291n0.f5269c, i10);
    }

    /* JADX INFO: renamed from: Z3 */
    public final void m19611Z3() {
        C5224d c5224d = this.f16126s1;
        if (c5224d != null) {
            c5224d.m24255j();
        }
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        m19611Z3();
        this.f16132y1 = false;
    }

    /* JADX INFO: renamed from: a4 */
    public final void m19612a4(String str) {
        C5229i c5229i;
        if (this.f16111A1 == null || (c5229i = this.f16112B1) == null) {
            return;
        }
        c5229i.m24288f(str);
        this.f16111A1.m24278r();
    }

    /* JADX INFO: renamed from: b4 */
    public final void m19613b4(boolean z10) {
        if (this.f16131x1 || this.f16128u1 == z10) {
            return;
        }
        this.f16128u1 = z10;
        this.f16123p1.setNavigationOnClickListener(z10 ? new View.OnClickListener() { // from class: di.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16110a.m19604S3(view);
            }
        } : null);
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        C8426c.m34652d().m34663n(this);
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        if (m23533v0() && !this.f16132y1) {
            C4271u0.m20970q(C4271u0.a.PROGRAMMATIC);
        }
        C8426c.m34652d().m34665p(this);
        super.mo6836d1();
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: e3 */
    public boolean mo15368e3() {
        if (this.f16132y1) {
            return false;
        }
        return super.mo15368e3();
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        ImageView imageView;
        this.f16123p1.mo6937g0(enumC1675a);
        if (this.f16120m1 && (imageView = this.f16124q1) != null) {
            imageView.setImageResource(this.f16125r1.mo15430a(enumC1675a));
        }
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            Menu menu = this.f16123p1.getMenu();
            menu.clear();
            m19609X3(menu, activityC4929vM23516p.getMenuInflater());
        }
        super.mo6937g0(enumC1675a);
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onAppLocaleChangeEvent(C13262a c13262a) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            ProgressDialog progressDialogM19599N3 = m19599N3(activityC4929vM23516p, m23494d0(C1303r0.f5400K));
            this.f16113C1 = progressDialogM19599N3;
            progressDialogM19599N3.show();
            m19605T3(activityC4929vM23516p, new C13280h(), new a(activityC4929vM23516p));
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onUnreadNotificationCountEvent(C13270i c13270i) {
        new StringBuilder().append("GWF.onUnreadNotificationCountEvent() ");
        throw null;
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: t3 */
    public void mo15383t3(String str) {
        this.f16129v1 = false;
        if (this.f16118k1) {
            m19608W3(str);
        }
        m19612a4(str);
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: u3 */
    public void mo15384u3() {
        this.f16129v1 = true;
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: v3 */
    public void mo15385v3(String str) {
        if (this.f16129v1 || !m23538x0()) {
            return;
        }
        m19607V3(str);
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: x3 */
    public void mo15387x3(WebView webView, int i10) {
        super.mo15387x3(webView, i10);
        m19613b4(webView.canGoBack());
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
        if (this.f16118k1) {
            return;
        }
        String str = this.f16117j1;
        if (str != null) {
            this.f16123p1.setTitle(str);
            return;
        }
        int i10 = this.f16116i1;
        if (i10 == -1) {
            this.f16123p1.setTitle(C1303r0.f5506x);
        } else {
            this.f16123p1.setTitle(i10);
        }
    }
}
