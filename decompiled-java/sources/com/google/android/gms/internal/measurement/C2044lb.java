package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.lb */
/* JADX INFO: loaded from: classes.dex */
public final class C2044lb extends AbstractC2259x9 implements RandomAccess, InterfaceC2153rb, InterfaceC2298zc {

    /* JADX INFO: renamed from: d */
    public static final int[] f8560d;

    /* JADX INFO: renamed from: e */
    public static final C2044lb f8561e;

    /* JADX INFO: renamed from: b */
    public int[] f8562b;

    /* JADX INFO: renamed from: c */
    public int f8563c;

    static {
        int[] iArr = new int[0];
        f8560d = iArr;
        f8561e = new C2044lb(iArr, 0, false);
    }

    public C2044lb() {
        this(f8560d, 0, true);
    }

    /* JADX INFO: renamed from: b */
    public static C2044lb m10899b() {
        return f8561e;
    }

    /* JADX INFO: renamed from: e */
    public static int m10900e(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2153rb mo10071y(int i10) {
        if (i10 >= this.f8563c) {
            return new C2044lb(i10 == 0 ? f8560d : Arrays.copyOf(this.f8562b, i10), this.f8563c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8563c)) {
            throw new IndexOutOfBoundsException(m10905g(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f8562b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[m10900e(length)];
            System.arraycopy(this.f8562b, 0, iArr2, 0, i10);
            System.arraycopy(this.f8562b, i10, iArr2, i12, this.f8563c - i10);
            this.f8562b = iArr2;
        }
        this.f8562b[i10] = iIntValue;
        this.f8563c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11430a();
        Charset charset = C2207ub.f8933a;
        collection.getClass();
        if (!(collection instanceof C2044lb)) {
            return super.addAll(collection);
        }
        C2044lb c2044lb = (C2044lb) collection;
        int i10 = c2044lb.f8563c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f8563c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f8562b;
        if (i12 > iArr.length) {
            this.f8562b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2044lb.f8562b, 0, this.f8562b, this.f8563c, c2044lb.f8563c);
        this.f8563c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m10902c(int i10) {
        m10904f(i10);
        return this.f8562b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m10903d(int i10) {
        int length = this.f8562b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f8562b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m10900e(length);
        }
        this.f8562b = Arrays.copyOf(this.f8562b, length);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2044lb)) {
            return super.equals(obj);
        }
        C2044lb c2044lb = (C2044lb) obj;
        if (this.f8563c != c2044lb.f8563c) {
            return false;
        }
        int[] iArr = c2044lb.f8562b;
        for (int i10 = 0; i10 < this.f8563c; i10++) {
            if (this.f8562b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m10904f(int i10) {
        if (i10 < 0 || i10 >= this.f8563c) {
            throw new IndexOutOfBoundsException(m10905g(i10));
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m10905g(int i10) {
        return C2295z9.m11522a(this.f8563c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m10904f(i10);
        return Integer.valueOf(this.f8562b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f8563c; i11++) {
            i10 = (i10 * 31) + this.f8562b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f8563c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8562b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11430a();
        m10904f(i10);
        int[] iArr = this.f8562b;
        int i11 = iArr[i10];
        int i12 = this.f8563c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f8563c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11430a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f8562b;
        System.arraycopy(iArr, i11, iArr, i10, this.f8563c - i11);
        this.f8563c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m11430a();
        m10904f(i10);
        int[] iArr = this.f8562b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8563c;
    }

    /* JADX INFO: renamed from: z */
    public final void m10906z(int i10) {
        m11430a();
        int i11 = this.f8563c;
        int length = this.f8562b.length;
        if (i11 == length) {
            int[] iArr = new int[m10900e(length)];
            System.arraycopy(this.f8562b, 0, iArr, 0, this.f8563c);
            this.f8562b = iArr;
        }
        int[] iArr2 = this.f8562b;
        int i12 = this.f8563c;
        this.f8563c = i12 + 1;
        iArr2[i12] = i10;
    }

    public C2044lb(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f8562b = iArr;
        this.f8563c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m10906z(((Integer) obj).intValue());
        return true;
    }
}
