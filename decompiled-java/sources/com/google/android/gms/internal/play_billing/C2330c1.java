package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2330c1 extends AbstractC2505s0 {

    /* JADX INFO: renamed from: h */
    public static final Object[] f9104h;

    /* JADX INFO: renamed from: i */
    public static final C2330c1 f9105i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f9106c;

    /* JADX INFO: renamed from: d */
    public final transient int f9107d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f9108e;

    /* JADX INFO: renamed from: f */
    public final transient int f9109f;

    /* JADX INFO: renamed from: g */
    public final transient int f9110g;

    static {
        Object[] objArr = new Object[0];
        f9104h = objArr;
        f9105i = new C2330c1(objArr, 0, objArr, 0, 0);
    }

    public C2330c1(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f9106c = objArr;
        this.f9107d = i10;
        this.f9108e = objArr2;
        this.f9109f = i11;
        this.f9110g = i12;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: a */
    public final int mo11703a(Object[] objArr, int i10) {
        Object[] objArr2 = this.f9106c;
        int i11 = this.f9110g;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: b */
    public final int mo11704b() {
        return this.f9110g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: c */
    public final int mo11705c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f9108e;
            if (objArr.length != 0) {
                int iM11797a = C2373g0.m11797a(obj.hashCode());
                while (true) {
                    int i10 = iM11797a & this.f9109f;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM11797a = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: f */
    public final Object[] mo11706f() {
        return this.f9106c;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0
    /* JADX INFO: renamed from: h */
    public final AbstractC2450n0 mo11707h() {
        return AbstractC2450n0.m11976h(this.f9106c, this.f9110g);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9107d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo11755d().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0
    /* JADX INFO: renamed from: l */
    public final boolean mo11708l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9110g;
    }
}
