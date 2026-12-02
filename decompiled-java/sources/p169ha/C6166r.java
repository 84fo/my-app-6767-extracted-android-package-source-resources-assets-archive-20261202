package p169ha;

/* JADX INFO: renamed from: ha.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6166r {

    /* JADX INFO: renamed from: d */
    public static final C6166r f23525d = new C6166r(new C6165q(null));

    /* JADX INFO: renamed from: a */
    public final boolean f23526a;

    /* JADX INFO: renamed from: b */
    public final boolean f23527b;

    /* JADX INFO: renamed from: c */
    public final boolean f23528c;

    public C6166r(C6165q c6165q) {
        this.f23526a = c6165q.m26777e();
        this.f23527b = c6165q.m26778f();
        this.f23528c = c6165q.m26779g();
    }

    /* JADX INFO: renamed from: d */
    public static C6165q m26780d() {
        return new C6165q(null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26781a() {
        return this.f23526a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26782b() {
        return this.f23527b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26783c() {
        return this.f23528c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6166r.class == obj.getClass()) {
            C6166r c6166r = (C6166r) obj;
            if (this.f23526a == c6166r.f23526a && this.f23527b == c6166r.f23527b && this.f23528c == c6166r.f23528c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f23526a ? 1 : 0) * 31) + (this.f23527b ? 1 : 0)) * 31) + (this.f23528c ? 1 : 0);
    }

    public /* synthetic */ C6166r(C6165q c6165q, byte[] bArr) {
        this(c6165q);
    }
}
