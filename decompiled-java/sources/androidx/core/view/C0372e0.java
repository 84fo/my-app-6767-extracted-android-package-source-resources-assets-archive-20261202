package androidx.core.view;

import android.graphics.Point;
import android.view.RoundedCorner;

/* JADX INFO: renamed from: androidx.core.view.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0372e0 {

    /* JADX INFO: renamed from: a */
    public final int f2099a;

    /* JADX INFO: renamed from: b */
    public final int f2100b;

    /* JADX INFO: renamed from: c */
    public final Point f2101c;

    public C0372e0(int i10, int i11, int i12, int i13) {
        this.f2099a = i10;
        this.f2100b = i11;
        this.f2101c = new Point(i12, i13);
    }

    /* JADX INFO: renamed from: f */
    public static int m2124f(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                if (i10 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException("Invalid position: " + i10);
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m2125g(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                if (i10 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException("Invalid position: " + i10);
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public static RoundedCorner m2126h(C0372e0 c0372e0) {
        if (c0372e0 == null) {
            return null;
        }
        C0369d0.m2084a();
        return C0366c0.m2061a(m2125g(c0372e0.m2130c()), c0372e0.m2132e(), c0372e0.m2128a(), c0372e0.m2129b());
    }

    /* JADX INFO: renamed from: i */
    public static C0372e0 m2127i(RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            return new C0372e0(m2124f(roundedCorner.getPosition()), roundedCorner.getRadius(), roundedCorner.getCenter());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m2128a() {
        return this.f2101c.x;
    }

    /* JADX INFO: renamed from: b */
    public int m2129b() {
        return this.f2101c.y;
    }

    /* JADX INFO: renamed from: c */
    public int m2130c() {
        return this.f2099a;
    }

    /* JADX INFO: renamed from: d */
    public final String m2131d(int i10) {
        if (i10 == 0) {
            return "TopLeft";
        }
        if (i10 == 1) {
            return "TopRight";
        }
        if (i10 != 2) {
            return i10 != 3 ? "Invalid" : "BottomLeft";
        }
        return "BottomRight";
    }

    /* JADX INFO: renamed from: e */
    public int m2132e() {
        return this.f2100b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0372e0) {
            C0372e0 c0372e0 = (C0372e0) obj;
            if (this.f2099a == c0372e0.f2099a && this.f2100b == c0372e0.f2100b && this.f2101c.equals(c0372e0.f2101c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f2099a * 31) + this.f2100b) * 31) + this.f2101c.hashCode();
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + m2131d(this.f2099a) + ", radius=" + this.f2100b + ", center=" + this.f2101c + '}';
    }

    public C0372e0(int i10, int i11, Point point) {
        this(i10, i11, point.x, point.y);
    }
}
