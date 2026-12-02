package p105ei;

import ai.C0186b;
import android.text.TextUtils;
import bh.C1250b1;
import bh.C1259d2;
import bh.C1299q;
import bh.C1324y0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.RobloxApplication;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.FlagCacheUtils;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.OnAppBridgeNotificationListener;
import dj.C3856b;
import dj.C3862h;
import fj.C5222b;
import fj.C5223c;
import fj.C5224d;
import fj.C5225e;
import hk.InterfaceC6211c;
import li.C7581i;
import mw.C8426c;
import org.json.JSONException;
import org.json.JSONObject;
import p079dl.C3873j;
import p104eh.C4250k;
import p121f4.ActivityC4929v;
import p133fh.C5217a;
import p200ik.C6560k0;
import p340ok.C9721q;
import p392qm.C10284a;
import p593yh.C13264c;
import p593yh.C13267f;
import p593yh.C13268g;

/* JADX INFO: renamed from: ei.n */
/* JADX INFO: loaded from: classes2.dex */
public class C4304n extends OnAppBridgeNotificationListener {

    /* JADX INFO: renamed from: c */
    public a f17741c;

    /* JADX INFO: renamed from: d */
    public b f17742d;

    /* JADX INFO: renamed from: a */
    public final String f17739a = "rbx.datamodel";

    /* JADX INFO: renamed from: b */
    public final String f17740b = "OPEN_YOUTUBE_VIDEO";

    /* JADX INFO: renamed from: e */
    public C5217a f17743e = new C5217a();

    /* JADX INFO: renamed from: ei.n$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo21053c(String str);
    }

    /* JADX INFO: renamed from: ei.n$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        C1324y0 mo21055a();
    }

    public C4304n(a aVar, b bVar) {
        this.f17741c = aVar;
        this.f17742d = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m21187c(boolean z10, AbstractActivityC2931a abstractActivityC2931a) {
        if (z10) {
            C1259d2.m6831b(abstractActivityC2931a.getWindow());
            abstractActivityC2931a.m15195W1().m45367o(EnumC4319u0.EXPERIENCE);
            if (C1336h.m7066a().mo7120H3()) {
                abstractActivityC2931a.getWindow().addFlags(Barcode.FORMAT_ITF);
                return;
            }
            return;
        }
        abstractActivityC2931a.m15195W1().m45367o(EnumC4319u0.APP);
        if (!C1250b1.m6754R0(abstractActivityC2931a.getResources().getConfiguration())) {
            C1259d2.m6832c(abstractActivityC2931a.getWindow());
        }
        if (C1336h.m7066a().mo7120H3()) {
            abstractActivityC2931a.getWindow().clearFlags(Barcode.FORMAT_ITF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.roblox.engine.jni.OnAppBridgeNotificationListener
    /* JADX INFO: renamed from: a */
    public void mo16186a(String str, String str2) {
        String str3;
        long j10;
        ActivityC4929v activityC4929vM23516p;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onDataModelNotification() type:");
        sb2.append(str);
        if (TextUtils.isEmpty(str2)) {
            str3 = BuildConfig.FLAVOR;
        } else {
            str3 = " data:" + str2;
        }
        sb2.append(str3);
        C9721q.m38948h("rbx.datamodel", sb2.toString());
        if (str.equals("VIEW_PROFILE")) {
            C13268g c13268gM50695b = C13268g.m50695b("PROFILE_TAG");
            c13268gM50695b.m50702i(str2);
            c13268gM50695b.m50703j(true);
            C8426c.m34652d().m34659j(c13268gM50695b);
            return;
        }
        if (str.equals("SCAN_QR_CODE")) {
            C8426c.m34652d().m34659j(new C13268g("SCAN_QR_CODE"));
            return;
        }
        if (str.equals("REPORT_ABUSE")) {
            C13268g c13268g = new C13268g("ABUSE_REPORT_TAG");
            c13268g.m50702i(str2);
            c13268g.m50703j(true);
            C8426c.m34652d().m34659j(c13268g);
            return;
        }
        if (str.equals("BACK_BUTTON_NOT_CONSUMED")) {
            C8426c.m34652d().m34659j(new C13264c());
            return;
        }
        if (str.equals("PURCHASE_ROBUX")) {
            new C5225e(this.f17742d.mo21055a(), "tabAvatar").m24260g(this.f17743e);
            return;
        }
        if (str.equals("VIEW_NOTIFICATIONS")) {
            new C5224d(this.f17742d.mo21055a()).m24251f(this.f17743e);
            return;
        }
        if (str.equals("APP_READY")) {
            this.f17741c.mo21053c(str2);
            if (C1336h.m7066a().mo7325k2()) {
                m21188d(str2);
            }
            if (TextUtils.isEmpty(str2) || !str2.equals("landing")) {
                return;
            }
            C9721q.m38948h("rbx.datamodel", "Got callback to Java landing page, going to flush the client settings");
            C3054a.m16095n();
            return;
        }
        if (str.equals("OPEN_CUSTOM_WEBVIEW")) {
            C13268g c13268gM50695b2 = C13268g.m50695b("CUSTOM_WEBVIEW_TAG");
            c13268gM50695b2.m50700g(str2);
            c13268gM50695b2.m50703j(true);
            C8426c.m34652d().m34659j(c13268gM50695b2);
            return;
        }
        if (C1336h.m7066a().mo7401v1() && str.equals("POST_PURCHASE")) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                C13268g c13268gM50695b3 = C13268g.m50695b("CUSTOM_WEBVIEW_TAG");
                c13268gM50695b3.m50700g(jSONObject.toString());
                c13268gM50695b3.m50703j(true);
                C8426c.m34652d().m34659j(c13268gM50695b3);
                return;
            } catch (JSONException e10) {
                C9721q.m38945e("rbx.datamodel", "POST_PURCHASE: failed to build JSON url=" + str2 + " error=" + e10.getMessage());
                return;
            }
        }
        if (str.equals("OPEN_BUILDERS_CLUB")) {
            new C5222b(this.f17742d.mo21055a(), "tabMore").m24242c(this.f17743e);
            return;
        }
        if (str.equals("SEARCH_GAMES")) {
            C13268g c13268gM50695b4 = C13268g.m50695b("SEARCH_GAMES_TAG");
            c13268gM50695b4.m50702i(str2);
            c13268gM50695b4.m50703j(true);
            C8426c.m34652d().m34659j(c13268gM50695b4);
            return;
        }
        if (str.equals("ACTION_LOG_OUT")) {
            new C5223c(this.f17742d.mo21055a()).m24245c(this.f17743e);
            return;
        }
        if (str.equals("LUA_HOME_PAGE_LOADED")) {
            if (C1336h.m7066a().mo7325k2()) {
                m21189e();
            }
            FlagCacheUtils.flushPendingVersionBWrite(RobloxApplication.m15178f());
            FlagCacheUtils.flushPendingVersionBTelemetry();
            if (C1336h.m7066a().mo7273d1()) {
                C0186b.m607c();
            }
            if (!C1336h.m7066a().mo7212U5() || (activityC4929vM23516p = this.f17742d.mo21055a().m23516p()) == null) {
                return;
            }
            C7581i.m31429p(activityC4929vM23516p);
            return;
        }
        if (str.equals("LAUNCH_CONVERSATION")) {
            try {
                j10 = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
                C9721q.m38951k("rbx.datamodel", "could not parse data");
                j10 = -1;
            }
            if (j10 != -1) {
                C8426c.m34652d().m34659j(new C13267f(j10));
                return;
            }
            return;
        }
        if (str.equals("UNIVERSAL_FRIENDS")) {
            C8426c.m34652d().m34659j(new C13268g("UNIVERSAL_FRIENDS_TAG"));
            return;
        }
        if ("OPEN_YOUTUBE_VIDEO".equals(str)) {
            C13268g c13268gM50694a = C13268g.m50694a("YOUTUBE_TAG", str2);
            c13268gM50694a.m50703j(true);
            C8426c.m34652d().m34659j(c13268gM50694a);
            return;
        }
        if (str.equals("ACTION_LOG_IN")) {
            ActivityC4929v activityC4929vM23516p2 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p2 != null) {
                C6560k0.m27911s(activityC4929vM23516p2).m27921J();
                return;
            }
            return;
        }
        if (str.equals("DID_LOG_IN")) {
            ActivityC4929v activityC4929vM23516p3 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p3 != null) {
                C6560k0.m27895G(activityC4929vM23516p3, str2);
                return;
            }
            return;
        }
        if (str.equals("DID_SIGN_UP")) {
            ActivityC4929v activityC4929vM23516p4 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p4 != null) {
                C6560k0.m27911s(activityC4929vM23516p4).m27920I(str2);
                return;
            }
            return;
        }
        if (str.equals("DID_LOG_OUT")) {
            if (C1336h.m7066a().mo7215V1() && !C3862h.m19727e().m19734f()) {
                C3856b.m19640f().m19652o(C3856b.d.LOGOUT_BY_USER_IN_LUA);
                C3873j.m19806e().m19811g(C1250b1.m6747O(), C1250b1.m6788g());
            }
            ActivityC4929v activityC4929vM23516p5 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p5 == null || !C3862h.m19727e().m19734f()) {
                return;
            }
            C3856b.m19640f().m19647i(activityC4929vM23516p5, C3856b.d.LOGOUT_BY_USER_IN_LUA);
            C10284a.m41190a().m41192c();
            if (C1336h.m7066a().mo7071A3()) {
                NativeGLInterface.screenTimeStop();
                return;
            }
            return;
        }
        if (str.equals("DID_SWITCH_ACCOUNT")) {
            ActivityC4929v activityC4929vM23516p6 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p6 != null) {
                C3856b.m19640f().m19648j(activityC4929vM23516p6);
                C10284a.m41190a().m41192c();
                return;
            }
            return;
        }
        if (str.equals("NATIVE_SHARE")) {
            ActivityC4929v activityC4929vM23516p7 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p7 == 0 || activityC4929vM23516p7.isFinishing() || !(activityC4929vM23516p7 instanceof InterfaceC6211c)) {
                return;
            }
            ((InterfaceC6211c) activityC4929vM23516p7).mo15122k(str2);
            return;
        }
        if (str.equals("RESTART_LUA_APP")) {
            ActivityC4929v activityC4929vM23516p8 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p8 != null) {
                activityC4929vM23516p8.recreate();
                return;
            } else {
                C9721q.m38951k("rbx.datamodel", "could not restart lua app");
                return;
            }
        }
        if (C1336h.m7066a().mo7328k5() && str.equals("SET_STATUS_BAR_STYLE")) {
            try {
                final boolean zOptBoolean = new JSONObject(str2).optBoolean("hidden", false);
                ActivityC4929v activityC4929vM23516p9 = this.f17742d.mo21055a().m23516p();
                if (activityC4929vM23516p9 instanceof AbstractActivityC2931a) {
                    final AbstractActivityC2931a abstractActivityC2931a = (AbstractActivityC2931a) activityC4929vM23516p9;
                    abstractActivityC2931a.runOnUiThread(new Runnable() { // from class: ei.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4304n.m21187c(zOptBoolean, abstractActivityC2931a);
                        }
                    });
                    return;
                }
                return;
            } catch (JSONException e11) {
                C9721q.m38945e("rbx.datamodel", "Failed to parse SET_STATUS_BAR_STYLE data: " + e11.getMessage());
                return;
            }
        }
        if (str.equals("HOME_PAGE_INTERACTIVE")) {
            C9721q.m38948h("rbx.datamodel", "Got callback to Java for home page is ready to interact.");
            ActivityC4929v activityC4929vM23516p10 = this.f17742d.mo21055a().m23516p();
            if (activityC4929vM23516p10 != null) {
                activityC4929vM23516p10.reportFullyDrawn();
            }
            if (C1336h.m7066a().mo7212U5() && activityC4929vM23516p10 != null) {
                C7581i.m31428o(activityC4929vM23516p10);
            }
            C3054a.m16095n();
            if (C1336h.m7066a().mo7408w1()) {
                FlagCacheUtils.flushRetryDialogTelemetry();
                return;
            }
            return;
        }
        if (C1336h.m7066a().mo7222W1() && str.equals("GAME_STREAMING_STATUS_CHANGED")) {
            try {
                boolean zOptBoolean2 = new JSONObject(str2).optBoolean("inGameStreaming", false);
                ActivityC4929v activityC4929vM23516p11 = this.f17742d.mo21055a().m23516p();
                if (activityC4929vM23516p11 != null) {
                    if (zOptBoolean2) {
                        C4311q0.m21203f(activityC4929vM23516p11);
                    } else {
                        C4311q0.m21206i(activityC4929vM23516p11);
                    }
                }
            } catch (JSONException e12) {
                C9721q.m38945e("rbx.datamodel", "Failed to parse GAME_STREAMING_STATUS_CHANGED data: " + e12.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m21188d(String str) {
        str.getClass();
        if (str.equals("Startup")) {
            C4250k.m20893q().m20903k("luaStartup");
        } else if (str.equals("Landing")) {
            C4250k.m20893q().m20903k("luaLandingScreen");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m21189e() {
        C4250k.m20893q().m20903k("luaHomeScreen");
    }

    /* JADX INFO: renamed from: f */
    public final void m21190f(JSONObject jSONObject) {
        C1299q.m6865b(jSONObject, this.f17742d.mo21055a().m23516p());
    }

    /* JADX INFO: renamed from: g */
    public void m21191g() {
        if (this.f17742d.mo21055a().m23516p() != null) {
            C10284a.m41190a().m41191b(new C10284a.b() { // from class: ei.l
                @Override // p392qm.C10284a.b
                /* JADX INFO: renamed from: a */
                public final void mo6859a(JSONObject jSONObject) {
                    this.f17715a.m21190f(jSONObject);
                }
            });
        }
    }
}
