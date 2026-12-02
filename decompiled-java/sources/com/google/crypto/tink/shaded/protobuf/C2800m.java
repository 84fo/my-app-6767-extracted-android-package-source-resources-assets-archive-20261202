package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C2800m extends AbstractC2770c<Double> implements C2765a0.b, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2800m f11015d = new C2800m(new double[0], 0, false);

    /* JADX INFO: renamed from: b */
    public double[] f11016b;

    /* JADX INFO: renamed from: c */
    public int f11017c;

    public C2800m() {
        this(new double[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m14317f(int i10) {
        if (i10 < 0 || i10 >= this.f11017c) {
            throw new IndexOutOfBoundsException(m14318i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m14318i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f11017c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m13767a();
        C2765a0.m13736a(collection);
        if (!(collection instanceof C2800m)) {
            return super.addAll(collection);
        }
        C2800m c2800m = (C2800m) collection;
        int i10 = c2800m.f11017c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f11017c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f11016b;
        if (i12 > dArr.length) {
            this.f11016b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2800m.f11016b, 0, this.f11016b, this.f11017c, c2800m.f11017c);
        this.f11017c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Double d10) {
        m14322e(i10, d10.doubleValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d10) {
        m14321d(d10.doubleValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m14321d(double d10) {
        m13767a();
        int i10 = this.f11017c;
        double[] dArr = this.f11016b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f11016b = dArr2;
        }
        double[] dArr3 = this.f11016b;
        int i11 = this.f11017c;
        this.f11017c = i11 + 1;
        dArr3[i11] = d10;
    }

    /* JADX INFO: renamed from: e */
    public final void m14322e(int i10, double d10) {
        int i11;
        m13767a();
        if (i10 < 0 || i10 > (i11 = this.f11017c)) {
            throw new IndexOutOfBoundsException(m14318i(i10));
        }
        double[] dArr = this.f11016b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f11016b, i10, dArr2, i10 + 1, this.f11017c - i10);
            this.f11016b = dArr2;
        }
        this.f11016b[i10] = d10;
        this.f11017c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2800m)) {
            return super.equals(obj);
        }
        C2800m c2800m = (C2800m) obj;
        if (this.f11017c != c2800m.f11017c) {
            return false;
        }
        double[] dArr = c2800m.f11016b;
        for (int i10 = 0; i10 < this.f11017c; i10++) {
            if (Double.doubleToLongBits(this.f11016b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Double get(int i10) {
        return Double.valueOf(m14324h(i10));
    }

    /* JADX INFO: renamed from: h */
    public double m14324h(int i10) {
        m14317f(i10);
        return this.f11016b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM13741f = 1;
        for (int i10 = 0; i10 < this.f11017c; i10++) {
            iM13741f = (iM13741f * 31) + C2765a0.m13741f(Double.doubleToLongBits(this.f11016b[i10]));
        }
        return iM13741f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f11016b[i10] == dDoubleValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2765a0.b mo13747p(int i10) {
        if (i10 >= this.f11017c) {
            return new C2800m(Arrays.copyOf(this.f11016b, i10), this.f11017c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double remove(int i10) {
        m13767a();
        m14317f(i10);
        double[] dArr = this.f11016b;
        double d10 = dArr[i10];
        int i11 = this.f11017c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f11017c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Double set(int i10, Double d10) {
        return Double.valueOf(m14328n(i10, d10.doubleValue()));
    }

    /* JADX INFO: renamed from: n */
    public double m14328n(int i10, double d10) {
        m13767a();
        m14317f(i10);
        double[] dArr = this.f11016b;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m13767a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f11016b;
        System.arraycopy(dArr, i11, dArr, i10, this.f11017c - i11);
        this.f11017c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11017c;
    }

    public C2800m(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f11016b = dArr;
        this.f11017c = i10;
    }
}
