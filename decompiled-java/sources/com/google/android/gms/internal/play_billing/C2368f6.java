package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2368f6 extends AbstractC2343d3 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f9140d;

    /* JADX INFO: renamed from: e */
    public static final C2368f6 f9141e;

    /* JADX INFO: renamed from: b */
    public Object[] f9142b;

    /* JADX INFO: renamed from: c */
    public int f9143c;

    static {
        Object[] objArr = new Object[0];
        f9140d = objArr;
        f9141e = new C2368f6(objArr, 0, false);
    }

    public C2368f6() {
        this(f9140d, 0, true);
    }

    /* JADX INFO: renamed from: c */
    public static C2368f6 m11782c() {
        return f9141e;
    }

    /* JADX INFO: renamed from: e */
    private static int m11783e(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: f */
    private final String m11784f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f9143c;
    }

    /* JADX INFO: renamed from: g */
    private final void m11785g(int i10) {
        if (i10 < 0 || i10 >= this.f9143c) {
            throw new IndexOutOfBoundsException(m11784f(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m11737a();
        if (i10 < 0 || i10 > (i11 = this.f9143c)) {
            throw new IndexOutOfBoundsException(m11784f(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f9142b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[m11783e(length)];
            System.arraycopy(this.f9142b, 0, objArr2, 0, i10);
            System.arraycopy(this.f9142b, i10, objArr2, i12, this.f9143c - i10);
            this.f9142b = objArr2;
        }
        this.f9142b[i10] = obj;
        this.f9143c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: d */
    public final void m11786d(int i10) {
        int length = this.f9142b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f9142b = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = m11783e(length);
        }
        this.f9142b = Arrays.copyOf(this.f9142b, length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f9143c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof C2368f6)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f9142b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        C2368f6 c2368f6 = (C2368f6) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f9142b[i12].equals(c2368f6.f9142b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m11785g(i10);
        return this.f9142b[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f9143c;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f9142b[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2343d3, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11737a();
        m11785g(i10);
        Object[] objArr = this.f9142b;
        Object obj = objArr[i10];
        int i11 = this.f9143c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f9143c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2575y4
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC2575y4 mo11719s(int i10) {
        if (i10 >= this.f9143c) {
            return new C2368f6(i10 == 0 ? f9140d : Arrays.copyOf(this.f9142b, i10), this.f9143c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m11737a();
        m11785g(i10);
        Object[] objArr = this.f9142b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9143c;
    }

    public C2368f6(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f9142b = objArr;
        this.f9143c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11737a();
        int i10 = this.f9143c;
        int length = this.f9142b.length;
        if (i10 == length) {
            this.f9142b = Arrays.copyOf(this.f9142b, m11783e(length));
        }
        Object[] objArr = this.f9142b;
        int i11 = this.f9143c;
        this.f9143c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
