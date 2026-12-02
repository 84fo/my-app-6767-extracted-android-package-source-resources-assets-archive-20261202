package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bd */
/* JADX INFO: loaded from: classes.dex */
public final class C1857bd extends AbstractC2259x9 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f8360d;

    /* JADX INFO: renamed from: e */
    public static final C1857bd f8361e;

    /* JADX INFO: renamed from: b */
    public Object[] f8362b;

    /* JADX INFO: renamed from: c */
    public int f8363c;

    static {
        Object[] objArr = new Object[0];
        f8360d = objArr;
        f8361e = new C1857bd(objArr, 0, false);
    }

    public C1857bd(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f8362b = objArr;
        this.f8363c = i10;
    }

    /* JADX INFO: renamed from: b */
    public static C1857bd m10075b() {
        return f8361e;
    }

    /* JADX INFO: renamed from: d */
    private static int m10076d(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: z */
    private final void m10077z(int i10) {
        if (i10 < 0 || i10 >= this.f8363c) {
            throw new IndexOutOfBoundsException(m10079e(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m11430a();
        if (i10 < 0 || i10 > (i11 = this.f8363c)) {
            throw new IndexOutOfBoundsException(m10079e(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f8362b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[m10076d(length)];
            System.arraycopy(this.f8362b, 0, objArr2, 0, i10);
            System.arraycopy(this.f8362b, i10, objArr2, i12, this.f8363c - i10);
            this.f8362b = objArr2;
        }
        this.f8362b[i10] = obj;
        this.f8363c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: c */
    public final void m10078c(int i10) {
        int length = this.f8362b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f8362b = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m10076d(length);
        }
        this.f8362b = Arrays.copyOf(this.f8362b, length);
    }

    /* JADX INFO: renamed from: e */
    public final String m10079e(int i10) {
        return C2295z9.m11522a(this.f8363c, i10, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m10077z(i10);
        return this.f8362b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2259x9, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11430a();
        m10077z(i10);
        Object[] objArr = this.f8362b;
        Object obj = objArr[i10];
        int i11 = this.f8363c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f8363c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m11430a();
        m10077z(i10);
        Object[] objArr = this.f8362b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8363c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2189tb
    /* JADX INFO: renamed from: y */
    public final /* bridge */ /* synthetic */ InterfaceC2189tb mo10071y(int i10) {
        if (i10 >= this.f8363c) {
            return new C1857bd(i10 == 0 ? f8360d : Arrays.copyOf(this.f8362b, i10), this.f8363c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11430a();
        int i10 = this.f8363c;
        int length = this.f8362b.length;
        if (i10 == length) {
            this.f8362b = Arrays.copyOf(this.f8362b, m10076d(length));
        }
        Object[] objArr = this.f8362b;
        int i11 = this.f8363c;
        this.f8363c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
