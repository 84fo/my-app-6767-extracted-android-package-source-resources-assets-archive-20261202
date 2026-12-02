package cl;

import android.graphics.Point;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* JADX INFO: renamed from: cl.i */
/* JADX INFO: loaded from: classes2.dex */
public class C1674i {

    /* JADX INFO: renamed from: a */
    public int f7235a;

    /* JADX INFO: renamed from: b */
    public Point f7236b;

    /* JADX INFO: renamed from: c */
    public Point f7237c;

    /* JADX INFO: renamed from: d */
    public Point f7238d;

    /* JADX INFO: renamed from: e */
    public String f7239e;

    /* JADX INFO: renamed from: f */
    public String f7240f;

    /* JADX INFO: renamed from: g */
    public String f7241g;

    /* JADX INFO: renamed from: h */
    public String f7242h;

    /* JADX INFO: renamed from: i */
    public String f7243i;

    /* JADX INFO: renamed from: j */
    public String f7244j;

    /* JADX INFO: renamed from: k */
    public boolean f7245k;

    /* JADX INFO: renamed from: l */
    public boolean f7246l;

    /* JADX INFO: renamed from: m */
    public boolean f7247m;

    /* JADX INFO: renamed from: n */
    public boolean f7248n;

    /* JADX INFO: renamed from: o */
    public boolean f7249o;

    /* JADX INFO: renamed from: a */
    public C1674i m9093a(String str) {
        this.f7240f = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C1674i m9094b(String str) {
        this.f7244j = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m9095c() {
        String strM9100h = m9100h();
        Locale locale = Locale.ROOT;
        String str = this.f7244j;
        String str2 = String.format(locale, "Mozilla/5.0 (%dMB; %dx%d; %dx%d; %dx%d; %s; %s) %s (KHTML, like Gecko)  ROBLOX Android App %s %s Hybrid()%s  %s", Integer.valueOf(this.f7235a), Integer.valueOf(this.f7236b.x), Integer.valueOf(this.f7236b.y), Integer.valueOf(this.f7237c.x), Integer.valueOf(this.f7237c.y), Integer.valueOf(this.f7238d.x), Integer.valueOf(this.f7238d.y), m9107o(this.f7239e), this.f7240f, this.f7241g, this.f7242h, strM9100h, this.f7249o ? " AndroidPioneer" : BuildConfig.FLAVOR, String.format(locale, "%s RobloxApp/%s (%s; %s)", str, this.f7242h, this.f7243i, str));
        if (!this.f7246l) {
            return str2;
        }
        return str2 + " ChromeOS";
    }

    /* JADX INFO: renamed from: d */
    public C1674i m9096d(String str) {
        this.f7239e = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C1674i m9097e(String str) {
        this.f7243i = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C1674i m9098f(Point point) {
        this.f7238d = point;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C1674i m9099g(Point point) {
        this.f7237c = point;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public String m9100h() {
        if (this.f7247m) {
            return "VR";
        }
        if (this.f7245k) {
            return "Phone";
        }
        return this.f7248n ? "TV" : "Tablet";
    }

    /* JADX INFO: renamed from: i */
    public C1674i m9101i(boolean z10) {
        this.f7246l = z10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C1674i m9102j(boolean z10) {
        this.f7245k = z10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C1674i m9103k(boolean z10) {
        this.f7249o = z10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C1674i m9104l(boolean z10) {
        this.f7248n = z10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C1674i m9105m(boolean z10) {
        this.f7247m = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C1674i m9106n(int i10) {
        this.f7235a = i10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public String m9107o(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb2.append('_');
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public C1674i m9108p(Point point) {
        this.f7236b = point;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C1674i m9109q(String str) {
        this.f7242h = str;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C1674i m9110r(String str) {
        this.f7241g = str;
        return this;
    }
}
