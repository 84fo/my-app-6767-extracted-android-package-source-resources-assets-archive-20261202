package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C2828w extends AbstractC2770c<Float> implements C2765a0.f, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C2828w f11196d = new C2828w(new float[0], 0, false);

    /* JADX INFO: renamed from: b */
    public float[] f11197b;

    /* JADX INFO: renamed from: c */
    public int f11198c;

    public C2828w() {
        this(new float[10], 0, true);
    }

    /* JADX INFO: renamed from: f */
    private void m14645f(int i10) {
        if (i10 < 0 || i10 >= this.f11198c) {
            throw new IndexOutOfBoundsException(m14646i(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    private String m14646i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f11198c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m13767a();
        C2765a0.m13736a(collection);
        if (!(collection instanceof C2828w)) {
            return super.addAll(collection);
        }
        C2828w c2828w = (C2828w) collection;
        int i10 = c2828w.f11198c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f11198c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f11197b;
        if (i12 > fArr.length) {
            this.f11197b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2828w.f11197b, 0, this.f11197b, this.f11198c, c2828w.f11198c);
        this.f11198c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Float f10) {
        m14650e(i10, f10.floatValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f10) {
        m14649d(f10.floatValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m14649d(float f10) {
        m13767a();
        int i10 = this.f11198c;
        float[] fArr = this.f11197b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f11197b = fArr2;
        }
        float[] fArr3 = this.f11197b;
        int i11 = this.f11198c;
        this.f11198c = i11 + 1;
        fArr3[i11] = f10;
    }

    /* JADX INFO: renamed from: e */
    public final void m14650e(int i10, float f10) {
        int i11;
        m13767a();
        if (i10 < 0 || i10 > (i11 = this.f11198c)) {
            throw new IndexOutOfBoundsException(m14646i(i10));
        }
        float[] fArr = this.f11197b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f11197b, i10, fArr2, i10 + 1, this.f11198c - i10);
            this.f11197b = fArr2;
        }
        this.f11197b[i10] = f10;
        this.f11198c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2828w)) {
            return super.equals(obj);
        }
        C2828w c2828w = (C2828w) obj;
        if (this.f11198c != c2828w.f11198c) {
            return false;
        }
        float[] fArr = c2828w.f11197b;
        for (int i10 = 0; i10 < this.f11198c; i10++) {
            if (Float.floatToIntBits(this.f11197b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        return Float.valueOf(m14652h(i10));
    }

    /* JADX INFO: renamed from: h */
    public float m14652h(int i10) {
        m14645f(i10);
        return this.f11197b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f11198c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f11197b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f11197b[i10] == fFloatValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2765a0.f mo13747p(int i10) {
        if (i10 >= this.f11198c) {
            return new C2828w(Arrays.copyOf(this.f11197b, i10), this.f11198c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2770c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float remove(int i10) {
        m13767a();
        m14645f(i10);
        float[] fArr = this.f11197b;
        float f10 = fArr[i10];
        int i11 = this.f11198c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f11198c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Float set(int i10, Float f10) {
        return Float.valueOf(m14656n(i10, f10.floatValue()));
    }

    /* JADX INFO: renamed from: n */
    public float m14656n(int i10, float f10) {
        m13767a();
        m14645f(i10);
        float[] fArr = this.f11197b;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m13767a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f11197b;
        System.arraycopy(fArr, i11, fArr, i10, this.f11198c - i11);
        this.f11198c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11198c;
    }

    public C2828w(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f11197b = fArr;
        this.f11198c = i10;
    }
}
