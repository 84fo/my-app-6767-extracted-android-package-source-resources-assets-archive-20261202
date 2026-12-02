package dj;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import bh.C1250b1;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import fj.C5223c;
import mh.C8065b;
import org.json.JSONException;
import org.json.JSONObject;
import p048cj.HandlerC1657a;
import p079dl.C3873j;
import p294mi.C8072g;
import p294mi.C8074i;
import p294mi.C8075j;
import p294mi.InterfaceC8071f;
import p294mi.InterfaceC8078m;
import p311nk.C8768a;
import p311nk.C8770c;
import p340ok.C9721q;
import p422rj.C10761u;

/* JADX INFO: renamed from: dj.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3862h {

    /* JADX INFO: renamed from: a */
    public long f16216a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f16217b = false;

    /* JADX INFO: renamed from: dj.h$a */
    public class a extends C8074i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f16218a;

        public a(d dVar) {
            this.f16218a = dVar;
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            C8770c c8770cM36077c = C8770c.m36077c();
            int iM36082f = c8770cM36077c.m36082f();
            boolean z10 = false;
            if (!c8075j.m32884a().isEmpty()) {
                try {
                    iM36082f = new JSONObject(c8075j.m32884a()).optInt("robux");
                    c8770cM36077c.m36096t(iM36082f);
                    z10 = true;
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
            d dVar = this.f16218a;
            if (dVar != null) {
                dVar.mo15761a(z10, iM36082f);
            }
        }
    }

    /* JADX INFO: renamed from: dj.h$b */
    public class b implements HandlerC1657a.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ f f16220a;

        public b(f fVar) {
            this.f16220a = fVar;
        }

        @Override // p048cj.HandlerC1657a.d
        /* JADX INFO: renamed from: a */
        public void mo9070a() {
            this.f16220a.mo19746a();
        }
    }

    /* JADX INFO: renamed from: dj.h$c */
    public class c extends C8074i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5223c.b f16222a;

        public c(C5223c.b bVar) {
            this.f16222a = bVar;
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            C9721q.m38948h("rbx.login", "Logout: " + c8075j);
            if (c8075j.m32885b() != 200) {
                C1312u0.m6894g("logout", c8075j.m32888e(), c8075j.m32885b(), -1);
                C3873j.m19806e().m19811g(C1250b1.m6747O(), C1250b1.m6788g());
            }
            C5223c.b bVar = this.f16222a;
            if (bVar != null) {
                bVar.mo19654a();
            }
        }
    }

    /* JADX INFO: renamed from: dj.h$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo15761a(boolean z10, int i10);
    }

    /* JADX INFO: renamed from: dj.h$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final C3862h f16224a = new C3862h();
    }

    /* JADX INFO: renamed from: dj.h$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo19746a();
    }

    public C3862h() {
        m19738k();
    }

    /* JADX INFO: renamed from: e */
    public static C3862h m19727e() {
        return e.f16224a;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m19728h() {
        return C1250b1.m6757T().getLong("userid_long", -1L) != -1;
    }

    /* JADX INFO: renamed from: l */
    public static JSONObject m19729l() {
        SharedPreferences sharedPreferencesM6757T = C1250b1.m6757T();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", sharedPreferencesM6757T.getLong("userid_long", -1L));
            jSONObject.put("isUnder13", sharedPreferencesM6757T.getBoolean("under13", true));
            jSONObject.put("username", sharedPreferencesM6757T.getString("username", BuildConfig.FLAVOR));
            jSONObject.put("displayName", sharedPreferencesM6757T.getString("displayName", BuildConfig.FLAVOR));
            return jSONObject;
        } catch (JSONException unused) {
            throw new RuntimeException("invalid UserInfo json");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19730a(C5223c.b bVar) {
        c cVar = new c(bVar);
        C8072g.m32883a().mo32881a(C1250b1.m6819v0(), null, null, cVar).m32859b();
    }

    /* JADX INFO: renamed from: b */
    public final void m19731b(Context context) {
        if (context != null) {
            ((NotificationManager) context.getSystemService("notification")).cancelAll();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m19732c(Context context, boolean z10, C5223c.b bVar) {
        if (z10) {
            m19730a(bVar);
        }
        m19740n(context);
        if (!z10 && C1336h.m7066a().mo7215V1()) {
            C3873j.m19806e().m19811g(C1250b1.m6747O(), C1250b1.m6788g());
        }
        C1326z.m6945h().m6960p().m19749c();
    }

    /* JADX INFO: renamed from: d */
    public void m19733d(InterfaceC8078m interfaceC8078m) {
        C8768a c8768a = new C8768a(interfaceC8078m);
        c8768a.m36073b();
        C3861g.m19666a("activeSession");
        c8768a.m36074c();
    }

    /* JADX INFO: renamed from: f */
    public boolean m19734f() {
        return this.f16217b;
    }

    /* JADX INFO: renamed from: g */
    public long m19735g() {
        return this.f16216a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m19736i() {
        return this.f16216a != -1;
    }

    /* JADX INFO: renamed from: j */
    public void m19737j(Context context, String str, f fVar) {
        C9721q.m38948h("SessionManager", "didLoggedIn");
        this.f16217b = true;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f16216a = jSONObject.optLong("userId", this.f16216a);
                C8770c.m36077c().m36098v(this.f16216a);
                C8770c.m36077c().m36093q(jSONObject.optBoolean("isUnder13"));
                C8770c.m36077c().m36099w(jSONObject.optString("username", C8770c.m36077c().m36087k()));
                C8770c.m36077c().m36091o(jSONObject.optString("displayName", BuildConfig.FLAVOR));
                m19744r(false);
                C8770c.m36077c().m36094r(jSONObject.optInt("membershipType", 0));
                if (C1336h.m7066a().mo7359p1()) {
                    C8770c.m36077c().m36092p(jSONObject.optBoolean("hasRobloxSubscription", false));
                }
                jSONObject.optString("countryCode", BuildConfig.FLAVOR);
                if (C1336h.m7066a().mo7422y1()) {
                    C1326z.m6945h().m6949d().mo15295i(Long.toString(this.f16216a));
                }
            } catch (JSONException e10) {
                C9721q.m38950j("onAccountInfoFromLua: Exception: + " + e10.getMessage());
            }
        }
        HandlerC1657a handlerC1657a = new HandlerC1657a(context, "PostLogin", this.f16216a, C8770c.m36077c().m36087k());
        handlerC1657a.m9068g(new b(fVar));
        handlerC1657a.m35727e();
    }

    /* JADX INFO: renamed from: k */
    public final void m19738k() {
        SharedPreferences sharedPreferencesM6757T = C1250b1.m6757T();
        String string = sharedPreferencesM6757T.getString("username", BuildConfig.FLAVOR);
        String string2 = sharedPreferencesM6757T.getString("displayName", BuildConfig.FLAVOR);
        long j10 = sharedPreferencesM6757T.getLong("userid_long", -1L);
        this.f16216a = j10;
        if (j10 == -1) {
            this.f16216a = sharedPreferencesM6757T.getInt("userid", -1);
        }
        C8770c.m36077c().m36093q(sharedPreferencesM6757T.getBoolean("under13", true));
        C8770c.m36077c().m36099w(string);
        C8770c.m36077c().m36091o(string2);
    }

    /* JADX INFO: renamed from: m */
    public void m19739m(d dVar, InterfaceC8071f interfaceC8071f) {
        interfaceC8071f.mo32882b(C1250b1.m6786f(), null, new a(dVar)).m32859b();
    }

    /* JADX INFO: renamed from: n */
    public final void m19740n(Context context) {
        this.f16217b = false;
        m19741o(-1L);
        m19743q();
        m19742p();
        m19744r(true);
        C8065b.m32853b().m32854a();
        C8770c.m36077c().m36078a();
        C10761u.m42345c().m42346a();
        m19731b(context);
    }

    /* JADX INFO: renamed from: o */
    public void m19741o(long j10) {
        this.f16216a = j10;
    }

    /* JADX INFO: renamed from: p */
    public final void m19742p() {
        C1250b1.m6757T().edit().remove("last_auth_cookie_expir_key").apply();
    }

    /* JADX INFO: renamed from: q */
    public final void m19743q() {
        C1250b1.m6757T().edit().remove("user_logged_in_time").apply();
    }

    /* JADX INFO: renamed from: r */
    public final void m19744r(boolean z10) {
        SharedPreferences.Editor editorEdit = C1250b1.m6757T().edit();
        editorEdit.remove("userid");
        if (z10) {
            editorEdit.remove("userid_long");
            editorEdit.remove("displayName");
            editorEdit.remove("under13");
        } else {
            editorEdit.putString("username", C8770c.m36077c().m36087k());
            editorEdit.putString("displayName", C8770c.m36077c().m36079b());
            editorEdit.putLong("userid_long", this.f16216a);
            editorEdit.putBoolean("under13", C8770c.m36077c().m36090n());
        }
        editorEdit.apply();
    }
}
