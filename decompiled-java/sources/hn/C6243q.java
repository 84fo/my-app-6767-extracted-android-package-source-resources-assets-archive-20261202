package hn;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p115ew.C4722e;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: hn.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C6243q extends AbstractC6239m {

    /* JADX INFO: renamed from: h */
    public static final Object f23793h = new Object();

    /* JADX INFO: renamed from: g */
    public Object[] f23794g;

    /* JADX INFO: renamed from: hn.q$a */
    public static final class a implements Iterator<Object>, Cloneable {

        /* JADX INFO: renamed from: a */
        public final AbstractC6239m.c f23795a;

        /* JADX INFO: renamed from: b */
        public final Object[] f23796b;

        /* JADX INFO: renamed from: c */
        public int f23797c;

        public a(AbstractC6239m.c cVar, Object[] objArr, int i10) {
            this.f23795a = cVar;
            this.f23796b = objArr;
            this.f23797c = i10;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a clone() {
            return new a(this.f23795a, this.f23796b, this.f23797c);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23797c < this.f23796b.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object[] objArr = this.f23796b;
            int i10 = this.f23797c;
            this.f23797c = i10 + 1;
            return objArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C6243q(Object obj) {
        int[] iArr = this.f23757b;
        int i10 = this.f23756a;
        iArr[i10] = 7;
        Object[] objArr = new Object[32];
        this.f23794g = objArr;
        this.f23756a = i10 + 1;
        objArr[i10] = obj;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: I */
    public int mo26950I(AbstractC6239m.b bVar) {
        Map.Entry<?, ?> entry = (Map.Entry) m27019d0(Map.Entry.class, AbstractC6239m.c.NAME);
        String strM27020e0 = m27020e0(entry);
        int length = bVar.f23763a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (bVar.f23763a[i10].equals(strM27020e0)) {
                this.f23794g[this.f23756a - 1] = entry.getValue();
                this.f23758c[this.f23756a - 2] = strM27020e0;
                return i10;
            }
        }
        return -1;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: K */
    public int mo26951K(AbstractC6239m.b bVar) {
        int i10 = this.f23756a;
        Object obj = i10 != 0 ? this.f23794g[i10 - 1] : null;
        if (!(obj instanceof String)) {
            if (obj != f23793h) {
                return -1;
            }
            throw new IllegalStateException("JsonReader is closed");
        }
        String str = (String) obj;
        int length = bVar.f23763a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (bVar.f23763a[i11].equals(str)) {
                m27018c0();
                return i11;
            }
        }
        return -1;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: O */
    public void mo26954O() {
        if (!this.f23761f) {
            this.f23794g[this.f23756a - 1] = ((Map.Entry) m27019d0(Map.Entry.class, AbstractC6239m.c.NAME)).getValue();
            this.f23758c[this.f23756a - 2] = "null";
            return;
        }
        AbstractC6239m.c cVarMo26973w = mo26973w();
        mo26969o();
        throw new C6236j("Cannot skip unexpected " + cVarMo26973w + " at " + m26974x());
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: Q */
    public void mo26955Q() {
        if (this.f23761f) {
            throw new C6236j("Cannot skip unexpected " + mo26973w() + " at " + m26974x());
        }
        int i10 = this.f23756a;
        if (i10 > 1) {
            this.f23758c[i10 - 2] = "null";
        }
        Object obj = i10 != 0 ? this.f23794g[i10 - 1] : null;
        if (obj instanceof a) {
            throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
        }
        if (obj instanceof Map.Entry) {
            Object[] objArr = this.f23794g;
            objArr[i10 - 1] = ((Map.Entry) objArr[i10 - 1]).getValue();
        } else {
            if (i10 > 0) {
                m27018c0();
                return;
            }
            throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: a */
    public void mo26958a() {
        List list = (List) m27019d0(List.class, AbstractC6239m.c.BEGIN_ARRAY);
        a aVar = new a(AbstractC6239m.c.END_ARRAY, list.toArray(new Object[list.size()]), 0);
        Object[] objArr = this.f23794g;
        int i10 = this.f23756a;
        objArr[i10 - 1] = aVar;
        this.f23757b[i10 - 1] = 1;
        this.f23759d[i10 - 1] = 0;
        if (aVar.hasNext()) {
            m27017b0(aVar.next());
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: b */
    public void mo26959b() {
        Map map = (Map) m27019d0(Map.class, AbstractC6239m.c.BEGIN_OBJECT);
        a aVar = new a(AbstractC6239m.c.END_OBJECT, map.entrySet().toArray(new Object[map.size()]), 0);
        Object[] objArr = this.f23794g;
        int i10 = this.f23756a;
        objArr[i10 - 1] = aVar;
        this.f23757b[i10 - 1] = 3;
        if (aVar.hasNext()) {
            m27017b0(aVar.next());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m27017b0(Object obj) {
        int i10 = this.f23756a;
        if (i10 == this.f23794g.length) {
            if (i10 == 256) {
                throw new C6236j("Nesting too deep at " + m26974x());
            }
            int[] iArr = this.f23757b;
            this.f23757b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f23758c;
            this.f23758c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f23759d;
            this.f23759d = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.f23794g;
            this.f23794g = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.f23794g;
        int i11 = this.f23756a;
        this.f23756a = i11 + 1;
        objArr2[i11] = obj;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: c */
    public void mo26960c() {
        AbstractC6239m.c cVar = AbstractC6239m.c.END_ARRAY;
        a aVar = (a) m27019d0(a.class, cVar);
        if (aVar.f23795a != cVar || aVar.hasNext()) {
            throw m26957Y(aVar, cVar);
        }
        m27018c0();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m27018c0() {
        int i10 = this.f23756a;
        int i11 = i10 - 1;
        this.f23756a = i11;
        Object[] objArr = this.f23794g;
        objArr[i11] = null;
        this.f23757b[i11] = 0;
        if (i11 > 0) {
            int[] iArr = this.f23759d;
            int i12 = i10 - 2;
            iArr[i12] = iArr[i12] + 1;
            Object obj = objArr[i10 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    m27017b0(it.next());
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Arrays.fill(this.f23794g, 0, this.f23756a, (Object) null);
        this.f23794g[0] = f23793h;
        this.f23757b[0] = 8;
        this.f23756a = 1;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: d */
    public void mo26961d() {
        AbstractC6239m.c cVar = AbstractC6239m.c.END_OBJECT;
        a aVar = (a) m27019d0(a.class, cVar);
        if (aVar.f23795a != cVar || aVar.hasNext()) {
            throw m26957Y(aVar, cVar);
        }
        this.f23758c[this.f23756a - 1] = null;
        m27018c0();
    }

    /* JADX INFO: renamed from: d0 */
    public final <T> T m27019d0(Class<T> cls, AbstractC6239m.c cVar) {
        int i10 = this.f23756a;
        Object obj = i10 != 0 ? this.f23794g[i10 - 1] : null;
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        if (obj == null && cVar == AbstractC6239m.c.NULL) {
            return null;
        }
        if (obj == f23793h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m26957Y(obj, cVar);
    }

    /* JADX INFO: renamed from: e0 */
    public final String m27020e0(Map.Entry<?, ?> entry) {
        Object key = entry.getKey();
        if (key instanceof String) {
            return (String) key;
        }
        throw m26957Y(key, AbstractC6239m.c.NAME);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: f */
    public boolean mo26963f() {
        int i10 = this.f23756a;
        if (i10 == 0) {
            return false;
        }
        Object obj = this.f23794g[i10 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: h */
    public boolean mo26965h() {
        Boolean bool = (Boolean) m27019d0(Boolean.class, AbstractC6239m.c.BOOLEAN);
        m27018c0();
        return bool.booleanValue();
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: k */
    public double mo26966k() throws C6237k {
        double dDoubleValue;
        AbstractC6239m.c cVar = AbstractC6239m.c.NUMBER;
        Object objM27019d0 = m27019d0(Object.class, cVar);
        if (objM27019d0 instanceof Number) {
            dDoubleValue = ((Number) objM27019d0).doubleValue();
        } else {
            if (!(objM27019d0 instanceof String)) {
                throw m26957Y(objM27019d0, cVar);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objM27019d0);
            } catch (NumberFormatException unused) {
                throw m26957Y(objM27019d0, AbstractC6239m.c.NUMBER);
            }
        }
        if (this.f23760e || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            m27018c0();
            return dDoubleValue;
        }
        throw new C6237k("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + m26974x());
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: m */
    public int mo26967m() {
        int iIntValueExact;
        AbstractC6239m.c cVar = AbstractC6239m.c.NUMBER;
        Object objM27019d0 = m27019d0(Object.class, cVar);
        if (objM27019d0 instanceof Number) {
            iIntValueExact = ((Number) objM27019d0).intValue();
        } else {
            if (!(objM27019d0 instanceof String)) {
                throw m26957Y(objM27019d0, cVar);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objM27019d0);
                } catch (NumberFormatException unused) {
                    throw m26957Y(objM27019d0, AbstractC6239m.c.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objM27019d0).intValueExact();
            }
        }
        m27018c0();
        return iIntValueExact;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: n */
    public long mo26968n() {
        long jLongValueExact;
        AbstractC6239m.c cVar = AbstractC6239m.c.NUMBER;
        Object objM27019d0 = m27019d0(Object.class, cVar);
        if (objM27019d0 instanceof Number) {
            jLongValueExact = ((Number) objM27019d0).longValue();
        } else {
            if (!(objM27019d0 instanceof String)) {
                throw m26957Y(objM27019d0, cVar);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objM27019d0);
                } catch (NumberFormatException unused) {
                    throw m26957Y(objM27019d0, AbstractC6239m.c.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objM27019d0).longValueExact();
            }
        }
        m27018c0();
        return jLongValueExact;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: o */
    public String mo26969o() {
        Map.Entry<?, ?> entry = (Map.Entry) m27019d0(Map.Entry.class, AbstractC6239m.c.NAME);
        String strM27020e0 = m27020e0(entry);
        this.f23794g[this.f23756a - 1] = entry.getValue();
        this.f23758c[this.f23756a - 2] = strM27020e0;
        return strM27020e0;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: p */
    public <T> T mo26970p() {
        m27019d0(Void.class, AbstractC6239m.c.NULL);
        m27018c0();
        return null;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: r */
    public InterfaceC4726g mo26971r() throws IOException {
        Object objM26949E = m26949E();
        C4722e c4722e = new C4722e();
        AbstractC6246t abstractC6246tM27027r = AbstractC6246t.m27027r(c4722e);
        try {
            abstractC6246tM27027r.m27037n(objM26949E);
            abstractC6246tM27027r.close();
            return c4722e;
        } catch (Throwable th2) {
            if (abstractC6246tM27027r != null) {
                try {
                    abstractC6246tM27027r.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: s */
    public String mo26972s() {
        int i10 = this.f23756a;
        Object obj = i10 != 0 ? this.f23794g[i10 - 1] : null;
        if (obj instanceof String) {
            m27018c0();
            return (String) obj;
        }
        if (obj instanceof Number) {
            m27018c0();
            return obj.toString();
        }
        if (obj == f23793h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m26957Y(obj, AbstractC6239m.c.STRING);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: w */
    public AbstractC6239m.c mo26973w() {
        int i10 = this.f23756a;
        if (i10 == 0) {
            return AbstractC6239m.c.END_DOCUMENT;
        }
        Object obj = this.f23794g[i10 - 1];
        if (obj instanceof a) {
            return ((a) obj).f23795a;
        }
        if (obj instanceof List) {
            return AbstractC6239m.c.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return AbstractC6239m.c.BEGIN_OBJECT;
        }
        if (obj instanceof Map.Entry) {
            return AbstractC6239m.c.NAME;
        }
        if (obj instanceof String) {
            return AbstractC6239m.c.STRING;
        }
        if (obj instanceof Boolean) {
            return AbstractC6239m.c.BOOLEAN;
        }
        if (obj instanceof Number) {
            return AbstractC6239m.c.NUMBER;
        }
        if (obj == null) {
            return AbstractC6239m.c.NULL;
        }
        if (obj == f23793h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw m26957Y(obj, "a JSON value");
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: y */
    public AbstractC6239m mo26975y() {
        return new C6243q(this);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: z */
    public void mo26976z() {
        if (mo26963f()) {
            m27017b0(mo26969o());
        }
    }

    public C6243q(C6243q c6243q) {
        super(c6243q);
        this.f23794g = (Object[]) c6243q.f23794g.clone();
        for (int i10 = 0; i10 < this.f23756a; i10++) {
            Object[] objArr = this.f23794g;
            Object obj = objArr[i10];
            if (obj instanceof a) {
                objArr[i10] = ((a) obj).clone();
            }
        }
    }
}
