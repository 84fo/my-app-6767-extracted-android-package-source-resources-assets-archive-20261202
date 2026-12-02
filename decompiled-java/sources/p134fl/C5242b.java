package p134fl;

import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8387a0;
import p340ok.C9721q;

/* JADX INFO: renamed from: fl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5242b implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: b */
    public static String f20760b;

    /* JADX INFO: renamed from: a */
    public final String f20761a = "rbx.platform";

    /* JADX INFO: renamed from: a */
    public static String m24299a() {
        return f20760b;
    }

    /* JADX INFO: renamed from: c */
    public static void m24300c(String str) {
        f20760b = str;
    }

    /* JADX INFO: renamed from: b */
    public final C8397f0 m24301b(C8397f0 c8397f0, String str) {
        if (str == null || !c8397f0.getMethod().equals("POST")) {
            return c8397f0;
        }
        C9721q.m38942b("rbx.platform", "XSRFTokenInterceptor.putXSRFTokenInRequest() token:" + m24299a());
        return c8397f0.m34379j().m34395m("X-CSRF-TOKEN", str).m34384b();
    }

    @Override // mv.InterfaceC8387a0
    public C8401h0 intercept(InterfaceC8387a0.a aVar) {
        String strM34446k;
        C8401h0 c8401h0Mo34176a = aVar.mo34176a(m24301b(aVar.mo34178h(), m24299a()));
        if (c8401h0Mo34176a.getCode() == 403 && (strM34446k = c8401h0Mo34176a.m34446k("X-CSRF-TOKEN")) != null) {
            C9721q.m38942b("rbx.platform", "XSRFTokenInterceptor.intercept() new token:" + strM34446k);
            m24300c(strM34446k);
        }
        return c8401h0Mo34176a;
    }
}
