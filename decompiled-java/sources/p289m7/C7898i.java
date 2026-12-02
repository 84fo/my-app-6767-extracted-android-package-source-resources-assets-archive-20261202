package p289m7;

import p549x2.C12774c;

/* JADX INFO: renamed from: m7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7898i<T> {

    /* JADX INFO: renamed from: a */
    public T f29882a;

    /* JADX INFO: renamed from: b */
    public T f29883b;

    /* JADX INFO: renamed from: a */
    public static boolean m32401a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m32402b(T t8, T t10) {
        this.f29882a = t8;
        this.f29883b = t10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C12774c)) {
            return false;
        }
        C12774c c12774c = (C12774c) obj;
        return m32401a(c12774c.f46429a, this.f29882a) && m32401a(c12774c.f46430b, this.f29883b);
    }

    public int hashCode() {
        T t8 = this.f29882a;
        int iHashCode = t8 == null ? 0 : t8.hashCode();
        T t10 = this.f29883b;
        return iHashCode ^ (t10 != null ? t10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f29882a + " " + this.f29883b + "}";
    }
}
