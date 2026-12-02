package ao;

import co.C1680c;
import co.C1682e;
import fo.C5275i;
import fo.C5276j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p111eo.C4374p;
import p111eo.C4383y;
import p156go.C5973h;
import p156go.C5974i;

/* JADX INFO: renamed from: ao.w */
/* JADX INFO: loaded from: classes3.dex */
public class C0873w {

    /* JADX INFO: renamed from: e */
    public StringBuilder f4029e;

    /* JADX INFO: renamed from: f */
    public String f4030f;

    /* JADX INFO: renamed from: g */
    public char f4031g;

    /* JADX INFO: renamed from: h */
    public StringBuilder f4032h;

    /* JADX INFO: renamed from: a */
    public b f4025a = b.START_DEFINITION;

    /* JADX INFO: renamed from: b */
    public final List<C5275i> f4026b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<C4374p> f4027c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final List<C4383y> f4028d = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f4033i = false;

    /* JADX INFO: renamed from: ao.w$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4034a;

        static {
            int[] iArr = new int[b.values().length];
            f4034a = iArr;
            try {
                iArr[b.START_DEFINITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4034a[b.LABEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4034a[b.DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4034a[b.START_TITLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4034a[b.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: ao.w$b */
    public enum b {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    /* JADX INFO: renamed from: i */
    public static <T> void m5291i(int i10, List<T> list) {
        if (i10 >= list.size()) {
            list.clear();
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            list.remove(list.size() - 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5292a(C4383y c4383y) {
        this.f4028d.add(c4383y);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5293b(C5974i c5974i) {
        c5974i.m26272r();
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9127b(c5974i)) {
            return false;
        }
        String strM24419c = c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c();
        if (strM24419c.startsWith("<")) {
            strM24419c = strM24419c.substring(1, strM24419c.length() - 1);
        }
        this.f4030f = strM24419c;
        int iM26272r = c5974i.m26272r();
        if (!c5974i.m26260e()) {
            this.f4033i = true;
            this.f4026b.clear();
        } else if (iM26272r == 0) {
            return false;
        }
        this.f4025a = b.START_TITLE;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m5294c() {
        if (this.f4033i) {
            String strM9123e = C1680c.m9123e(this.f4030f);
            StringBuilder sb2 = this.f4032h;
            C4374p c4374p = new C4374p(this.f4029e.toString(), strM9123e, sb2 != null ? C1680c.m9123e(sb2.toString()) : null);
            c4374p.m21354l(this.f4028d);
            this.f4028d.clear();
            this.f4027c.add(c4374p);
            this.f4029e = null;
            this.f4033i = false;
            this.f4030f = null;
            this.f4032h = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public List<C4374p> m5295d() {
        m5294c();
        return this.f4027c;
    }

    /* JADX INFO: renamed from: e */
    public C5276j m5296e() {
        return C5276j.m24417h(this.f4026b);
    }

    /* JADX INFO: renamed from: f */
    public List<C4383y> m5297f() {
        return this.f4028d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5298g(C5974i c5974i) {
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9129d(c5974i)) {
            return false;
        }
        this.f4029e.append(c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c());
        if (!c5974i.m26260e()) {
            this.f4029e.append('\n');
            return true;
        }
        if (!c5974i.m26264i(']') || !c5974i.m26264i(':') || this.f4029e.length() > 999 || C1680c.m9121c(this.f4029e.toString()).isEmpty()) {
            return false;
        }
        this.f4025a = b.DESTINATION;
        c5974i.m26272r();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m5299h(C5275i c5275i) {
        boolean zM5301k;
        this.f4026b.add(c5275i);
        if (this.f4025a == b.PARAGRAPH) {
            return;
        }
        C5974i c5974iM26255k = C5974i.m26255k(C5276j.m24416g(c5275i));
        while (c5974iM26255k.m26260e()) {
            int i10 = a.f4034a[this.f4025a.ordinal()];
            if (i10 == 1) {
                zM5301k = m5301k(c5974iM26255k);
            } else if (i10 == 2) {
                zM5301k = m5298g(c5974iM26255k);
            } else if (i10 == 3) {
                zM5301k = m5293b(c5974iM26255k);
            } else if (i10 == 4) {
                zM5301k = m5302l(c5974iM26255k);
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException("Unknown parsing state: " + this.f4025a);
                }
                zM5301k = m5303m(c5974iM26255k);
            }
            if (!zM5301k) {
                this.f4025a = b.PARAGRAPH;
                m5294c();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public List<C4383y> m5300j(int i10) {
        List<C4383y> list = this.f4028d;
        List<C4383y> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list.subList(Math.max(list.size() - i10, 0), this.f4028d.size())));
        m5291i(i10, this.f4026b);
        m5291i(i10, this.f4028d);
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m5301k(C5974i c5974i) {
        m5294c();
        c5974i.m26272r();
        if (!c5974i.m26264i('[')) {
            return false;
        }
        this.f4025a = b.LABEL;
        this.f4029e = new StringBuilder();
        if (c5974i.m26260e()) {
            return true;
        }
        this.f4029e.append('\n');
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5302l(C5974i c5974i) {
        c5974i.m26272r();
        if (!c5974i.m26260e()) {
            this.f4025a = b.START_DEFINITION;
            return true;
        }
        this.f4031g = (char) 0;
        char cM26266l = c5974i.m26266l();
        if (cM26266l == '\"' || cM26266l == '\'') {
            this.f4031g = cM26266l;
        } else if (cM26266l == '(') {
            this.f4031g = ')';
        }
        if (this.f4031g != 0) {
            this.f4025a = b.TITLE;
            this.f4032h = new StringBuilder();
            c5974i.m26263h();
            if (!c5974i.m26260e()) {
                this.f4032h.append('\n');
            }
        } else {
            this.f4025a = b.START_DEFINITION;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5303m(C5974i c5974i) {
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9131f(c5974i, this.f4031g)) {
            this.f4032h = null;
            return false;
        }
        this.f4032h.append(c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c());
        if (!c5974i.m26260e()) {
            this.f4032h.append('\n');
            return true;
        }
        c5974i.m26263h();
        c5974i.m26272r();
        if (c5974i.m26260e()) {
            this.f4032h = null;
            return false;
        }
        this.f4033i = true;
        this.f4026b.clear();
        this.f4025a = b.START_DEFINITION;
        return true;
    }
}
