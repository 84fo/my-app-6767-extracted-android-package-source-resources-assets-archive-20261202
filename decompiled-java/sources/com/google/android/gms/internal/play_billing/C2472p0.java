package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2472p0 {

    /* JADX INFO: renamed from: a */
    public Object[] f9352a = new Object[8];

    /* JADX INFO: renamed from: b */
    public int f9353b = 0;

    /* JADX INFO: renamed from: c */
    public C2461o0 f9354c;

    /* JADX INFO: renamed from: a */
    public final C2472p0 m12017a(Object obj, Object obj2) {
        int i10 = this.f9353b + 1;
        Object[] objArr = this.f9352a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f9352a = Arrays.copyOf(objArr, C2395i0.m11848a(length, i11));
        }
        C2362f0.m11779a(obj, obj2);
        Object[] objArr2 = this.f9352a;
        int i12 = this.f9353b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f9353b = i12 + 1;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2483q0 m12018b() {
        C2461o0 c2461o0 = this.f9354c;
        if (c2461o0 != null) {
            throw c2461o0.m12010a();
        }
        C2319b1 c2319b1M11651g = C2319b1.m11651g(this.f9353b, this.f9352a, this);
        C2461o0 c2461o1 = this.f9354c;
        if (c2461o1 == null) {
            return c2319b1M11651g;
        }
        throw c2461o1.m12010a();
    }
}
