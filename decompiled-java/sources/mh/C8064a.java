package mh;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: mh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8064a {

    /* JADX INFO: renamed from: a */
    public long f30213a;

    /* JADX INFO: renamed from: b */
    public String f30214b;

    /* JADX INFO: renamed from: c */
    public String f30215c;

    /* JADX INFO: renamed from: d */
    public String f30216d;

    public C8064a(long j10, String str) {
        this.f30213a = j10;
        this.f30214b = str == null ? BuildConfig.FLAVOR : str;
        this.f30215c = BuildConfig.FLAVOR;
        this.f30216d = BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: a */
    public String m32844a() {
        return this.f30216d;
    }

    /* JADX INFO: renamed from: b */
    public long m32845b() {
        return this.f30213a;
    }

    /* JADX INFO: renamed from: c */
    public String m32846c() {
        return this.f30215c;
    }

    /* JADX INFO: renamed from: d */
    public String m32847d() {
        String str = this.f30214b;
        if (str != null) {
            return str;
        }
        return "User " + m32845b();
    }

    /* JADX INFO: renamed from: e */
    public void m32848e(String str) {
        this.f30216d = str;
    }

    /* JADX INFO: renamed from: f */
    public void m32849f(long j10) {
        this.f30213a = j10;
    }

    /* JADX INFO: renamed from: g */
    public void m32850g(String str) {
        this.f30215c = str;
    }

    /* JADX INFO: renamed from: h */
    public void m32851h(String str) {
        this.f30214b = str;
    }

    /* JADX INFO: renamed from: i */
    public void m32852i(C8064a c8064a) {
        if (c8064a == this) {
            return;
        }
        if (this.f30213a != c8064a.m32845b() && c8064a.m32845b() != -1) {
            m32849f(c8064a.m32845b());
        }
        if (!this.f30214b.equals(c8064a.m32847d()) && !c8064a.m32847d().isEmpty()) {
            m32851h(c8064a.m32847d());
        }
        if (!this.f30215c.equals(c8064a.m32846c()) && !c8064a.m32846c().isEmpty()) {
            m32850g(c8064a.m32846c());
        }
        if (this.f30216d.equals(c8064a.m32844a()) || c8064a.m32844a().isEmpty()) {
            return;
        }
        m32848e(c8064a.m32844a());
    }
}
