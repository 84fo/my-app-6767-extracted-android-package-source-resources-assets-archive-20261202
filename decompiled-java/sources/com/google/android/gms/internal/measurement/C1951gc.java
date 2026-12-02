package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.gc */
/* JADX INFO: loaded from: classes.dex */
public final class C1951gc extends AbstractC2259x9 implements RandomAccess, InterfaceC2171sb, InterfaceC2298zc {

    /* JADX INFO: renamed from: d */
    public static final long[] f8470d;

    /* JADX INFO: renamed from: e */
    public static final C1951gc f8471e;

    /* JADX INFO: renamed from: b */
    public long[] f8472b;

    /* JADX INFO: renamed from: c */
    public int f8473c;

    static {
        long[] jArr = new long[0];
        f8470d = jArr;
        f8471e = new C1951gc(jArr, 0, false);
    }

    public C1951gc() {
        this(f8470d, 0, true);
    }

    /* JADX INFO: renamed from: b */
    public static C1951gc m10623b() {
        return f8471e;
    }

    /* JADX INFO: renamed from: d */
    private static int m10624d(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: e */
    private final void m10625e(int i10) {
        if (i10 < 0 || i10 >= this.f8473c) {
            throw new IndexOutOfBoundsException(m10626f(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    private final String m10626f(int i10) {
        return C2295z9.m11522a(this.f8473c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8473c)) {
            throw new IndexOutOfBoundsException(m10626f(i10));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f8472b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[m10624d(length)];
            System.arraycopy(this.f8472b, 0, jArr2, 0, i10);
            System.arraycopy(this.f8472b, i10, jArr2, i12, this.f8473c - i10);
            this.f8472b = jArr2;
        }
        this.f8472b[i10] = jLongValue;
        this.f8473c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11430a();
        Charset charset = C2207ub.f8933a;
        collection.getClass();
        if (!(collection instanceof C1951gc)) {
            return super.addAll(collection);
        }
        C1951gc c1951gc = (C1951gc) collection;
        int i10 = c1951gc.f8473c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f8473c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f8472b;
        if (i12 > jArr.length) {
            this.f8472b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c1951gc.f8472b, 0, this.f8472b, this.f8473c, c1951gc.f8473c);
        this.f8473c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m10627c(long j10) {
        m11430a();
        int i10 = this.f8473c;
        int length = this.f8472b.length;
        if (i10 == length) {
            long[] jArr = new long[m10624d(length)];
            System.arraycopy(this.f8472b, 0, jArr, 0, this.f8473c);
            this.f8472b = jArr;
        }
        long[] jArr2 = this.f8472b;
        int i11 = this.f8473c;
        this.f8473c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1951gc)) {
            return super.equals(obj);
        }
        C1951gc c1951gc = (C1951gc) obj;
        if (this.f8473c != c1951gc.f8473c) {
            return false;
        }
        long[] jArr = c1951gc.f8472b;
        for (int i10 = 0; i10 < this.f8473c; i10++) {
            if (this.f8472b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m10625e(i10);
        return Long.valueOf(this.f8472b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f8473c; i11++) {
            long j10 = this.f8472b[i11];
            Charset charset = C2207ub.f8933a;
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
        int i10 = this.f8473c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f8472b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m11430a();
        m10625e(i10);
        long[] jArr = this.f8472b;
        long j10 = jArr[i10];
        int i11 = this.f8473c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f8473c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11430a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f8472b;
        System.arraycopy(jArr, i11, jArr, i10, this.f8473c - i11);
        this.f8473c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2171sb mo10071y(int i10) {
        if (i10 >= this.f8473c) {
            return new C1951gc(i10 == 0 ? f8470d : Arrays.copyOf(this.f8472b, i10), this.f8473c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m11430a();
        m10625e(i10);
        long[] jArr = this.f8472b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8473c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2171sb
    /* JADX INFO: renamed from: w0 */
    public final long mo10629w0(int i10) {
        m10625e(i10);
        return this.f8472b[i10];
    }

    /* JADX INFO: renamed from: z */
    public final void m10630z(int i10) {
        int length = this.f8472b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f8472b = new long[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m10624d(length);
        }
        this.f8472b = Arrays.copyOf(this.f8472b, length);
    }

    public C1951gc(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f8472b = jArr;
        this.f8473c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m10627c(((Long) obj).longValue());
        return true;
    }
}
