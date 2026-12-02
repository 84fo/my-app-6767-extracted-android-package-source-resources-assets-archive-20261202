package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2531u4 extends AbstractC2343d3 implements RandomAccess, InterfaceC2564x4 {

    /* JADX INFO: renamed from: d */
    public static final int[] f9567d;

    /* JADX INFO: renamed from: e */
    public static final C2531u4 f9568e;

    /* JADX INFO: renamed from: b */
    public int[] f9569b;

    /* JADX INFO: renamed from: c */
    public int f9570c;

    static {
        int[] iArr = new int[0];
        f9567d = iArr;
        f9568e = new C2531u4(iArr, 0, false);
    }

    public C2531u4() {
        this(f9567d, 0, true);
    }

    /* JADX INFO: renamed from: d */
    public static C2531u4 m12147d() {
        return f9568e;
    }

    /* JADX INFO: renamed from: f */
    public static int m12148f(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m11737a();
        if (i10 < 0 || i10 > (i11 = this.f9570c)) {
            throw new IndexOutOfBoundsException(m12151g(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f9569b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[m12148f(length)];
            System.arraycopy(this.f9569b, 0, iArr2, 0, i10);
            System.arraycopy(this.f9569b, i10, iArr2, i12, this.f9570c - i10);
            this.f9569b = iArr2;
        }
        this.f9569b[i10] = iIntValue;
        this.f9570c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11737a();
        collection.getClass();
        if (!(collection instanceof C2531u4)) {
            return super.addAll(collection);
        }
        C2531u4 c2531u4 = (C2531u4) collection;
        int i10 = c2531u4.f9570c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f9570c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f9569b;
        if (i12 > iArr.length) {
            this.f9569b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2531u4.f9569b, 0, this.f9569b, this.f9570c, c2531u4.f9570c);
        this.f9570c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m12149c(int i10) {
        m12152h(i10);
        return this.f9569b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12150e(int i10) {
        int length = this.f9569b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f9569b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m12148f(length);
        }
        this.f9569b = Arrays.copyOf(this.f9569b, length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2531u4)) {
            return super.equals(obj);
        }
        C2531u4 c2531u4 = (C2531u4) obj;
        if (this.f9570c != c2531u4.f9570c) {
            return false;
        }
        int[] iArr = c2531u4.f9569b;
        for (int i10 = 0; i10 < this.f9570c; i10++) {
            if (this.f9569b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final String m12151g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f9570c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m12152h(i10);
        return Integer.valueOf(this.f9569b[i10]);
    }

    /* JADX INFO: renamed from: h */
    public final void m12152h(int i10) {
        if (i10 < 0 || i10 >= this.f9570c) {
            throw new IndexOutOfBoundsException(m12151g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f9570c; i11++) {
            i10 = (i10 * 31) + this.f9569b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f9570c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f9569b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11737a();
        m12152h(i10);
        int[] iArr = this.f9569b;
        int i11 = iArr[i10];
        int i12 = this.f9570c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f9570c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11737a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f9569b;
        System.arraycopy(iArr, i11, iArr, i10, this.f9570c - i11);
        this.f9570c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m11737a();
        m12152h(i10);
        int[] iArr = this.f9569b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9570c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2575y4
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2564x4 mo11719s(int i10) {
        if (i10 >= this.f9570c) {
            return new C2531u4(i10 == 0 ? f9567d : Arrays.copyOf(this.f9569b, i10), this.f9570c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2564x4
    /* JADX INFO: renamed from: z */
    public final void mo12154z(int i10) {
        m11737a();
        int i11 = this.f9570c;
        int length = this.f9569b.length;
        if (i11 == length) {
            int[] iArr = new int[m12148f(length)];
            System.arraycopy(this.f9569b, 0, iArr, 0, this.f9570c);
            this.f9569b = iArr;
        }
        int[] iArr2 = this.f9569b;
        int i12 = this.f9570c;
        this.f9570c = i12 + 1;
        iArr2[i12] = i10;
    }

    public C2531u4(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f9569b = iArr;
        this.f9570c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        mo12154z(((Integer) obj).intValue());
        return true;
    }
}
