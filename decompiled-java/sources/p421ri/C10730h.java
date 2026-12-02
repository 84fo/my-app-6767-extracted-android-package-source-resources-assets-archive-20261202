package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import mw.C8426c;
import org.json.JSONObject;
import p340ok.C9721q;
import p593yh.C13268g;

/* JADX INFO: renamed from: ri.h */
/* JADX INFO: loaded from: classes2.dex */
public class C10730h extends C0202b {

    /* JADX INFO: renamed from: ri.h$a */
    public class a implements C0202b.a {
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            JSONObject jSONObjectOptJSONObject;
            String strOptString;
            String strOptString2;
            boolean z10;
            String strM42212b;
            JSONObject jSONObjectM665f = abstractC0201a.m665f();
            if (jSONObjectM665f != null) {
                jSONObjectOptJSONObject = jSONObjectM665f.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("feature", null);
                    strOptString2 = jSONObjectOptJSONObject.optString("urlPath", null);
                } else {
                    strOptString = null;
                }
                C9721q.m38949i("Navigation", strOptString + " " + strOptString2);
                if (strOptString != null || (strM42212b = m42212b(strOptString)) == null) {
                    z10 = false;
                } else {
                    C13268g c13268g = new C13268g(strM42212b);
                    c13268g.m50702i(strOptString2);
                    if (jSONObjectOptJSONObject != null) {
                        c13268g.m50701h(jSONObjectOptJSONObject);
                    }
                    C8426c.m34652d().m34659j(c13268g);
                    z10 = true;
                }
                abstractC0201a.mo660a(z10, null);
            }
            jSONObjectOptJSONObject = null;
            strOptString = null;
            strOptString2 = strOptString;
            C9721q.m38949i("Navigation", strOptString + " " + strOptString2);
            if (strOptString != null) {
                z10 = false;
            } else {
                z10 = false;
            }
            abstractC0201a.mo660a(z10, null);
        }

        /* JADX INFO: renamed from: b */
        public final String m42212b(String str) {
            if ("Settings".equals(str)) {
                return "SETTINGS_TAG";
            }
            if ("Friends".equals(str)) {
                return "FRIENDS_TAG";
            }
            if ("Games".equals(str)) {
                return "GAMES_TAG";
            }
            if ("Home".equals(str)) {
                return "HOME_TAG";
            }
            if ("Messages".equals(str)) {
                return "MESSAGES_TAG";
            }
            if ("Avatar".equals(str)) {
                return "AVATAR_EDITOR_TAG";
            }
            if ("Abuse Report".equals(str)) {
                return "ABUSE_REPORT_TAG";
            }
            if ("Friend Finder".equals(str)) {
                return "FRIEND_FINDER_TAG";
            }
            if ("Universal Friends".equals(str)) {
                return "UNIVERSAL_FRIENDS_TAG";
            }
            if ("GameDetails".equals(str)) {
                return "GAME_DETAILS_TAG";
            }
            if ("CaptchaSuccess".equals(str)) {
                return "CAPTCHA_SUCCESS_TAG";
            }
            if ("CaptchaShown".equals(str)) {
                return "CAPTCHA_SHOWN_TAG";
            }
            return null;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: ri.h$b */
    public class b implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            JSONObject jSONObjectM665f = abstractC0201a.m665f();
            if (jSONObjectM665f != null) {
                long jOptLong = jSONObjectM665f.optLong("userId", -1L);
                C13268g c13268g = new C13268g("PROFILE_TAG");
                c13268g.m50702i(C13268g.m50696c(jOptLong));
                C8426c.m34652d().m34659j(c13268g);
                abstractC0201a.mo660a(true, null);
            }
        }

        public b() {
        }
    }

    public C10730h() {
        super("Navigation");
        m673d("navigateToFeature", new a());
        m673d("openUserProfile", new b());
    }
}
