package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0660y extends AbstractC0598c<Integer> implements C0662z.d, RandomAccess, InterfaceC0594a1 {

    /* JADX INFO: renamed from: d */
    public static final C0660y f2839d = new C0660y(new int[0], 0, false);

    /* JADX INFO: renamed from: b */
    public int[] f2840b;

    /* JADX INFO: renamed from: c */
    public int f2841c;

    public C0660y() {
        this(new int[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m3460f(int i10) {
        if (i10 < 0 || i10 >= this.f2841c) {
            throw new IndexOutOfBoundsException(m3461i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m3461i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f2841c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m2597a();
        C0662z.m3475a(collection);
        if (!(collection instanceof C0660y)) {
            return super.addAll(collection);
        }
        C0660y c0660y = (C0660y) collection;
        int i10 = c0660y.f2841c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f2841c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f2840b;
        if (i12 > iArr.length) {
            this.f2840b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c0660y.f2840b, 0, this.f2840b, this.f2841c, c0660y.f2841c);
        this.f2841c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        m3465e(i10, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m3464d(num.intValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m3464d(int i10) {
        m2597a();
        int i11 = this.f2841c;
        int[] iArr = this.f2840b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f2840b = iArr2;
        }
        int[] iArr3 = this.f2840b;
        int i12 = this.f2841c;
        this.f2841c = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m3465e(int i10, int i11) {
        int i12;
        m2597a();
        if (i10 < 0 || i10 > (i12 = this.f2841c)) {
            throw new IndexOutOfBoundsException(m3461i(i10));
        }
        int[] iArr = this.f2840b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f2840b, i10, iArr2, i10 + 1, this.f2841c - i10);
            this.f2840b = iArr2;
        }
        this.f2840b[i10] = i11;
        this.f2841c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0660y)) {
            return super.equals(obj);
        }
        C0660y c0660y = (C0660y) obj;
        if (this.f2841c != c0660y.f2841c) {
            return false;
        }
        int[] iArr = c0660y.f2840b;
        for (int i10 = 0; i10 < this.f2841c; i10++) {
            if (this.f2840b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(m3467h(i10));
    }

    /* JADX INFO: renamed from: h */
    public int m3467h(int i10) {
        m3460f(i10);
        return this.f2840b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f2841c; i11++) {
            i10 = (i10 * 31) + this.f2840b[i11];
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
            if (this.f2840b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C0662z.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C0662z.d mo2620p(int i10) {
        if (i10 >= this.f2841c) {
            return new C0660y(Arrays.copyOf(this.f2840b, i10), this.f2841c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0598c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        m2597a();
        m3460f(i10);
        int[] iArr = this.f2840b;
        int i11 = iArr[i10];
        int i12 = this.f2841c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f2841c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(m3471n(i10, num.intValue()));
    }

    /* JADX INFO: renamed from: n */
    public int m3471n(int i10, int i11) {
        m2597a();
        m3460f(i10);
        int[] iArr = this.f2840b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m2597a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f2840b;
        System.arraycopy(iArr, i11, iArr, i10, this.f2841c - i11);
        this.f2841c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f2841c;
    }

    public C0660y(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f2840b = iArr;
        this.f2841c = i10;
    }
}
