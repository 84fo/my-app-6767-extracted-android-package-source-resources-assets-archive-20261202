package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0617i0 extends AbstractC0598c<Long> implements C0662z.e, RandomAccess, InterfaceC0594a1 {

    /* JADX INFO: renamed from: d */
    public static final C0617i0 f2583d = new C0617i0(new long[0], 0, false);

    /* JADX INFO: renamed from: b */
    public long[] f2584b;

    /* JADX INFO: renamed from: c */
    public int f2585c;

    public C0617i0() {
        this(new long[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m2797f(int i10) {
        if (i10 < 0 || i10 >= this.f2585c) {
            throw new IndexOutOfBoundsException(m2798i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m2798i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f2585c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m2597a();
        C0662z.m3475a(collection);
        if (!(collection instanceof C0617i0)) {
            return super.addAll(collection);
        }
        C0617i0 c0617i0 = (C0617i0) collection;
        int i10 = c0617i0.f2585c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f2585c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f2584b;
        if (i12 > jArr.length) {
            this.f2584b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c0617i0.f2584b, 0, this.f2584b, this.f2585c, c0617i0.f2585c);
        this.f2585c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        m2801d(i10, l10.longValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l10) {
        m2802e(l10.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m2801d(int i10, long j10) {
        int i11;
        m2597a();
        if (i10 < 0 || i10 > (i11 = this.f2585c)) {
            throw new IndexOutOfBoundsException(m2798i(i10));
        }
        long[] jArr = this.f2584b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f2584b, i10, jArr2, i10 + 1, this.f2585c - i10);
            this.f2584b = jArr2;
        }
        this.f2584b[i10] = j10;
        this.f2585c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m2802e(long j10) {
        m2597a();
        int i10 = this.f2585c;
        long[] jArr = this.f2584b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f2584b = jArr2;
        }
        long[] jArr3 = this.f2584b;
        int i11 = this.f2585c;
        this.f2585c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0617i0)) {
            return super.equals(obj);
        }
        C0617i0 c0617i0 = (C0617i0) obj;
        if (this.f2585c != c0617i0.f2585c) {
            return false;
        }
        long[] jArr = c0617i0.f2584b;
        for (int i10 = 0; i10 < this.f2585c; i10++) {
            if (this.f2584b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(m2804h(i10));
    }

    /* JADX INFO: renamed from: h */
    public long m2804h(int i10) {
        m2797f(i10);
        return this.f2584b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM3480f = 1;
        for (int i10 = 0; i10 < this.f2585c; i10++) {
            iM3480f = (iM3480f * 31) + C0662z.m3480f(this.f2584b[i10]);
        }
        return iM3480f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f2584b[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C0662z.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C0662z.e mo2620p(int i10) {
        if (i10 >= this.f2585c) {
            return new C0617i0(Arrays.copyOf(this.f2584b, i10), this.f2585c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        m2597a();
        m2797f(i10);
        long[] jArr = this.f2584b;
        long j10 = jArr[i10];
        int i11 = this.f2585c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f2585c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(m2808n(i10, l10.longValue()));
    }

    /* JADX INFO: renamed from: n */
    public long m2808n(int i10, long j10) {
        m2597a();
        m2797f(i10);
        long[] jArr = this.f2584b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m2597a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f2584b;
        System.arraycopy(jArr, i11, jArr, i10, this.f2585c - i11);
        this.f2585c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f2585c;
    }

    public C0617i0(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f2584b = jArr;
        this.f2585c = i10;
    }
}
