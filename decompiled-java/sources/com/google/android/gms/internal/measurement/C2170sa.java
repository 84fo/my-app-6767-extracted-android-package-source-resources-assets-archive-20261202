package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.sa */
/* JADX INFO: loaded from: classes.dex */
public final class C2170sa extends AbstractC2259x9 implements RandomAccess, InterfaceC2081nb, InterfaceC2298zc {

    /* JADX INFO: renamed from: d */
    public static final double[] f8891d;

    /* JADX INFO: renamed from: b */
    public double[] f8892b;

    /* JADX INFO: renamed from: c */
    public int f8893c;

    static {
        double[] dArr = new double[0];
        f8891d = dArr;
        new C2170sa(dArr, 0, false);
    }

    public C2170sa() {
        this(f8891d, 0, true);
    }

    /* JADX INFO: renamed from: e */
    public static int m11188e(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8893c)) {
            throw new IndexOutOfBoundsException(m11193g(i10));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f8892b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[m11188e(length)];
            System.arraycopy(this.f8892b, 0, dArr2, 0, i10);
            System.arraycopy(this.f8892b, i10, dArr2, i12, this.f8893c - i10);
            this.f8892b = dArr2;
        }
        this.f8892b[i10] = dDoubleValue;
        this.f8893c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11430a();
        Charset charset = C2207ub.f8933a;
        collection.getClass();
        if (!(collection instanceof C2170sa)) {
            return super.addAll(collection);
        }
        C2170sa c2170sa = (C2170sa) collection;
        int i10 = c2170sa.f8893c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f8893c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f8892b;
        if (i12 > dArr.length) {
            this.f8892b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2170sa.f8892b, 0, this.f8892b, this.f8893c, c2170sa.f8893c);
        this.f8893c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2081nb mo10071y(int i10) {
        if (i10 >= this.f8893c) {
            return new C2170sa(i10 == 0 ? f8891d : Arrays.copyOf(this.f8892b, i10), this.f8893c, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: c */
    public final double m11190c(int i10) {
        m11192f(i10);
        return this.f8892b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m11191d(double d10) {
        m11430a();
        int i10 = this.f8893c;
        int length = this.f8892b.length;
        if (i10 == length) {
            double[] dArr = new double[m11188e(length)];
            System.arraycopy(this.f8892b, 0, dArr, 0, this.f8893c);
            this.f8892b = dArr;
        }
        double[] dArr2 = this.f8892b;
        int i11 = this.f8893c;
        this.f8893c = i11 + 1;
        dArr2[i11] = d10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2170sa)) {
            return super.equals(obj);
        }
        C2170sa c2170sa = (C2170sa) obj;
        if (this.f8893c != c2170sa.f8893c) {
            return false;
        }
        double[] dArr = c2170sa.f8892b;
        for (int i10 = 0; i10 < this.f8893c; i10++) {
            if (Double.doubleToLongBits(this.f8892b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m11192f(int i10) {
        if (i10 < 0 || i10 >= this.f8893c) {
            throw new IndexOutOfBoundsException(m11193g(i10));
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m11193g(int i10) {
        return C2295z9.m11522a(this.f8893c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m11192f(i10);
        return Double.valueOf(this.f8892b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f8893c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f8892b[i11]);
            Charset charset = C2207ub.f8933a;
            i10 = (i10 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f8893c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8892b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11430a();
        m11192f(i10);
        double[] dArr = this.f8892b;
        double d10 = dArr[i10];
        int i11 = this.f8893c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f8893c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11430a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f8892b;
        System.arraycopy(dArr, i11, dArr, i10, this.f8893c - i11);
        this.f8893c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m11430a();
        m11192f(i10);
        double[] dArr = this.f8892b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8893c;
    }

    /* JADX INFO: renamed from: z */
    public final void m11194z(int i10) {
        int length = this.f8892b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f8892b = new double[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m11188e(length);
        }
        this.f8892b = Arrays.copyOf(this.f8892b, length);
    }

    public C2170sa(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f8892b = dArr;
        this.f8893c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m11191d(((Double) obj).doubleValue());
        return true;
    }
}
