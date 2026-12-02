package p340ok;

import com.github.luben.zstd.BuildConfig;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ok.e */
/* JADX INFO: loaded from: classes2.dex */
public class C9708e {

    /* JADX INFO: renamed from: a */
    public String f36517a;

    /* JADX INFO: renamed from: b */
    public String f36518b;

    /* JADX INFO: renamed from: c */
    public String f36519c;

    /* JADX INFO: renamed from: d */
    public String f36520d;

    public C9708e(String str) {
        C9721q.m38948h("rbx.baseurl", "Incoming base url: " + str);
        String strM38915f = m38915f(m38914e(str));
        if (strM38915f.startsWith("www.")) {
            this.f36517a = strM38915f;
            this.f36519c = strM38915f.substring(4);
        } else {
            this.f36517a = "www." + strM38915f;
            this.f36519c = strM38915f;
        }
        this.f36518b = this.f36517a + "/";
        this.f36520d = this.f36519c + "/";
    }

    /* JADX INFO: renamed from: a */
    public String m38910a() {
        return this.f36519c;
    }

    /* JADX INFO: renamed from: b */
    public String m38911b() {
        return this.f36520d;
    }

    /* JADX INFO: renamed from: c */
    public String m38912c() {
        return this.f36517a;
    }

    /* JADX INFO: renamed from: d */
    public String m38913d() {
        return this.f36518b;
    }

    /* JADX INFO: renamed from: e */
    public final String m38914e(String str) {
        return Pattern.compile("^http:/*|^https:/*", 2).matcher(str).replaceFirst(BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: f */
    public final String m38915f(String str) {
        return str.replaceAll("/+$", BuildConfig.FLAVOR);
    }

    public String toString() {
        return "BaseUrl{url='" + this.f36517a + "'}";
    }
}
