package p294mi;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: mi.j */
/* JADX INFO: loaded from: classes2.dex */
public class C8075j {

    /* JADX INFO: renamed from: a */
    public a f30232a;

    /* JADX INFO: renamed from: e */
    public int f30236e;

    /* JADX INFO: renamed from: g */
    public boolean f30238g;

    /* JADX INFO: renamed from: b */
    public String f30233b = null;

    /* JADX INFO: renamed from: c */
    public String f30234c = null;

    /* JADX INFO: renamed from: d */
    public byte[] f30235d = null;

    /* JADX INFO: renamed from: f */
    public long f30237f = 0;

    /* JADX INFO: renamed from: h */
    public String f30239h = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: mi.j$a */
    public enum a {
        GET,
        POST
    }

    /* JADX INFO: renamed from: a */
    public String m32884a() {
        String str = this.f30233b;
        return str == null ? BuildConfig.FLAVOR : str;
    }

    /* JADX INFO: renamed from: b */
    public int m32885b() {
        return this.f30236e;
    }

    /* JADX INFO: renamed from: c */
    public void m32886c(String str) {
        this.f30239h = str;
    }

    /* JADX INFO: renamed from: d */
    public void m32887d(String str) {
        this.f30233b = str;
    }

    /* JADX INFO: renamed from: e */
    public String m32888e() {
        return this.f30234c;
    }

    public String toString() {
        return "HTTP Response for URL: " + this.f30234c + "\nRequest Type: " + this.f30232a + "\nResponse Body: " + this.f30233b + "\nResponse Code: " + this.f30236e;
    }
}
