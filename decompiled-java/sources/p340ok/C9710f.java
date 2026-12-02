package p340ok;

import bh.C1250b1;

/* JADX INFO: renamed from: ok.f */
/* JADX INFO: loaded from: classes2.dex */
public class C9710f {
    /* JADX INFO: renamed from: c */
    public static String m38919c(String str) {
        if (str == null || str.startsWith("https://") || str.startsWith("http://")) {
            return str;
        }
        if (str.contains(C1250b1.m6733H())) {
            return "https://" + str;
        }
        return C1250b1.m6788g() + str;
    }

    /* JADX INFO: renamed from: a */
    public String m38920a(String str) {
        return str + "/";
    }

    /* JADX INFO: renamed from: b */
    public String m38921b(String str) {
        return str.substring(0, str.indexOf("."));
    }

    /* JADX INFO: renamed from: d */
    public String m38922d(String str) {
        if (str.endsWith("//")) {
            return m38923e(str);
        }
        return !str.endsWith("/") ? m38920a(str) : str;
    }

    /* JADX INFO: renamed from: e */
    public String m38923e(String str) {
        return str.replaceAll("/+$", "/");
    }
}
