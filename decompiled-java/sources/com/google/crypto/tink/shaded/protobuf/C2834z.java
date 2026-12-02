package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C2834z extends AbstractC2770c<Integer> implements C2765a0.g, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2834z f11222d = new C2834z(new int[0], 0, false);

    /* JADX INFO: renamed from: b */
    public int[] f11223b;

    /* JADX INFO: renamed from: c */
    public int f11224c;

    public C2834z() {
        this(new int[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m14716f(int i10) {
        if (i10 < 0 || i10 >= this.f11224c) {
            throw new IndexOutOfBoundsException(m14717i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m14717i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f11224c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m13767a();
        C2765a0.m13736a(collection);
        if (!(collection instanceof C2834z)) {
            return super.addAll(collection);
        }
        C2834z c2834z = (C2834z) collection;
        int i10 = c2834z.f11224c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f11224c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f11223b;
        if (i12 > iArr.length) {
            this.f11223b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2834z.f11223b, 0, this.f11223b, this.f11224c, c2834z.f11224c);
        this.f11224c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        m14721e(i10, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m14720d(num.intValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m14720d(int i10) {
        m13767a();
        int i11 = this.f11224c;
        int[] iArr = this.f11223b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f11223b = iArr2;
        }
        int[] iArr3 = this.f11223b;
        int i12 = this.f11224c;
        this.f11224c = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m14721e(int i10, int i11) {
        int i12;
        m13767a();
        if (i10 < 0 || i10 > (i12 = this.f11224c)) {
            throw new IndexOutOfBoundsException(m14717i(i10));
        }
        int[] iArr = this.f11223b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f11223b, i10, iArr2, i10 + 1, this.f11224c - i10);
            this.f11223b = iArr2;
        }
        this.f11223b[i10] = i11;
        this.f11224c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2834z)) {
            return super.equals(obj);
        }
        C2834z c2834z = (C2834z) obj;
        if (this.f11224c != c2834z.f11224c) {
            return false;
        }
        int[] iArr = c2834z.f11223b;
        for (int i10 = 0; i10 < this.f11224c; i10++) {
            if (this.f11223b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(m14723h(i10));
    }

    /* JADX INFO: renamed from: h */
    public int m14723h(int i10) {
        m14716f(i10);
        return this.f11223b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f11224c; i11++) {
            i10 = (i10 * 31) + this.f11223b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f11223b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2765a0.g mo13747p(int i10) {
        if (i10 >= this.f11224c) {
            return new C2834z(Arrays.copyOf(this.f11223b, i10), this.f11224c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        m13767a();
        m14716f(i10);
        int[] iArr = this.f11223b;
        int i11 = iArr[i10];
        int i12 = this.f11224c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f11224c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(m14727n(i10, num.intValue()));
    }

    /* JADX INFO: renamed from: n */
    public int m14727n(int i10, int i11) {
        m13767a();
        m14716f(i10);
        int[] iArr = this.f11223b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m13767a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f11223b;
        System.arraycopy(iArr, i11, iArr, i10, this.f11224c - i11);
        this.f11224c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11224c;
    }

    public C2834z(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f11223b = iArr;
        this.f11224c = i10;
    }
}
