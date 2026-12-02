package p111eo;

import java.util.Objects;

/* JADX INFO: renamed from: eo.y */
/* JADX INFO: loaded from: classes3.dex */
public class C4383y {

    /* JADX INFO: renamed from: a */
    public final int f17865a;

    /* JADX INFO: renamed from: b */
    public final int f17866b;

    /* JADX INFO: renamed from: c */
    public final int f17867c;

    /* JADX INFO: renamed from: d */
    public final int f17868d;

    public C4383y(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            throw new IllegalArgumentException("lineIndex " + i10 + " must be >= 0");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("columnIndex " + i11 + " must be >= 0");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("inputIndex " + i12 + " must be >= 0");
        }
        if (i13 >= 0) {
            this.f17865a = i10;
            this.f17866b = i11;
            this.f17867c = i12;
            this.f17868d = i13;
            return;
        }
        throw new IllegalArgumentException("length " + i13 + " must be >= 0");
    }

    /* JADX INFO: renamed from: e */
    public static C4383y m21364e(int i10, int i11, int i12, int i13) {
        return new C4383y(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: a */
    public int m21365a() {
        return this.f17866b;
    }

    /* JADX INFO: renamed from: b */
    public int m21366b() {
        return this.f17867c;
    }

    /* JADX INFO: renamed from: c */
    public int m21367c() {
        return this.f17868d;
    }

    /* JADX INFO: renamed from: d */
    public int m21368d() {
        return this.f17865a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4383y c4383y = (C4383y) obj;
            if (this.f17865a == c4383y.f17865a && this.f17866b == c4383y.f17866b && this.f17867c == c4383y.f17867c && this.f17868d == c4383y.f17868d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C4383y m21369f(int i10) {
        return m21370g(i10, this.f17868d);
    }

    /* JADX INFO: renamed from: g */
    public C4383y m21370g(int i10, int i11) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("beginIndex " + i10 + " + must be >= 0");
        }
        int i12 = this.f17868d;
        if (i10 > i12) {
            throw new IndexOutOfBoundsException("beginIndex " + i10 + " must be <= length " + this.f17868d);
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("endIndex " + i11 + " + must be >= 0");
        }
        if (i11 > i12) {
            throw new IndexOutOfBoundsException("endIndex " + i11 + " must be <= length " + this.f17868d);
        }
        if (i10 <= i11) {
            return (i10 == 0 && i11 == i12) ? this : new C4383y(this.f17865a, this.f17866b + i10, this.f17867c + i10, i11 - i10);
        }
        throw new IndexOutOfBoundsException("beginIndex " + i10 + " must be <= endIndex " + i11);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f17865a), Integer.valueOf(this.f17866b), Integer.valueOf(this.f17867c), Integer.valueOf(this.f17868d));
    }

    public String toString() {
        return "SourceSpan{line=" + this.f17865a + ", column=" + this.f17866b + ", input=" + this.f17867c + ", length=" + this.f17868d + "}";
    }
}
