package p128fb;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: fb.h1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5043h1 extends AbstractC5149z0 implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC5025e1 f20259b;

    /* JADX INFO: renamed from: f */
    public static AbstractC5043h1 m23925f(int i10, Object... objArr) {
        if (i10 == 0) {
            return C5121u1.f20417i;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C5150z1(obj);
        }
        int iM23926h = m23926h(i10);
        Object[] objArr2 = new Object[iM23926h];
        int i11 = iM23926h - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            C5103r1.m24016a(obj2, i14);
            int iHashCode = obj2.hashCode();
            int iM24043a = C5144y0.m24043a(iHashCode);
            while (true) {
                int i15 = iM24043a & i11;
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
                iM24043a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C5150z1(obj4);
        }
        if (m23926h(i13) < iM23926h / 2) {
            return m23925f(i13, objArr);
        }
        if (i13 <= 0) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C5121u1(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: renamed from: h */
    public static int m23926h(int i10) {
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

    /* JADX INFO: renamed from: l */
    public static AbstractC5043h1 m23927l() {
        return C5121u1.f20417i;
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC5043h1 m23928m(Object obj) {
        return new C5150z1("FIDO");
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC5043h1 m23929n(Object obj, Object obj2) {
        return m23925f(2, obj, obj2);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public abstract AbstractC5014c2 mo23894d();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC5043h1) && mo23915g() && ((AbstractC5043h1) obj).mo23915g() && hashCode() != obj.hashCode()) {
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

    /* JADX INFO: renamed from: g */
    public boolean mo23915g() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C5145y1.m24044a(this);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC5025e1 mo23930i() {
        AbstractC5025e1 abstractC5025e1 = this.f20259b;
        if (abstractC5025e1 != null) {
            return abstractC5025e1;
        }
        AbstractC5025e1 abstractC5025e1Mo23931j = mo23931j();
        this.f20259b = abstractC5025e1Mo23931j;
        return abstractC5025e1Mo23931j;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC5025e1 mo23931j() {
        Object[] array = toArray();
        AbstractC5020d2 abstractC5020d2 = AbstractC5025e1.f20245b;
        return AbstractC5025e1.m23890h(array, array.length);
    }
}
