package p079dl;

import java.util.Map;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import p134fl.C5242b;
import p340ok.C9721q;

/* JADX INFO: renamed from: dl.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3870g {
    /* JADX INFO: renamed from: a */
    public C8401h0 m19786a(C8393d0 c8393d0, String str, String str2, Map<String, String> map, String str3) {
        return m19787b(c8393d0, str, str2, map, str3, false);
    }

    /* JADX INFO: renamed from: b */
    public C8401h0 m19787b(C8393d0 c8393d0, String str, String str2, Map<String, String> map, String str3, boolean z10) {
        return m19788c(c8393d0, new C8397f0.a(), str, str2, map, str3, false);
    }

    /* JADX INFO: renamed from: c */
    public C8401h0 m19788c(C8393d0 c8393d0, C8397f0.a aVar, String str, String str2, Map<String, String> map, String str3, boolean z10) {
        String str4;
        aVar.m34402t(str);
        if (map != null) {
            for (String str5 : map.keySet()) {
                String str6 = map.get(str5);
                if (str5 != null && str6 != null) {
                    aVar.m34395m(str5, str6);
                }
            }
        }
        if (str2 != null) {
            String str7 = str3 == null ? "application/x-www-form-urlencoded;charset=UTF-8" : str3;
            aVar.m34398p(AbstractC8399g0.m34406d(C8389b0.m34184g(str7), str2));
            String strM24299a = C5242b.m24299a();
            if (strM24299a != null) {
                aVar.m34395m("X-CSRF-TOKEN", strM24299a);
            }
            str4 = str7;
        } else {
            str4 = str3;
        }
        C8401h0 c8401h0Mo34365j = c8393d0.mo34289a(aVar.m34384b()).mo34365j();
        if (c8401h0Mo34365j.getCode() == 403) {
            String strM34446k = c8401h0Mo34365j.m34446k("X-CSRF-TOKEN");
            if (!z10 && strM34446k != null) {
                C9721q.m38942b("rbx.platform", "XSRF: got token. retrying");
                C5242b.m24300c(strM34446k);
                return m19787b(c8393d0, str, str2, map, str4, true);
            }
            if (z10) {
                C9721q.m38942b("rbx.platform", "XSRF Error: retry already attempted. Will not retry");
                return c8401h0Mo34365j;
            }
            C9721q.m38942b("rbx.platform", "XSRF Error: token not present in response. Will not retry");
        }
        return c8401h0Mo34365j;
    }
}
