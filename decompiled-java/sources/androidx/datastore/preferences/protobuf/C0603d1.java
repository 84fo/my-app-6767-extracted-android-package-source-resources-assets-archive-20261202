package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0603d1<E> extends AbstractC0598c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C0603d1<Object> f2534d = new C0603d1<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    public E[] f2535b;

    /* JADX INFO: renamed from: c */
    public int f2536c;

    public C0603d1(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f2535b = eArr;
        this.f2536c = i10;
    }

    /* JADX INFO: renamed from: b */
    public static <E> E[] m2615b(int i10) {
        return (E[]) new Object[i10];
    }

    /* JADX INFO: renamed from: c */
    public static <E> C0603d1<E> m2616c() {
        return (C0603d1<E>) f2534d;
    }

    /* JADX INFO: renamed from: d */
    private void m2617d(int i10) {
        if (i10 < 0 || i10 >= this.f2536c) {
            throw new IndexOutOfBoundsException(m2618e(i10));
        }
    }

    /* JADX INFO: renamed from: e */
    private String m2618e(int i10) {
        return "Index:" + i10 + ", Size:" + this.f2536c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        m2597a();
        int i10 = this.f2536c;
        E[] eArr = this.f2535b;
        if (i10 == eArr.length) {
            this.f2535b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f2535b;
        int i11 = this.f2536c;
        this.f2536c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C0662z.f
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0603d1<E> mo2620p(int i10) {
        if (i10 >= this.f2536c) {
            return new C0603d1<>(Arrays.copyOf(this.f2535b, i10), this.f2536c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        m2617d(i10);
        return this.f2535b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        m2597a();
        m2617d(i10);
        E[] eArr = this.f2535b;
        E e10 = eArr[i10];
        int i11 = this.f2536c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f2536c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        m2597a();
        m2617d(i10);
        E[] eArr = this.f2535b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f2536c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        m2597a();
        if (i10 >= 0 && i10 <= (i11 = this.f2536c)) {
            E[] eArr = this.f2535b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) m2615b(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f2535b, 0, eArr2, 0, i10);
                System.arraycopy(this.f2535b, i10, eArr2, i10 + 1, this.f2536c - i10);
                this.f2535b = eArr2;
            }
            this.f2535b[i10] = e10;
            this.f2536c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m2618e(i10));
    }
}
