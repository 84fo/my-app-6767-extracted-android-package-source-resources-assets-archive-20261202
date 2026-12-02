package p014aj;

import bj.C1338a;
import cl.C1672g;
import java.util.Locale;
import mv.AbstractC8403i0;
import org.json.JSONException;
import org.json.JSONObject;
import p294mi.C8076k;
import p340ok.C9721q;
import p340ok.C9729y;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11139f;
import p594yi.C13278f;
import p594yi.InterfaceC13279g;

/* JADX INFO: renamed from: aj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C0196a {

    /* JADX INFO: renamed from: aj.a$a */
    public class a implements InterfaceC11139f<AbstractC8403i0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC13279g f606a;

        public a(InterfaceC13279g interfaceC13279g) {
            this.f606a = interfaceC13279g;
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, Throwable th2) {
            C0196a.this.m651b(this.f606a);
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, C11157x<AbstractC8403i0> c11157x) {
            C0196a.this.m652c(C9729y.m38989a(c11157x), c11157x.m43924b(), this.f606a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m650a(String str, String str2, String str3, InterfaceC13279g interfaceC13279g) {
        if (interfaceC13279g != null) {
            interfaceC13279g.mo50746a(C13278f.m50743b(str), C13278f.m50743b(str2), str3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m651b(InterfaceC13279g interfaceC13279g) {
        C9721q.m38948h("rbx.locale", " api failure");
        m650a(null, null, null, interfaceC13279g);
    }

    /* JADX INFO: renamed from: c */
    public void m652c(String str, int i10, InterfaceC13279g interfaceC13279g) {
        String strM7435a;
        String strM7437c;
        C9721q.m38948h("rbx.locale", "response: " + str + " ,response code:" + i10);
        String str2 = null;
        if (i10 == 200) {
            try {
                C1338a c1338a = new C1338a(new JSONObject(str));
                String strM7436b = c1338a.m7436b();
                strM7435a = c1338a.m7435a();
                str2 = strM7436b;
                strM7437c = c1338a.m7437c();
            } catch (JSONException e10) {
                e10.printStackTrace();
                strM7437c = null;
                strM7435a = null;
            }
            C9721q.m38948h("rbx.locale", "loginSignUpLocale = " + str2);
            C9721q.m38948h("rbx.locale", "generalExperienceLocale = " + strM7435a);
            C9721q.m38948h("rbx.locale", "ugcLocale = " + strM7437c);
            m650a(str2, strM7435a, strM7437c, interfaceC13279g);
        }
        C9721q.m38948h("rbx.locale", "response code != 200, response code = " + i10);
        strM7437c = null;
        strM7435a = null;
        C9721q.m38948h("rbx.locale", "loginSignUpLocale = " + str2);
        C9721q.m38948h("rbx.locale", "generalExperienceLocale = " + strM7435a);
        C9721q.m38948h("rbx.locale", "ugcLocale = " + strM7437c);
        m650a(str2, strM7435a, strM7437c, interfaceC13279g);
    }

    /* JADX INFO: renamed from: d */
    public void m653d(Locale locale, InterfaceC13279g interfaceC13279g) {
        if (locale == null) {
            C9721q.m38948h("rbx.locale", "device locale null");
            m650a(null, null, null, interfaceC13279g);
            return;
        }
        String language = locale.getLanguage();
        String country = locale.getCountry();
        C9721q.m38948h("rbx.locale", "deviceLocale: " + language + "-" + country);
        C1672g.m9085d().mo9077d(C8076k.m32890a().m32891b()).getMultipleLocales(language + "-" + country).mo21261L(new a(interfaceC13279g));
    }
}
