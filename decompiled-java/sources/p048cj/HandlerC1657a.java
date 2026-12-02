package p048cj;

import android.content.Context;
import android.os.Build;
import bi.C1336h;
import cm.EnumC1675a;
import lk.C7597b;
import p235k2.C6959n;
import p309nh.AbstractHandlerC8719d;
import p310nj.C8729a0;
import p310nj.C8752m;
import p340ok.C9724t;
import p389qj.C10279a;
import p389qj.C10280b;
import p422rj.C10758r;

/* JADX INFO: renamed from: cj.a */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC1657a extends AbstractHandlerC8719d {

    /* JADX INFO: renamed from: d */
    public Context f7196d;

    /* JADX INFO: renamed from: e */
    public long f7197e;

    /* JADX INFO: renamed from: f */
    public String f7198f;

    /* JADX INFO: renamed from: g */
    public d f7199g;

    /* JADX INFO: renamed from: cj.a$a */
    public class a implements AbstractHandlerC8719d.a {

        /* JADX INFO: renamed from: cj.a$a$a, reason: collision with other inner class name */
        public class C14005a implements C7597b.b {
            public C14005a() {
            }

            @Override // lk.C7597b.b
            /* JADX INFO: renamed from: a */
            public void mo9069a(EnumC1675a enumC1675a) {
                HandlerC1657a.this.m35726d("UserSelectedTheme");
            }
        }

        public a() {
        }

        @Override // p309nh.AbstractHandlerC8719d.a
        public void start() {
            new C7597b().m31485b(new C14005a());
        }
    }

    /* JADX INFO: renamed from: cj.a$b */
    public class b implements AbstractHandlerC8719d.a {

        /* JADX INFO: renamed from: a */
        public String f7202a;

        /* JADX INFO: renamed from: b */
        public long f7203b;

        public b(String str, long j10) {
            this.f7202a = str;
            this.f7203b = j10;
        }

        @Override // p309nh.AbstractHandlerC8719d.a
        public void start() {
            if (HandlerC1657a.this.f7196d != null) {
                if (C9724t.m38977h()) {
                    if (C1336h.m7066a().mo7139K1()) {
                        C8729a0.m35777R(HandlerC1657a.this.f7196d).m35796K(this.f7203b, true);
                    } else {
                        C8752m c8752mM35902F0 = C8752m.m35902F0(HandlerC1657a.this.f7196d);
                        if (c8752mM35902F0 != null) {
                            if (C1336h.m7066a().mo7382s3() && C1336h.m7066a().mo7364q()) {
                                c8752mM35902F0.m36016m1(this.f7203b, this.f7202a, true);
                            } else {
                                c8752mM35902F0.m35961A0(this.f7203b, this.f7202a, true);
                            }
                        }
                    }
                } else if (C9724t.m38979j()) {
                    if (C1336h.m7066a().mo7136J5()) {
                        C10280b.m41188a(HandlerC1657a.this.f7196d);
                        throw null;
                    }
                    C10279a.m41187a(HandlerC1657a.this.f7196d);
                }
            }
            HandlerC1657a.this.m35726d("GrantPendingPurchases");
        }
    }

    /* JADX INFO: renamed from: cj.a$c */
    public class c implements AbstractHandlerC8719d.a {
        @Override // p309nh.AbstractHandlerC8719d.a
        public void start() {
            if (HandlerC1657a.this.f7196d != null) {
                if (!C6959n.m29302g(HandlerC1657a.this.f7196d).m29305a() && Build.VERSION.SDK_INT >= 33) {
                    HandlerC1657a.this.m35726d("PushNotificationRegistration");
                    return;
                } else if (C6959n.m29302g(HandlerC1657a.this.f7196d).m29305a()) {
                    C10758r.m42311k().m42337z(HandlerC1657a.this.f7196d, true);
                }
            }
            HandlerC1657a.this.m35726d("PushNotificationRegistration");
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: cj.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo9070a();
    }

    public HandlerC1657a(Context context, String str, long j10, String str2) {
        super(str);
        this.f7196d = context;
        this.f7197e = j10;
        this.f7198f = str2;
        m35724a(new c());
        m35724a(new a());
        m35724a(new b(this.f7198f, this.f7197e));
    }

    @Override // p309nh.AbstractHandlerC8719d
    /* JADX INFO: renamed from: b */
    public void mo9067b() {
        d dVar = this.f7199g;
        if (dVar != null) {
            dVar.mo9070a();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m9068g(d dVar) {
        this.f7199g = dVar;
    }
}
