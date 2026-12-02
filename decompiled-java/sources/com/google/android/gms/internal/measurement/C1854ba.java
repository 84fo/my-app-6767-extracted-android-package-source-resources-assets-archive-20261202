package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ba */
/* JADX INFO: loaded from: classes.dex */
public final class C1854ba extends AbstractC2259x9 implements RandomAccess, InterfaceC2063mb, InterfaceC2298zc {

    /* JADX INFO: renamed from: d */
    public static final boolean[] f8301d;

    /* JADX INFO: renamed from: b */
    public boolean[] f8302b;

    /* JADX INFO: renamed from: c */
    public int f8303c;

    static {
        boolean[] zArr = new boolean[0];
        f8301d = zArr;
        new C1854ba(zArr, 0, false);
    }

    public C1854ba() {
        this(f8301d, 0, true);
    }

    /* JADX INFO: renamed from: e */
    public static int m10065e(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: f */
    private final void m10066f(int i10) {
        if (i10 < 0 || i10 >= this.f8303c) {
            throw new IndexOutOfBoundsException(m10070g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8303c)) {
            throw new IndexOutOfBoundsException(m10070g(i10));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f8302b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[m10065e(length)];
            System.arraycopy(this.f8302b, 0, zArr2, 0, i10);
            System.arraycopy(this.f8302b, i10, zArr2, i12, this.f8303c - i10);
            this.f8302b = zArr2;
        }
        this.f8302b[i10] = zBooleanValue;
        this.f8303c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11430a();
        Charset charset = C2207ub.f8933a;
        collection.getClass();
        if (!(collection instanceof C1854ba)) {
            return super.addAll(collection);
        }
        C1854ba c1854ba = (C1854ba) collection;
        int i10 = c1854ba.f8303c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f8303c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f8302b;
        if (i12 > zArr.length) {
            this.f8302b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c1854ba.f8302b, 0, this.f8302b, this.f8303c, c1854ba.f8303c);
        this.f8303c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2063mb mo10071y(int i10) {
        if (i10 >= this.f8303c) {
            return new C1854ba(i10 == 0 ? f8301d : Arrays.copyOf(this.f8302b, i10), this.f8303c, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10068c(int i10) {
        m10066f(i10);
        return this.f8302b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m10069d(boolean z10) {
        m11430a();
        int i10 = this.f8303c;
        int length = this.f8302b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[m10065e(length)];
            System.arraycopy(this.f8302b, 0, zArr, 0, this.f8303c);
            this.f8302b = zArr;
        }
        boolean[] zArr2 = this.f8302b;
        int i11 = this.f8303c;
        this.f8303c = i11 + 1;
        zArr2[i11] = z10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1854ba)) {
            return super.equals(obj);
        }
        C1854ba c1854ba = (C1854ba) obj;
        if (this.f8303c != c1854ba.f8303c) {
            return false;
        }
        boolean[] zArr = c1854ba.f8302b;
        for (int i10 = 0; i10 < this.f8303c; i10++) {
            if (this.f8302b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final String m10070g(int i10) {
        return C2295z9.m11522a(this.f8303c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m10066f(i10);
        return Boolean.valueOf(this.f8302b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM11252b = 1;
        for (int i10 = 0; i10 < this.f8303c; i10++) {
            iM11252b = (iM11252b * 31) + C2207ub.m11252b(this.f8302b[i10]);
        }
        return iM11252b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f8303c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8302b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11430a();
        m10066f(i10);
        boolean[] zArr = this.f8302b;
        boolean z10 = zArr[i10];
        int i11 = this.f8303c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f8303c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11430a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f8302b;
        System.arraycopy(zArr, i11, zArr, i10, this.f8303c - i11);
        this.f8303c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m11430a();
        m10066f(i10);
        boolean[] zArr = this.f8302b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8303c;
    }

    public C1854ba(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f8302b = zArr;
        this.f8303c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m10069d(((Boolean) obj).booleanValue());
        return true;
    }
}
