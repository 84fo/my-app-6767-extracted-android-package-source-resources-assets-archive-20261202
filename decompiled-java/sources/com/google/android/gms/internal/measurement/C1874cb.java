package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.cb */
/* JADX INFO: loaded from: classes.dex */
public final class C1874cb extends AbstractC2259x9 implements RandomAccess, InterfaceC2135qb, InterfaceC2298zc {

    /* JADX INFO: renamed from: d */
    public static final float[] f8394d;

    /* JADX INFO: renamed from: b */
    public float[] f8395b;

    /* JADX INFO: renamed from: c */
    public int f8396c;

    static {
        float[] fArr = new float[0];
        f8394d = fArr;
        new C1874cb(fArr, 0, false);
    }

    public C1874cb() {
        this(f8394d, 0, true);
    }

    /* JADX INFO: renamed from: e */
    private static int m10120e(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: f */
    private final void m10121f(int i10) {
        if (i10 < 0 || i10 >= this.f8396c) {
            throw new IndexOutOfBoundsException(m10122g(i10));
        }
    }

    /* JADX INFO: renamed from: g */
    private final String m10122g(int i10) {
        return C2295z9.m11522a(this.f8396c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8396c)) {
            throw new IndexOutOfBoundsException(m10122g(i10));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f8395b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[m10120e(length)];
            System.arraycopy(this.f8395b, 0, fArr2, 0, i10);
            System.arraycopy(this.f8395b, i10, fArr2, i12, this.f8396c - i10);
            this.f8395b = fArr2;
        }
        this.f8395b[i10] = fFloatValue;
        this.f8396c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11430a();
        Charset charset = C2207ub.f8933a;
        collection.getClass();
        if (!(collection instanceof C1874cb)) {
            return super.addAll(collection);
        }
        C1874cb c1874cb = (C1874cb) collection;
        int i10 = c1874cb.f8396c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f8396c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f8395b;
        if (i12 > fArr.length) {
            this.f8395b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c1874cb.f8395b, 0, this.f8395b, this.f8396c, c1874cb.f8396c);
        this.f8396c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2135qb mo10071y(int i10) {
        if (i10 >= this.f8396c) {
            return new C1874cb(i10 == 0 ? f8394d : Arrays.copyOf(this.f8395b, i10), this.f8396c, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: c */
    public final float m10124c(int i10) {
        m10121f(i10);
        return this.f8395b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m10125d(float f10) {
        m11430a();
        int i10 = this.f8396c;
        int length = this.f8395b.length;
        if (i10 == length) {
            float[] fArr = new float[m10120e(length)];
            System.arraycopy(this.f8395b, 0, fArr, 0, this.f8396c);
            this.f8395b = fArr;
        }
        float[] fArr2 = this.f8395b;
        int i11 = this.f8396c;
        this.f8396c = i11 + 1;
        fArr2[i11] = f10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1874cb)) {
            return super.equals(obj);
        }
        C1874cb c1874cb = (C1874cb) obj;
        if (this.f8396c != c1874cb.f8396c) {
            return false;
        }
        float[] fArr = c1874cb.f8395b;
        for (int i10 = 0; i10 < this.f8396c; i10++) {
            if (Float.floatToIntBits(this.f8395b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m10121f(i10);
        return Float.valueOf(this.f8395b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f8396c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f8395b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f8396c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8395b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11430a();
        m10121f(i10);
        float[] fArr = this.f8395b;
        float f10 = fArr[i10];
        int i11 = this.f8396c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f8396c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11430a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f8395b;
        System.arraycopy(fArr, i11, fArr, i10, this.f8396c - i11);
        this.f8396c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m11430a();
        m10121f(i10);
        float[] fArr = this.f8395b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8396c;
    }

    /* JADX INFO: renamed from: z */
    public final void m10126z(int i10) {
        int length = this.f8395b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f8395b = new float[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m10120e(length);
        }
        this.f8395b = Arrays.copyOf(this.f8395b, length);
    }

    public C1874cb(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f8395b = fArr;
        this.f8396c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m10125d(((Float) obj).floatValue());
        return true;
    }
}
