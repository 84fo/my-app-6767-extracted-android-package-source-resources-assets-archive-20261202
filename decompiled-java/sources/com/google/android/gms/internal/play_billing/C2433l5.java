package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2433l5 extends AbstractC2343d3 implements RandomAccess, InterfaceC2575y4 {

    /* JADX INFO: renamed from: d */
    public static final long[] f9319d;

    /* JADX INFO: renamed from: b */
    public long[] f9320b;

    /* JADX INFO: renamed from: c */
    public int f9321c;

    static {
        long[] jArr = new long[0];
        f9319d = jArr;
        new C2433l5(jArr, 0, false);
    }

    public C2433l5() {
        this(f9319d, 0, true);
    }

    /* JADX INFO: renamed from: f */
    private static int m11914f(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: g */
    private final String m11915g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f9321c;
    }

    /* JADX INFO: renamed from: h */
    private final void m11916h(int i10) {
        if (i10 < 0 || i10 >= this.f9321c) {
            throw new IndexOutOfBoundsException(m11915g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m11737a();
        if (i10 < 0 || i10 > (i11 = this.f9321c)) {
            throw new IndexOutOfBoundsException(m11915g(i10));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f9320b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[m11914f(length)];
            System.arraycopy(this.f9320b, 0, jArr2, 0, i10);
            System.arraycopy(this.f9320b, i10, jArr2, i12, this.f9321c - i10);
            this.f9320b = jArr2;
        }
        this.f9320b[i10] = jLongValue;
        this.f9321c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11737a();
        collection.getClass();
        if (!(collection instanceof C2433l5)) {
            return super.addAll(collection);
        }
        C2433l5 c2433l5 = (C2433l5) collection;
        int i10 = c2433l5.f9321c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f9321c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f9320b;
        if (i12 > jArr.length) {
            this.f9320b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2433l5.f9320b, 0, this.f9320b, this.f9321c, c2433l5.f9321c);
        this.f9321c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final long m11917c(int i10) {
        m11916h(i10);
        return this.f9320b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m11918d(long j10) {
        m11737a();
        int i10 = this.f9321c;
        int length = this.f9320b.length;
        if (i10 == length) {
            long[] jArr = new long[m11914f(length)];
            System.arraycopy(this.f9320b, 0, jArr, 0, this.f9321c);
            this.f9320b = jArr;
        }
        long[] jArr2 = this.f9320b;
        int i11 = this.f9321c;
        this.f9321c = i11 + 1;
        jArr2[i11] = j10;
    }

    /* JADX INFO: renamed from: e */
    public final void m11919e(int i10) {
        int length = this.f9320b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f9320b = new long[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m11914f(length);
        }
        this.f9320b = Arrays.copyOf(this.f9320b, length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2433l5)) {
            return super.equals(obj);
        }
        C2433l5 c2433l5 = (C2433l5) obj;
        if (this.f9321c != c2433l5.f9321c) {
            return false;
        }
        long[] jArr = c2433l5.f9320b;
        for (int i10 = 0; i10 < this.f9321c; i10++) {
            if (this.f9320b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m11916h(i10);
        return Long.valueOf(this.f9320b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f9321c; i11++) {
            long j10 = this.f9320b[i11];
            byte[] bArr = C2586z4.f9602a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f9321c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f9320b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11737a();
        m11916h(i10);
        long[] jArr = this.f9320b;
        long j10 = jArr[i10];
        int i11 = this.f9321c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f9321c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11737a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f9320b;
        System.arraycopy(jArr, i11, jArr, i10, this.f9321c - i11);
        this.f9321c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2575y4
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC2575y4 mo11719s(int i10) {
        if (i10 >= this.f9321c) {
            return new C2433l5(i10 == 0 ? f9319d : Arrays.copyOf(this.f9320b, i10), this.f9321c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m11737a();
        m11916h(i10);
        long[] jArr = this.f9320b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9321c;
    }

    public C2433l5(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f9320b = jArr;
        this.f9321c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m11918d(((Long) obj).longValue());
        return true;
    }
}
