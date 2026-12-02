package mk;

import cl.C1672g;
import lk.InterfaceC7596a;
import mv.AbstractC8403i0;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9721q;
import p340ok.C9729y;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11139f;

/* JADX INFO: renamed from: mk.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8106a {

    /* JADX INFO: renamed from: mk.a$a */
    public class a implements InterfaceC11139f<AbstractC8403i0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC7596a f30305a;

        public a(InterfaceC7596a interfaceC7596a) {
            this.f30305a = interfaceC7596a;
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, Throwable th2) {
            C8106a.this.m32944b(this.f30305a);
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, C11157x<AbstractC8403i0> c11157x) {
            C8106a.this.m32945c(C9729y.m38989a(c11157x), c11157x.m43924b(), this.f30305a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32943a(InterfaceC7596a interfaceC7596a, String str) {
        if (interfaceC7596a != null) {
            interfaceC7596a.mo31483a(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32944b(InterfaceC7596a interfaceC7596a) {
        C9721q.m38948h("rbx.accountsettings", " api failure");
        m32943a(interfaceC7596a, null);
    }

    /* JADX INFO: renamed from: c */
    public void m32945c(String str, int i10, InterfaceC7596a interfaceC7596a) {
        String strM32947a = null;
        if (i10 == 200) {
            try {
                strM32947a = new C8107b(new JSONObject(str)).m32947a();
            } catch (JSONException e10) {
                e10.printStackTrace();
                C9721q.m38944d("JSONException thrown while parsing response to fetch user theme from server. Exception message: " + e10.getMessage());
            }
        } else {
            C9721q.m38948h("rbx.accountsettings", "response code != 200, response code = " + i10);
        }
        m32943a(interfaceC7596a, strM32947a);
    }

    /* JADX INFO: renamed from: d */
    public void m32946d(long j10, InterfaceC7596a interfaceC7596a) {
        C1672g.m9085d().mo9081h().getUserSelectedTheme(j10).mo21261L(new a(interfaceC7596a));
    }
}
