package ke;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import je.C6866n;

/* JADX INFO: renamed from: ke.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7154w<E> extends AbstractC7144r<E> implements Set<E> {

    /* JADX INFO: renamed from: b */
    public transient AbstractC7148t<E> f27987b;

    /* JADX INFO: renamed from: h */
    public static int m29897h(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            C6866n.m28859e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: i */
    public static <E> AbstractC7154w<E> m29898i(int i10, Object... objArr) {
        if (i10 == 0) {
            return m29901q();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m29902t(obj);
        }
        int iM29897h = m29897h(i10);
        Object[] objArr2 = new Object[iM29897h];
        int i11 = iM29897h - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objM29770a = C7133l0.m29770a(objArr[i14], i14);
            int iHashCode = objM29770a.hashCode();
            int iM29790b = C7140p.m29790b(iHashCode);
            while (true) {
                int i15 = iM29790b & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objM29770a;
                    objArr2[i15] = objM29770a;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objM29770a)) {
                    break;
                }
                iM29790b++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C7151u0(obj3);
        }
        if (m29897h(i13) < iM29897h / 2) {
            return m29898i(i13, objArr);
        }
        if (m29905x(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C7145r0(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: renamed from: j */
    public static <E> AbstractC7154w<E> m29899j(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC7154w) && !(collection instanceof SortedSet)) {
            AbstractC7154w<E> abstractC7154w = (AbstractC7154w) collection;
            if (!abstractC7154w.mo29796f()) {
                return abstractC7154w;
            }
        }
        Object[] array = collection.toArray();
        return m29898i(array.length, array);
    }

    /* JADX INFO: renamed from: l */
    public static <E> AbstractC7154w<E> m29900l(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? m29898i(eArr.length, (Object[]) eArr.clone()) : m29902t(eArr[0]);
        }
        return m29901q();
    }

    /* JADX INFO: renamed from: q */
    public static <E> AbstractC7154w<E> m29901q() {
        return C7145r0.f27944i;
    }

    /* JADX INFO: renamed from: t */
    public static <E> AbstractC7154w<E> m29902t(E e10) {
        return new C7151u0(e10);
    }

    /* JADX INFO: renamed from: v */
    public static <E> AbstractC7154w<E> m29903v(E e10, E e11, E e12) {
        return m29898i(3, e10, e11, e12);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: w */
    public static <E> AbstractC7154w<E> m29904w(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        C6866n.m28859e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return m29898i(length, objArr);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m29905x(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: a */
    public AbstractC7148t<E> mo29825a() {
        AbstractC7148t<E> abstractC7148t = this.f27987b;
        if (abstractC7148t != null) {
            return abstractC7148t;
        }
        AbstractC7148t<E> abstractC7148tMo29823m = mo29823m();
        this.f27987b = abstractC7148tMo29823m;
        return abstractC7148tMo29823m;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC7154w) && mo29833n() && ((AbstractC7154w) obj).mo29833n() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C7149t0.m29870a(this, obj);
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: g */
    public abstract AbstractC7159y0<E> iterator();

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C7149t0.m29871b(this);
    }

    /* JADX INFO: renamed from: m */
    public AbstractC7148t<E> mo29823m() {
        return AbstractC7148t.m29850h(toArray());
    }

    /* JADX INFO: renamed from: n */
    public boolean mo29833n() {
        return false;
    }
}
