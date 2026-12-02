package ke;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import je.C6866n;

/* JADX INFO: renamed from: ke.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7143q0<K, V> extends AbstractC7150u<K, V> {

    /* JADX INFO: renamed from: h */
    public static final AbstractC7150u<Object, Object> f27925h = new C7143q0(null, new Object[0], 0);

    /* JADX INFO: renamed from: e */
    public final transient Object f27926e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f27927f;

    /* JADX INFO: renamed from: g */
    public final transient int f27928g;

    /* JADX INFO: renamed from: ke.q0$a */
    public static class a<K, V> extends AbstractC7154w<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC7150u<K, V> f27929c;

        /* JADX INFO: renamed from: d */
        public final transient Object[] f27930d;

        /* JADX INFO: renamed from: e */
        public final transient int f27931e;

        /* JADX INFO: renamed from: f */
        public final transient int f27932f;

        /* JADX INFO: renamed from: ke.q0$a$a, reason: collision with other inner class name */
        public class C14122a extends AbstractC7148t<Map.Entry<K, V>> {
            public C14122a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i10) {
                C6866n.m28864j(i10, a.this.f27932f);
                int i11 = i10 * 2;
                Object obj = a.this.f27930d[a.this.f27931e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f27930d[i11 + (a.this.f27931e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // ke.AbstractC7144r
            /* JADX INFO: renamed from: f */
            public boolean mo29796f() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f27932f;
            }
        }

        public a(AbstractC7150u<K, V> abstractC7150u, Object[] objArr, int i10, int i11) {
            this.f27929c = abstractC7150u;
            this.f27930d = objArr;
            this.f27931e = i10;
            this.f27932f = i11;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: b */
        public int mo29792b(Object[] objArr, int i10) {
            return mo29825a().mo29792b(objArr, i10);
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f27929c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return true;
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: g */
        public AbstractC7159y0<Map.Entry<K, V>> iterator() {
            return mo29825a().iterator();
        }

        @Override // ke.AbstractC7154w
        /* JADX INFO: renamed from: m */
        public AbstractC7148t<Map.Entry<K, V>> mo29823m() {
            return new C14122a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27932f;
        }
    }

    /* JADX INFO: renamed from: ke.q0$b */
    public static final class b<K> extends AbstractC7154w<K> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC7150u<K, ?> f27934c;

        /* JADX INFO: renamed from: d */
        public final transient AbstractC7148t<K> f27935d;

        public b(AbstractC7150u<K, ?> abstractC7150u, AbstractC7148t<K> abstractC7148t) {
            this.f27934c = abstractC7150u;
            this.f27935d = abstractC7148t;
        }

        @Override // ke.AbstractC7154w, ke.AbstractC7144r
        /* JADX INFO: renamed from: a */
        public AbstractC7148t<K> mo29825a() {
            return this.f27935d;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: b */
        public int mo29792b(Object[] objArr, int i10) {
            return mo29825a().mo29792b(objArr, i10);
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27934c.get(obj) != null;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return true;
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: g */
        public AbstractC7159y0<K> iterator() {
            return mo29825a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27934c.size();
        }
    }

    /* JADX INFO: renamed from: ke.q0$c */
    public static final class c extends AbstractC7148t<Object> {

        /* JADX INFO: renamed from: c */
        public final transient Object[] f27936c;

        /* JADX INFO: renamed from: d */
        public final transient int f27937d;

        /* JADX INFO: renamed from: e */
        public final transient int f27938e;

        public c(Object[] objArr, int i10, int i11) {
            this.f27936c = objArr;
            this.f27937d = i10;
            this.f27938e = i11;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i10) {
            C6866n.m28864j(i10, this.f27938e);
            Object obj = this.f27936c[(i10 * 2) + this.f27937d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f27938e;
        }
    }

    public C7143q0(Object obj, Object[] objArr, int i10) {
        this.f27926e = obj;
        this.f27927f = objArr;
        this.f27928g = i10;
    }

    /* JADX INFO: renamed from: p */
    public static <K, V> C7143q0<K, V> m29814p(int i10, Object[] objArr) {
        return m29815r(i10, objArr, null);
    }

    /* JADX INFO: renamed from: r */
    public static <K, V> C7143q0<K, V> m29815r(int i10, Object[] objArr, AbstractC7150u.a<K, V> aVar) {
        if (i10 == 0) {
            return (C7143q0) f27925h;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C7122g.m29667a(obj, obj2);
            return new C7143q0<>(null, objArr, 1);
        }
        C6866n.m28869o(i10, objArr.length >> 1);
        Object objM29816s = m29816s(objArr, i10, AbstractC7154w.m29897h(i10), 0);
        if (objM29816s instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM29816s;
            AbstractC7150u.a.C14124a c14124a = (AbstractC7150u.a.C14124a) objArr2[2];
            if (aVar == null) {
                throw c14124a.m29890a();
            }
            aVar.f27973e = c14124a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM29816s = obj3;
            i10 = iIntValue;
        }
        return new C7143q0<>(objM29816s, objArr, i10);
    }

    /* JADX INFO: renamed from: s */
    public static Object m29816s(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC7150u.a.C14124a c14124a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            C7122g.m29667a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                C7122g.m29667a(obj3, obj4);
                int iM29790b = C7140p.m29790b(obj3.hashCode());
                while (true) {
                    int i20 = iM29790b & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c14124a = new AbstractC7150u.a.C14124a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iM29790b = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c14124a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                C7122g.m29667a(obj6, obj7);
                int iM29790b2 = C7140p.m29790b(obj6.hashCode());
                while (true) {
                    int i27 = iM29790b2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c14124a = new AbstractC7150u.a.C14124a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iM29790b2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c14124a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            C7122g.m29667a(obj9, obj10);
            int iM29790b3 = C7140p.m29790b(obj9.hashCode());
            while (true) {
                int i34 = iM29790b3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c14124a = new AbstractC7150u.a.C14124a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iM29790b3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c14124a;
        return objArr2;
    }

    /* JADX INFO: renamed from: t */
    public static Object m29817t(Object[] objArr, int i10, int i11, int i12) {
        Object objM29816s = m29816s(objArr, i10, i11, i12);
        if (objM29816s instanceof Object[]) {
            throw ((AbstractC7150u.a.C14124a) ((Object[]) objM29816s)[2]).m29890a();
        }
        return objM29816s;
    }

    /* JADX INFO: renamed from: u */
    public static Object m29818u(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM29790b = C7140p.m29790b(obj2.hashCode());
            while (true) {
                int i12 = iM29790b & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iM29790b = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM29790b2 = C7140p.m29790b(obj2.hashCode());
            while (true) {
                int i14 = iM29790b2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iM29790b2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM29790b3 = C7140p.m29790b(obj2.hashCode());
            while (true) {
                int i16 = iM29790b3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iM29790b3 = i16 + 1;
            }
        }
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: d */
    public AbstractC7154w<Map.Entry<K, V>> mo29786d() {
        return new a(this, this.f27927f, 0, this.f27928g);
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: e */
    public AbstractC7154w<K> mo29787e() {
        return new b(this, new c(this.f27927f, 0, this.f27928g));
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: f */
    public AbstractC7144r<V> mo29798f() {
        return new c(this.f27927f, 1, this.f27928g);
    }

    @Override // ke.AbstractC7150u, java.util.Map
    public V get(Object obj) {
        V v8 = (V) m29818u(this.f27926e, this.f27927f, this.f27928g, 0, obj);
        if (v8 == null) {
            return null;
        }
        return v8;
    }

    @Override // java.util.Map
    public int size() {
        return this.f27928g;
    }
}
