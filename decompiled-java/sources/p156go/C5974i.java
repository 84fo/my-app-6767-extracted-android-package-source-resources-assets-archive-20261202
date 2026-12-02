package p156go;

import com.github.luben.zstd.BuildConfig;
import fo.C5275i;
import fo.C5276j;
import java.util.List;
import jo.InterfaceC6901c;
import p111eo.C4383y;

/* JADX INFO: renamed from: go.i */
/* JADX INFO: loaded from: classes3.dex */
public class C5974i {

    /* JADX INFO: renamed from: a */
    public final List<C5275i> f23172a;

    /* JADX INFO: renamed from: b */
    public int f23173b;

    /* JADX INFO: renamed from: c */
    public int f23174c;

    /* JADX INFO: renamed from: d */
    public C5275i f23175d = C5275i.m24411c(BuildConfig.FLAVOR, null);

    /* JADX INFO: renamed from: e */
    public int f23176e = 0;

    public C5974i(List<C5275i> list, int i10, int i11) {
        this.f23172a = list;
        this.f23173b = i10;
        this.f23174c = i11;
        if (list.isEmpty()) {
            return;
        }
        m26256a(i10, i11);
        m26270p(list.get(i10));
    }

    /* JADX INFO: renamed from: k */
    public static C5974i m26255k(C5276j c5276j) {
        return new C5974i(c5276j.m24420d(), 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m26256a(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f23172a.size()) {
            throw new IllegalArgumentException("Line index " + i10 + " out of range, number of lines: " + this.f23172a.size());
        }
        C5275i c5275i = this.f23172a.get(i10);
        if (i11 < 0 || i11 > c5275i.m24412a().length()) {
            throw new IllegalArgumentException("Index " + i11 + " out of range, line length: " + c5275i.m24412a().length());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m26257b(char c10) {
        int i10 = 0;
        while (true) {
            char cM26266l = m26266l();
            if (cM26266l == 0) {
                return -1;
            }
            if (cM26266l == c10) {
                return i10;
            }
            i10++;
            m26263h();
        }
    }

    /* JADX INFO: renamed from: c */
    public int m26258c(InterfaceC6901c interfaceC6901c) {
        int i10 = 0;
        while (true) {
            char cM26266l = m26266l();
            if (cM26266l == 0) {
                return -1;
            }
            if (interfaceC6901c.mo28996a(cM26266l)) {
                return i10;
            }
            i10++;
            m26263h();
        }
    }

    /* JADX INFO: renamed from: d */
    public C5276j m26259d(C5973h c5973h, C5973h c5973h2) {
        int i10 = c5973h.f23170a;
        if (i10 == c5973h2.f23170a) {
            C5275i c5275i = this.f23172a.get(i10);
            CharSequence charSequenceSubSequence = c5275i.m24412a().subSequence(c5973h.f23171b, c5973h2.f23171b);
            C4383y c4383yM24413b = c5275i.m24413b();
            return C5276j.m24416g(C5275i.m24411c(charSequenceSubSequence, c4383yM24413b != null ? c4383yM24413b.m21370g(c5973h.f23171b, c5973h2.f23171b) : null));
        }
        C5276j c5276jM24415b = C5276j.m24415b();
        C5275i c5275i2 = this.f23172a.get(c5973h.f23170a);
        c5276jM24415b.m24418a(c5275i2.m24414d(c5973h.f23171b, c5275i2.m24412a().length()));
        int i11 = c5973h.f23170a;
        while (true) {
            i11++;
            int i12 = c5973h2.f23170a;
            if (i11 >= i12) {
                c5276jM24415b.m24418a(this.f23172a.get(i12).m24414d(0, c5973h2.f23171b));
                return c5276jM24415b;
            }
            c5276jM24415b.m24418a(this.f23172a.get(i11));
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m26260e() {
        return this.f23174c < this.f23176e || this.f23173b < this.f23172a.size() - 1;
    }

    /* JADX INFO: renamed from: f */
    public int m26261f(InterfaceC6901c interfaceC6901c) {
        int i10 = 0;
        while (interfaceC6901c.mo28996a(m26266l())) {
            i10++;
            m26263h();
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public int m26262g(char c10) {
        int i10 = 0;
        while (m26266l() == c10) {
            i10++;
            m26263h();
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public void m26263h() {
        int i10 = this.f23174c + 1;
        this.f23174c = i10;
        if (i10 > this.f23176e) {
            int i11 = this.f23173b + 1;
            this.f23173b = i11;
            if (i11 < this.f23172a.size()) {
                m26270p(this.f23172a.get(this.f23173b));
            } else {
                m26270p(C5275i.m24411c(BuildConfig.FLAVOR, null));
            }
            this.f23174c = 0;
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m26264i(char c10) {
        if (m26266l() != c10) {
            return false;
        }
        m26263h();
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean m26265j(String str) {
        int i10 = this.f23174c;
        if (i10 >= this.f23176e || i10 + str.length() > this.f23176e) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (this.f23175d.m24412a().charAt(this.f23174c + i11) != str.charAt(i11)) {
                return false;
            }
        }
        this.f23174c += str.length();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public char m26266l() {
        if (this.f23174c < this.f23176e) {
            return this.f23175d.m24412a().charAt(this.f23174c);
        }
        return this.f23173b < this.f23172a.size() + (-1) ? '\n' : (char) 0;
    }

    /* JADX INFO: renamed from: m */
    public int m26267m() {
        if (this.f23174c >= this.f23176e) {
            return this.f23173b < this.f23172a.size() + (-1) ? 10 : 0;
        }
        char cCharAt = this.f23175d.m24412a().charAt(this.f23174c);
        if (!Character.isHighSurrogate(cCharAt) || this.f23174c + 1 >= this.f23176e) {
            return cCharAt;
        }
        char cCharAt2 = this.f23175d.m24412a().charAt(this.f23174c + 1);
        return Character.isLowSurrogate(cCharAt2) ? Character.toCodePoint(cCharAt, cCharAt2) : cCharAt;
    }

    /* JADX INFO: renamed from: n */
    public int m26268n() {
        int i10 = this.f23174c;
        if (i10 <= 0) {
            return this.f23173b > 0 ? 10 : 0;
        }
        int i11 = i10 - 1;
        char cCharAt = this.f23175d.m24412a().charAt(i11);
        if (Character.isLowSurrogate(cCharAt) && i11 > 0) {
            char cCharAt2 = this.f23175d.m24412a().charAt(i10 - 2);
            if (Character.isHighSurrogate(cCharAt2)) {
                return Character.toCodePoint(cCharAt2, cCharAt);
            }
        }
        return cCharAt;
    }

    /* JADX INFO: renamed from: o */
    public C5973h m26269o() {
        return new C5973h(this.f23173b, this.f23174c);
    }

    /* JADX INFO: renamed from: p */
    public final void m26270p(C5275i c5275i) {
        this.f23175d = c5275i;
        this.f23176e = c5275i.m24412a().length();
    }

    /* JADX INFO: renamed from: q */
    public void m26271q(C5973h c5973h) {
        m26256a(c5973h.f23170a, c5973h.f23171b);
        int i10 = c5973h.f23170a;
        this.f23173b = i10;
        this.f23174c = c5973h.f23171b;
        m26270p(this.f23172a.get(i10));
    }

    /* JADX INFO: renamed from: r */
    public int m26272r() {
        int i10 = 0;
        while (true) {
            char cM26266l = m26266l();
            if (cM26266l != ' ') {
                switch (cM26266l) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return i10;
                }
            }
            i10++;
            m26263h();
        }
    }
}
