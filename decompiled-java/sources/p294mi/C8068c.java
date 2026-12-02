package p294mi;

import android.content.Context;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import mv.C8393d0;
import mv.C8401h0;
import p079dl.C3870g;
import p079dl.C3873j;
import p340ok.C9721q;

/* JADX INFO: renamed from: mi.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8068c {

    /* JADX INFO: renamed from: a */
    public static C3873j f30230a;

    /* JADX INFO: renamed from: mi.c$a */
    public static class a {
    }

    /* JADX INFO: renamed from: a */
    public static void m32869a() {
        f30230a = null;
        CookieHandler.setDefault(null);
    }

    /* JADX INFO: renamed from: b */
    public static C8075j m32870b(String str, String str2, a[] aVarArr, String str3) {
        return m32872d(C1672g.m9083b(), str, str2, aVarArr, str3);
    }

    /* JADX INFO: renamed from: c */
    public static C8075j m32871c(String str, String str2, a[] aVarArr, String str3, int i10, int i11) {
        C8393d0 c8393d0M9083b = C1672g.m9083b();
        if (i10 >= 0 || i11 >= 0) {
            C8393d0.a aVarM34275A = c8393d0M9083b.m34275A();
            if (i10 >= 0) {
                aVarM34275A.m34340f(i10, TimeUnit.MILLISECONDS);
            }
            if (i11 >= 0) {
                aVarM34275A.m34331T(i11, TimeUnit.MILLISECONDS);
            }
            c8393d0M9083b = aVarM34275A.m34337c();
        }
        return m32872d(c8393d0M9083b, str, str2, aVarArr, str3);
    }

    /* JADX INFO: renamed from: d */
    public static C8075j m32872d(C8393d0 c8393d0, String str, String str2, a[] aVarArr, String str3) {
        String str4;
        HashMap map = new HashMap();
        if (aVarArr != null && aVarArr.length > 0) {
            a aVar = aVarArr[0];
            throw null;
        }
        C8075j c8075j = new C8075j();
        c8075j.f30232a = str2 == null ? C8075j.a.GET : C8075j.a.POST;
        c8075j.f30234c = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                str4 = str;
                try {
                    C8401h0 c8401h0M19786a = new C3870g().m19786a(c8393d0, str4, str2, map, str3);
                    c8075j.f30236e = c8401h0M19786a.getCode();
                    c8075j.m32887d(c8401h0M19786a.getBody().m34484h());
                    c8075j.m32886c(c8401h0M19786a.m34447m("Last-Modified", BuildConfig.FLAVOR));
                } catch (SSLHandshakeException e10) {
                    e = e10;
                    C9721q.m38951k("rbx.httpagent", "SSLHandshakeException initial newCall(): url = " + str4 + ", exception = " + e);
                    c8075j.f30238g = true;
                } catch (IOException e11) {
                    e = e11;
                    C9721q.m38951k("rbx.httpagent", "IOException initial newCall(): url = " + str4 + ", exception = " + e);
                }
            } catch (NullPointerException unused) {
                C9721q.m38951k("rbx.httpagent", "null url in newCall()");
            }
        } catch (SSLHandshakeException e12) {
            e = e12;
            str4 = str;
        } catch (IOException e13) {
            e = e13;
            str4 = str;
        }
        c8075j.f30237f = System.currentTimeMillis() - jCurrentTimeMillis;
        return c8075j;
    }

    /* JADX INFO: renamed from: e */
    public static void m32873e(Context context) {
        if (f30230a == null) {
            C3873j c3873jM19806e = C3873j.m19806e();
            f30230a = c3873jM19806e;
            CookieHandler.setDefault(c3873jM19806e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m32874f(File file, String str) {
    }

    /* JADX INFO: renamed from: g */
    public static void m32875g() {
    }

    /* JADX INFO: renamed from: h */
    public static void m32876h() {
    }

    /* JADX INFO: renamed from: i */
    public static C8075j m32877i(String str, String str2, a[] aVarArr) {
        return m32879k(str, str2, aVarArr, null);
    }

    /* JADX INFO: renamed from: j */
    public static C8075j m32878j(String str, String str2, a[] aVarArr, String str3) {
        return m32879k(str, str2, aVarArr, str3);
    }

    /* JADX INFO: renamed from: k */
    public static C8075j m32879k(String str, String str2, a[] aVarArr, String str3) {
        return m32870b(str, str2, aVarArr, str3);
    }

    /* JADX INFO: renamed from: l */
    public static C8075j m32880l(String str, String str2, a[] aVarArr, String str3, int i10, int i11) {
        return m32871c(str, str2, aVarArr, str3, i10, i11);
    }
}
