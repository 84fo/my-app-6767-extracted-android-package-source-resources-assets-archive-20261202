package fj;

import android.os.Bundle;
import androidx.p637lifecycle.InterfaceC0714r;
import bh.C1250b1;
import bh.C1291n0;
import bh.C1312u0;
import bh.C1324y0;
import dj.C3861g;
import p078di.C3848g;
import p078di.C3851j;

/* JADX INFO: renamed from: fj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5222b extends AbstractC5221a {

    /* JADX INFO: renamed from: b */
    public String f20722b;

    public C5222b(C1324y0 c1324y0, String str) {
        super(c1324y0.m23516p());
        this.f20722b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m24242c(InterfaceC0714r interfaceC0714r) {
        if (m24240a()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("showPremium", true);
            if (this.f20721a.findViewById(C1291n0.f5283j) == null) {
                C3861g.m19667b().m19717q("robux_buildsclub_no_container_for_purchase");
            }
            if (this.f20721a.findViewById(C1291n0.f5283j) != null) {
                C3851j c3851j = new C3851j();
                if (interfaceC0714r != null) {
                    c3851j.mo3649a().mo3678a(interfaceC0714r);
                }
                c3851j.m23463O1(bundle);
                c3851j.m7023T2(C1250b1.m6804o());
                this.f20721a.m23624l1().m23348r().m23603f("robuxPurchase").m23599b(C1291n0.f5283j, c3851j, "dialog").mo23079g();
            } else {
                bundle.putInt("dialogHeight", m24241b());
                C3848g c3848g = new C3848g();
                if (interfaceC0714r != null) {
                    c3848g.mo3649a().mo3678a(interfaceC0714r);
                }
                c3848g.m23463O1(bundle);
                c3848g.m15380q3(C1250b1.m6804o());
                c3848g.m23424r2(1, c3848g.m23415j2());
                c3848g.mo23426t2(this.f20721a.m23624l1(), "dialog");
            }
            C1312u0.m6892e("nativeMain", "buildersClub", this.f20722b);
        }
    }
}
