package p335of;

/* JADX INFO: renamed from: of.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9662r {

    /* JADX INFO: renamed from: a */
    public final C9648e0<?> f36323a;

    /* JADX INFO: renamed from: b */
    public final int f36324b;

    /* JADX INFO: renamed from: c */
    public final int f36325c;

    public C9662r(Class<?> cls, int i10, int i11) {
        this((C9648e0<?>) C9648e0.m38654b(cls), i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public static String m38693a(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static C9662r m38694g(Class<?> cls) {
        return new C9662r(cls, 0, 0);
    }

    /* JADX INFO: renamed from: h */
    public static C9662r m38695h(Class<?> cls) {
        return new C9662r(cls, 0, 1);
    }

    /* JADX INFO: renamed from: i */
    public static C9662r m38696i(C9648e0<?> c9648e0) {
        return new C9662r(c9648e0, 0, 1);
    }

    /* JADX INFO: renamed from: j */
    public static C9662r m38697j(Class<?> cls) {
        return new C9662r(cls, 1, 0);
    }

    /* JADX INFO: renamed from: k */
    public static C9662r m38698k(C9648e0<?> c9648e0) {
        return new C9662r(c9648e0, 1, 0);
    }

    /* JADX INFO: renamed from: l */
    public static C9662r m38699l(Class<?> cls) {
        return new C9662r(cls, 1, 1);
    }

    /* JADX INFO: renamed from: m */
    public static C9662r m38700m(Class<?> cls) {
        return new C9662r(cls, 2, 0);
    }

    /* JADX INFO: renamed from: b */
    public C9648e0<?> m38701b() {
        return this.f36323a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m38702c() {
        return this.f36325c == 2;
    }

    /* JADX INFO: renamed from: d */
    public boolean m38703d() {
        return this.f36325c == 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38704e() {
        return this.f36324b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C9662r) {
            C9662r c9662r = (C9662r) obj;
            if (this.f36323a.equals(c9662r.f36323a) && this.f36324b == c9662r.f36324b && this.f36325c == c9662r.f36325c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m38705f() {
        return this.f36324b == 2;
    }

    public int hashCode() {
        return ((((this.f36323a.hashCode() ^ 1000003) * 1000003) ^ this.f36324b) * 1000003) ^ this.f36325c;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f36323a);
        sb2.append(", type=");
        int i10 = this.f36324b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(m38693a(this.f36325c));
        sb2.append("}");
        return sb2.toString();
    }

    public C9662r(C9648e0<?> c9648e0, int i10, int i11) {
        this.f36323a = (C9648e0) C9646d0.m38651c(c9648e0, "Null dependency anInterface.");
        this.f36324b = i10;
        this.f36325c = i11;
    }
}
