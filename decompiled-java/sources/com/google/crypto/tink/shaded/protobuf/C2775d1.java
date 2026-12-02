package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2775d1<E> extends AbstractC2770c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2775d1<Object> f10904d = new C2775d1<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    public E[] f10905b;

    /* JADX INFO: renamed from: c */
    public int f10906c;

    public C2775d1(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f10905b = eArr;
        this.f10906c = i10;
    }

    /* JADX INFO: renamed from: b */
    public static <E> E[] m13779b(int i10) {
        return (E[]) new Object[i10];
    }

    /* JADX INFO: renamed from: c */
    public static <E> C2775d1<E> m13780c() {
        return (C2775d1<E>) f10904d;
    }

    /* JADX INFO: renamed from: d */
    private void m13781d(int i10) {
        if (i10 < 0 || i10 >= this.f10906c) {
            throw new IndexOutOfBoundsException(m13782e(i10));
        }
    }

    /* JADX INFO: renamed from: e */
    private String m13782e(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10906c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        m13767a();
        int i10 = this.f10906c;
        E[] eArr = this.f10905b;
        if (i10 == eArr.length) {
            this.f10905b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f10905b;
        int i11 = this.f10906c;
        this.f10906c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2775d1<E> mo13747p(int i10) {
        if (i10 >= this.f10906c) {
            return new C2775d1<>(Arrays.copyOf(this.f10905b, i10), this.f10906c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        m13781d(i10);
        return this.f10905b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        m13767a();
        m13781d(i10);
        E[] eArr = this.f10905b;
        E e10 = eArr[i10];
        int i11 = this.f10906c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f10906c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        m13767a();
        m13781d(i10);
        E[] eArr = this.f10905b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10906c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        m13767a();
        if (i10 >= 0 && i10 <= (i11 = this.f10906c)) {
            E[] eArr = this.f10905b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) m13779b(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f10905b, 0, eArr2, 0, i10);
                System.arraycopy(this.f10905b, i10, eArr2, i10 + 1, this.f10906c - i10);
                this.f10905b = eArr2;
            }
            this.f10905b[i10] = e10;
            this.f10906c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m13782e(i10));
    }
}
