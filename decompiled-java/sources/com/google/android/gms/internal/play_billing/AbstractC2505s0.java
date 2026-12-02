package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2505s0 extends AbstractC2406j0 implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC2450n0 f9389b;

    /* JADX INFO: renamed from: g */
    public static int m12084g(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC2505s0 m12086j() {
        return C2330c1.f9105i;
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC2505s0 m12087m(int i10, Object... objArr) {
        if (i10 == 0) {
            return C2330c1.f9105i;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C2352e1(obj);
        }
        int iM12084g = m12084g(i10);
        Object[] objArr2 = new Object[iM12084g];
        int i11 = iM12084g - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            C2538v0.m12180a(obj2, i14);
            int iHashCode = obj2.hashCode();
            int iM11797a = C2373g0.m11797a(iHashCode);
            while (true) {
                int i15 = iM11797a & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM11797a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C2352e1(obj4);
        }
        if (m12084g(i13) < iM12084g / 2) {
            return m12087m(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C2330c1(objArr, i12, objArr2, i11, i13);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: d */
    public AbstractC2450n0 mo11755d() {
        AbstractC2450n0 abstractC2450n0 = this.f9389b;
        if (abstractC2450n0 != null) {
            return abstractC2450n0;
        }
        AbstractC2450n0 abstractC2450n0Mo11707h = mo11707h();
        this.f9389b = abstractC2450n0Mo11707h;
        return abstractC2450n0Mo11707h;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2505s0) && mo11708l() && ((AbstractC2505s0) obj).mo11708l() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC2450n0 mo11707h() {
        Object[] array = toArray();
        AbstractC2374g1 abstractC2374g1 = AbstractC2450n0.f9333b;
        return AbstractC2450n0.m11976h(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C2341d1.m11733a(this);
    }

    /* JADX INFO: renamed from: l */
    public boolean mo11708l() {
        return false;
    }
}
