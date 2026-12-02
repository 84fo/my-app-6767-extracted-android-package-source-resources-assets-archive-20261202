package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2792j0 extends AbstractC2770c<Long> implements C2765a0.h, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2792j0 f10969d = new C2792j0(new long[0], 0, false);

    /* JADX INFO: renamed from: b */
    public long[] f10970b;

    /* JADX INFO: renamed from: c */
    public int f10971c;

    public C2792j0() {
        this(new long[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m14073f(int i10) {
        if (i10 < 0 || i10 >= this.f10971c) {
            throw new IndexOutOfBoundsException(m14074i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m14074i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10971c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m13767a();
        C2765a0.m13736a(collection);
        if (!(collection instanceof C2792j0)) {
            return super.addAll(collection);
        }
        C2792j0 c2792j0 = (C2792j0) collection;
        int i10 = c2792j0.f10971c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10971c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f10970b;
        if (i12 > jArr.length) {
            this.f10970b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2792j0.f10970b, 0, this.f10970b, this.f10971c, c2792j0.f10971c);
        this.f10971c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        m14077d(i10, l10.longValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l10) {
        m14078e(l10.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m14077d(int i10, long j10) {
        int i11;
        m13767a();
        if (i10 < 0 || i10 > (i11 = this.f10971c)) {
            throw new IndexOutOfBoundsException(m14074i(i10));
        }
        long[] jArr = this.f10970b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f10970b, i10, jArr2, i10 + 1, this.f10971c - i10);
            this.f10970b = jArr2;
        }
        this.f10970b[i10] = j10;
        this.f10971c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m14078e(long j10) {
        m13767a();
        int i10 = this.f10971c;
        long[] jArr = this.f10970b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f10970b = jArr2;
        }
        long[] jArr3 = this.f10970b;
        int i11 = this.f10971c;
        this.f10971c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2792j0)) {
            return super.equals(obj);
        }
        C2792j0 c2792j0 = (C2792j0) obj;
        if (this.f10971c != c2792j0.f10971c) {
            return false;
        }
        long[] jArr = c2792j0.f10970b;
        for (int i10 = 0; i10 < this.f10971c; i10++) {
            if (this.f10970b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(m14080h(i10));
    }

    /* JADX INFO: renamed from: h */
    public long m14080h(int i10) {
        m14073f(i10);
        return this.f10970b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM13741f = 1;
        for (int i10 = 0; i10 < this.f10971c; i10++) {
            iM13741f = (iM13741f * 31) + C2765a0.m13741f(this.f10970b[i10]);
        }
        return iM13741f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f10970b[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2765a0.h mo13747p(int i10) {
        if (i10 >= this.f10971c) {
            return new C2792j0(Arrays.copyOf(this.f10970b, i10), this.f10971c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        m13767a();
        m14073f(i10);
        long[] jArr = this.f10970b;
        long j10 = jArr[i10];
        int i11 = this.f10971c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f10971c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(m14084n(i10, l10.longValue()));
    }

    /* JADX INFO: renamed from: n */
    public long m14084n(int i10, long j10) {
        m13767a();
        m14073f(i10);
        long[] jArr = this.f10970b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m13767a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f10970b;
        System.arraycopy(jArr, i11, jArr, i10, this.f10971c - i11);
        this.f10971c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10971c;
    }

    public C2792j0(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f10970b = jArr;
        this.f10971c = i10;
    }
}
