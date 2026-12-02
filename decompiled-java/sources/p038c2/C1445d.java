package p038c2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p064d2.C3536i;
import p064d2.C3542o;
import p609z1.C13641c;
import p609z1.C13647i;

/* JADX INFO: renamed from: c2.d */
/* JADX INFO: loaded from: classes.dex */
public class C1445d {

    /* JADX INFO: renamed from: b */
    public int f5973b;

    /* JADX INFO: renamed from: c */
    public boolean f5974c;

    /* JADX INFO: renamed from: d */
    public final C1446e f5975d;

    /* JADX INFO: renamed from: e */
    public final a f5976e;

    /* JADX INFO: renamed from: f */
    public C1445d f5977f;

    /* JADX INFO: renamed from: i */
    public C13647i f5980i;

    /* JADX INFO: renamed from: a */
    public HashSet<C1445d> f5972a = null;

    /* JADX INFO: renamed from: g */
    public int f5978g = 0;

    /* JADX INFO: renamed from: h */
    public int f5979h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c2.d$a */
    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C1445d(C1446e c1446e, a aVar) {
        this.f5975d = c1446e;
        this.f5976e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7739a(C1445d c1445d, int i10) {
        return m7740b(c1445d, i10, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7740b(C1445d c1445d, int i10, int i11, boolean z10) {
        if (c1445d == null) {
            m7755q();
            return true;
        }
        if (!z10 && !m7754p(c1445d)) {
            return false;
        }
        this.f5977f = c1445d;
        if (c1445d.f5972a == null) {
            c1445d.f5972a = new HashSet<>();
        }
        HashSet<C1445d> hashSet = this.f5977f.f5972a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f5978g = i10;
        this.f5979h = i11;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m7741c(int i10, ArrayList<C3542o> arrayList, C3542o c3542o) {
        HashSet<C1445d> hashSet = this.f5972a;
        if (hashSet != null) {
            Iterator<C1445d> it = hashSet.iterator();
            while (it.hasNext()) {
                C3536i.m18726a(it.next().f5975d, i10, arrayList, c3542o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public HashSet<C1445d> m7742d() {
        return this.f5972a;
    }

    /* JADX INFO: renamed from: e */
    public int m7743e() {
        if (this.f5974c) {
            return this.f5973b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m7744f() {
        C1445d c1445d;
        if (this.f5975d.m7803V() == 8) {
            return 0;
        }
        return (this.f5979h == Integer.MIN_VALUE || (c1445d = this.f5977f) == null || c1445d.f5975d.m7803V() != 8) ? this.f5978g : this.f5979h;
    }

    /* JADX INFO: renamed from: g */
    public final C1445d m7745g() {
        switch (this.f5976e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f5975d.f6018Q;
            case TOP:
                return this.f5975d.f6019R;
            case RIGHT:
                return this.f5975d.f6016O;
            case BOTTOM:
                return this.f5975d.f6017P;
            default:
                throw new AssertionError(this.f5976e.name());
        }
    }

    /* JADX INFO: renamed from: h */
    public C1446e m7746h() {
        return this.f5975d;
    }

    /* JADX INFO: renamed from: i */
    public C13647i m7747i() {
        return this.f5980i;
    }

    /* JADX INFO: renamed from: j */
    public C1445d m7748j() {
        return this.f5977f;
    }

    /* JADX INFO: renamed from: k */
    public a m7749k() {
        return this.f5976e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m7750l() {
        HashSet<C1445d> hashSet = this.f5972a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C1445d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m7745g().m7753o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m7751m() {
        HashSet<C1445d> hashSet = this.f5972a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m7752n() {
        return this.f5974c;
    }

    /* JADX INFO: renamed from: o */
    public boolean m7753o() {
        return this.f5977f != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m7754p(C1445d c1445d) {
        if (c1445d == null) {
            return false;
        }
        a aVarM7749k = c1445d.m7749k();
        a aVar = this.f5976e;
        if (aVarM7749k == aVar) {
            return aVar != a.BASELINE || (c1445d.m7746h().m7811Z() && m7746h().m7811Z());
        }
        switch (aVar) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z10 = aVarM7749k == a.LEFT || aVarM7749k == a.RIGHT;
                if (c1445d.m7746h() instanceof C1449h) {
                    return z10 || aVarM7749k == a.CENTER_X;
                }
                return z10;
            case TOP:
            case BOTTOM:
                boolean z11 = aVarM7749k == a.TOP || aVarM7749k == a.BOTTOM;
                if (c1445d.m7746h() instanceof C1449h) {
                    return z11 || aVarM7749k == a.CENTER_Y;
                }
                return z11;
            case BASELINE:
                return (aVarM7749k == a.LEFT || aVarM7749k == a.RIGHT) ? false : true;
            case CENTER:
                return (aVarM7749k == a.BASELINE || aVarM7749k == a.CENTER_X || aVarM7749k == a.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f5976e.name());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m7755q() {
        HashSet<C1445d> hashSet;
        C1445d c1445d = this.f5977f;
        if (c1445d != null && (hashSet = c1445d.f5972a) != null) {
            hashSet.remove(this);
            if (this.f5977f.f5972a.size() == 0) {
                this.f5977f.f5972a = null;
            }
        }
        this.f5972a = null;
        this.f5977f = null;
        this.f5978g = 0;
        this.f5979h = Integer.MIN_VALUE;
        this.f5974c = false;
        this.f5973b = 0;
    }

    /* JADX INFO: renamed from: r */
    public void m7756r() {
        this.f5974c = false;
        this.f5973b = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m7757s(C13641c c13641c) {
        C13647i c13647i = this.f5980i;
        if (c13647i == null) {
            this.f5980i = new C13647i(C13647i.a.UNRESTRICTED, null);
        } else {
            c13647i.m52000e();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m7758t(int i10) {
        this.f5973b = i10;
        this.f5974c = true;
    }

    public String toString() {
        return this.f5975d.m7862t() + ":" + this.f5976e.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m7759u(int i10) {
        if (m7753o()) {
            this.f5979h = i10;
        }
    }
}
