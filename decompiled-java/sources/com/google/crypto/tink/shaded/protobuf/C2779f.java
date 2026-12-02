package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C2779f extends AbstractC2770c<Boolean> implements C2765a0.a, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2779f f10922d = new C2779f(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b */
    public boolean[] f10923b;

    /* JADX INFO: renamed from: c */
    public int f10924c;

    public C2779f() {
        this(new boolean[10], 0, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m13767a();
        C2765a0.m13736a(collection);
        if (!(collection instanceof C2779f)) {
            return super.addAll(collection);
        }
        C2779f c2779f = (C2779f) collection;
        int i10 = c2779f.f10924c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10924c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f10923b;
        if (i12 > zArr.length) {
            this.f10923b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2779f.f10923b, 0, this.f10923b, this.f10924c, c2779f.f10924c);
        this.f10924c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Boolean bool) {
        m13839d(i10, bool.booleanValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m13840e(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m13839d(int i10, boolean z10) {
        int i11;
        m13767a();
        if (i10 < 0 || i10 > (i11 = this.f10924c)) {
            throw new IndexOutOfBoundsException(m13844i(i10));
        }
        boolean[] zArr = this.f10923b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f10923b, i10, zArr2, i10 + 1, this.f10924c - i10);
            this.f10923b = zArr2;
        }
        this.f10923b[i10] = z10;
        this.f10924c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m13840e(boolean z10) {
        m13767a();
        int i10 = this.f10924c;
        boolean[] zArr = this.f10923b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f10923b = zArr2;
        }
        boolean[] zArr3 = this.f10923b;
        int i11 = this.f10924c;
        this.f10924c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2779f)) {
            return super.equals(obj);
        }
        C2779f c2779f = (C2779f) obj;
        if (this.f10924c != c2779f.f10924c) {
            return false;
        }
        boolean[] zArr = c2779f.f10923b;
        for (int i10 = 0; i10 < this.f10924c; i10++) {
            if (this.f10923b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m13841f(int i10) {
        if (i10 < 0 || i10 >= this.f10924c) {
            throw new IndexOutOfBoundsException(m13844i(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i10) {
        return Boolean.valueOf(m13843h(i10));
    }

    /* JADX INFO: renamed from: h */
    public boolean m13843h(int i10) {
        m13841f(i10);
        return this.f10923b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM13738c = 1;
        for (int i10 = 0; i10 < this.f10924c; i10++) {
            iM13738c = (iM13738c * 31) + C2765a0.m13738c(this.f10923b[i10]);
        }
        return iM13738c;
    }

    /* JADX INFO: renamed from: i */
    public final String m13844i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10924c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f10923b[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2765a0.a mo13747p(int i10) {
        if (i10 >= this.f10924c) {
            return new C2779f(Arrays.copyOf(this.f10923b, i10), this.f10924c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i10) {
        m13767a();
        m13841f(i10);
        boolean[] zArr = this.f10923b;
        boolean z10 = zArr[i10];
        int i11 = this.f10924c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f10924c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(m13848n(i10, bool.booleanValue()));
    }

    /* JADX INFO: renamed from: n */
    public boolean m13848n(int i10, boolean z10) {
        m13767a();
        m13841f(i10);
        boolean[] zArr = this.f10923b;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m13767a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f10923b;
        System.arraycopy(zArr, i11, zArr, i10, this.f10924c - i11);
        this.f10924c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10924c;
    }

    public C2779f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f10923b = zArr;
        this.f10924c = i10;
    }
}
