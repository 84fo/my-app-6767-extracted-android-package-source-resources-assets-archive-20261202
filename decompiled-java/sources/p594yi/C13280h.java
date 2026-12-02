package p594yi;

import android.content.Context;
import dj.C3862h;
import p014aj.C0196a;
import p340ok.C9721q;

/* JADX INFO: renamed from: yi.h */
/* JADX INFO: loaded from: classes2.dex */
public class C13280h {

    /* JADX INFO: renamed from: a */
    public C0196a f48587a = new C0196a();

    /* JADX INFO: renamed from: b */
    public C13274b f48588b = C13274b.m50707f();

    /* JADX INFO: renamed from: yi.h$a */
    public class a implements InterfaceC13279g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f48589a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f48590b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ c f48591c;

        public a(boolean z10, Context context, c cVar) {
            this.f48589a = z10;
            this.f48590b = context;
            this.f48591c = cVar;
        }

        @Override // p594yi.InterfaceC13279g
        /* JADX INFO: renamed from: a */
        public void mo50746a(C13278f c13278f, C13278f c13278f2, String str) {
            if (this.f48589a || C3862h.m19727e().m19736i()) {
                C13280h.this.f48588b.m50723s(C13274b.c.LOCALE_MODE_GENERAL_EXPERIENCE);
                c13278f = c13278f2;
            } else {
                if (c13278f != null) {
                    C9721q.m38948h("rbx.locale", "persisting loginSignUpLocale locale: " + c13278f);
                    C13280h.this.f48588b.m50719o(c13278f, this.f48590b);
                } else {
                    c13278f = C13280h.this.f48588b.m50709d(this.f48590b);
                }
                C13280h.this.f48588b.m50723s(C13274b.c.LOCALE_MODE_LOGIN_SIGN_UP);
            }
            C13280h.this.f48588b.m50724t(this.f48590b, str);
            C13280h.this.f48588b.m50722r(c13278f2);
            this.f48591c.mo19614a(C13280h.this.f48588b.m50718n(c13278f, this.f48590b));
        }
    }

    /* JADX INFO: renamed from: yi.h$b */
    public class b implements InterfaceC13279g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f48593a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d f48594b;

        public b(Context context, d dVar) {
            this.f48593a = context;
            this.f48594b = dVar;
        }

        @Override // p594yi.InterfaceC13279g
        /* JADX INFO: renamed from: a */
        public void mo50746a(C13278f c13278f, C13278f c13278f2, String str) {
            if (C3862h.m19727e().m19736i() || C13280h.this.f48588b.m50711g() == C13274b.c.LOCALE_MODE_GENERAL_EXPERIENCE) {
                c13278f = c13278f2;
            }
            C13280h.this.f48588b.m50724t(this.f48593a, str);
            this.f48594b.mo15207a(C13280h.this.f48588b.m50718n(c13278f, this.f48593a));
        }
    }

    /* JADX INFO: renamed from: yi.h$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo19614a(boolean z10);
    }

    /* JADX INFO: renamed from: yi.h$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo15207a(boolean z10);
    }

    /* JADX INFO: renamed from: a */
    public void m50747a(Context context, c cVar) {
        m50748b(context, false, cVar);
    }

    /* JADX INFO: renamed from: b */
    public void m50748b(Context context, boolean z10, c cVar) {
        this.f48587a.m653d(this.f48588b.m50710e(), new a(z10, context, cVar));
    }

    /* JADX INFO: renamed from: c */
    public void m50749c(Context context, d dVar) {
        this.f48587a.m653d(this.f48588b.m50710e(), new b(context, dVar));
    }
}
