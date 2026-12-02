package fj;

import android.app.Activity;
import androidx.p637lifecycle.InterfaceC0714r;
import bh.C1261e0;
import bh.C1312u0;
import bh.C1324y0;
import dj.C3856b;
import p121f4.ActivityC4929v;

/* JADX INFO: renamed from: fj.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5223c {

    /* JADX INFO: renamed from: a */
    public C1324y0 f20723a;

    /* JADX INFO: renamed from: fj.c$a */
    public class a implements C1261e0.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC4929v f20724a;

        public a(ActivityC4929v activityC4929v) {
            this.f20724a = activityC4929v;
        }

        @Override // bh.C1261e0.d
        /* JADX INFO: renamed from: a */
        public void mo6838a() {
            C5223c.this.m24244b(this.f20724a);
        }
    }

    /* JADX INFO: renamed from: fj.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19654a();
    }

    public C5223c(C1324y0 c1324y0) {
        this.f20723a = c1324y0;
    }

    /* JADX INFO: renamed from: b */
    public final void m24244b(Activity activity) {
        if (activity != null) {
            C3856b.m19640f().m19647i(activity, C3856b.d.LOGOUT_BY_USER_IN_NATIVE);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m24245c(InterfaceC0714r interfaceC0714r) {
        if (this.f20723a == null) {
            return;
        }
        C1312u0.m6909v("logout");
        ActivityC4929v activityC4929vM23516p = this.f20723a.m23516p();
        C1261e0 c1261e0 = new C1261e0();
        c1261e0.m23424r2(2, 0);
        if (interfaceC0714r != null) {
            c1261e0.mo3649a().mo3678a(interfaceC0714r);
        }
        c1261e0.m6834B2(new a(activityC4929vM23516p));
        c1261e0.mo23426t2(activityC4929vM23516p.m23624l1(), "dialog");
    }
}
