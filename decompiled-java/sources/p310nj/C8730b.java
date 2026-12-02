package p310nj;

import android.app.Activity;
import com.android.billingclient.api.AbstractC1689a;
import com.android.billingclient.api.C1691c;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1694f;
import java.util.List;
import p340ok.C9721q;
import p524w7.C12428b;
import p524w7.C12440e;
import p524w7.C12462k;
import p524w7.C12474o;
import p524w7.InterfaceC12432c;
import p524w7.InterfaceC12436d;
import p524w7.InterfaceC12444f;
import p524w7.InterfaceC12459j;
import p524w7.InterfaceC12465l;

/* JADX INFO: renamed from: nj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8730b implements InterfaceC8743h0 {

    /* JADX INFO: renamed from: a */
    public AbstractC1689a f33290a;

    /* JADX INFO: renamed from: j */
    public static Long m35833j(C12462k c12462k) {
        if (c12462k.m48016a() != null && c12462k.m48016a().m47977b() != null) {
            try {
                return Long.valueOf(Long.parseLong(c12462k.m48016a().m47977b()));
            } catch (NumberFormatException e10) {
                C9721q.m38951k("rbx.purchaseflow", "parsing obfuscatedProfileId failed: " + e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static String m35834k(C12462k c12462k) {
        List<String> listM48020e = c12462k.m48020e();
        if (listM48020e.size() > 0) {
            return listM48020e.get(0);
        }
        return null;
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: a */
    public boolean mo35835a() {
        return this.f33290a.mo9184d();
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: b */
    public C1692d mo35836b(String str) {
        return this.f33290a.mo9183c(str);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: c */
    public void mo35837c(C1694f c1694f, InterfaceC12459j interfaceC12459j) {
        this.f33290a.mo9186g(c1694f, interfaceC12459j);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: d */
    public void mo35838d(C12428b c12428b, InterfaceC12432c interfaceC12432c) {
        this.f33290a.mo9181a(c12428b, interfaceC12432c);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: e */
    public void mo35839e(AbstractC1689a abstractC1689a) {
        this.f33290a = abstractC1689a;
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: f */
    public void mo35840f(C12474o c12474o, InterfaceC12465l interfaceC12465l) {
        this.f33290a.mo9187h(c12474o, interfaceC12465l);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: g */
    public void mo35841g(C12440e c12440e, InterfaceC12444f interfaceC12444f) {
        this.f33290a.mo9182b(c12440e, interfaceC12444f);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: h */
    public C1692d mo35842h(Activity activity, C1691c c1691c) {
        return this.f33290a.mo9185e(activity, c1691c);
    }

    @Override // p310nj.InterfaceC8743h0
    /* JADX INFO: renamed from: i */
    public void mo35843i(InterfaceC12436d interfaceC12436d) {
        this.f33290a.mo9188i(interfaceC12436d);
    }
}
