package p549x2;

/* JADX INFO: renamed from: x2.c */
/* JADX INFO: loaded from: classes.dex */
public class C12774c<F, S> {

    /* JADX INFO: renamed from: a */
    public final F f46429a;

    /* JADX INFO: renamed from: b */
    public final S f46430b;

    public C12774c(F f10, S s8) {
        this.f46429a = f10;
        this.f46430b = s8;
    }

    /* JADX INFO: renamed from: a */
    public static <A, B> C12774c<A, B> m48577a(A a10, B b) {
        return new C12774c<>(a10, b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C12774c)) {
            return false;
        }
        C12774c c12774c = (C12774c) obj;
        return C12773b.m48572a(c12774c.f46429a, this.f46429a) && C12773b.m48572a(c12774c.f46430b, this.f46430b);
    }

    public int hashCode() {
        F f10 = this.f46429a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s8 = this.f46430b;
        return iHashCode ^ (s8 != null ? s8.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f46429a + " " + this.f46430b + "}";
    }
}
