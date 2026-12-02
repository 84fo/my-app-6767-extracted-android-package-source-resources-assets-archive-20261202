package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ld */
/* JADX INFO: loaded from: classes.dex */
public class C2046ld extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public Object[] f8565a;

    /* JADX INFO: renamed from: b */
    public int f8566b;

    /* JADX INFO: renamed from: c */
    public Map f8567c;

    /* JADX INFO: renamed from: d */
    public boolean f8568d;

    /* JADX INFO: renamed from: e */
    public volatile C2027kd f8569e;

    /* JADX INFO: renamed from: f */
    public Map f8570f;

    public /* synthetic */ C2046ld(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f8567c = map;
        this.f8570f = map;
    }

    /* JADX INFO: renamed from: a */
    public void mo10652a() {
        if (this.f8568d) {
            return;
        }
        this.f8567c = this.f8567c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8567c);
        this.f8570f = this.f8570f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8570f);
        this.f8568d = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10912b() {
        return this.f8568d;
    }

    /* JADX INFO: renamed from: c */
    public final int m10913c() {
        return this.f8566b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m10918h();
        if (this.f8566b != 0) {
            this.f8565a = null;
            this.f8566b = 0;
        }
        if (this.f8567c.isEmpty()) {
            return;
        }
        this.f8567c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m10923m(comparable) >= 0 || this.f8567c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Map.Entry m10914d(int i10) {
        if (i10 < this.f8566b) {
            return (C1990id) this.f8565a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX INFO: renamed from: e */
    public final Iterable m10915e() {
        return this.f8567c.isEmpty() ? Collections.EMPTY_SET : this.f8567c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f8569e == null) {
            this.f8569e = new C2027kd(this, null);
        }
        return this.f8569e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2046ld)) {
            return super.equals(obj);
        }
        C2046ld c2046ld = (C2046ld) obj;
        int size = size();
        if (size != c2046ld.size()) {
            return false;
        }
        int i10 = this.f8566b;
        if (i10 != c2046ld.f8566b) {
            return entrySet().equals(c2046ld.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!m10914d(i11).equals(c2046ld.m10914d(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f8567c.equals(c2046ld.f8567c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m10918h();
        int iM10923m = m10923m(comparable);
        if (iM10923m >= 0) {
            return ((C1990id) this.f8565a[iM10923m]).setValue(obj);
        }
        m10918h();
        if (this.f8565a == null) {
            this.f8565a = new Object[16];
        }
        int i10 = -(iM10923m + 1);
        if (i10 >= 16) {
            return m10925o().put(comparable, obj);
        }
        if (this.f8566b == 16) {
            C1990id c1990id = (C1990id) this.f8565a[15];
            this.f8566b = 15;
            m10925o().put(c1990id.m10674a(), c1990id.getValue());
        }
        Object[] objArr = this.f8565a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f8565a[i10] = new C1990id(this, comparable, obj);
        this.f8566b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM10923m = m10923m(comparable);
        return iM10923m >= 0 ? ((C1990id) this.f8565a[iM10923m]).getValue() : this.f8567c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f8566b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f8565a[i11].hashCode();
        }
        return this.f8567c.size() > 0 ? iHashCode + this.f8567c.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object[] m10919i() {
        return this.f8565a;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int m10920j() {
        return this.f8566b;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Map m10921k() {
        return this.f8567c;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final Object m10917g(int i10) {
        m10918h();
        Object value = ((C1990id) this.f8565a[i10]).getValue();
        Object[] objArr = this.f8565a;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f8566b - i10) - 1);
        this.f8566b--;
        if (!this.f8567c.isEmpty()) {
            Iterator it = m10925o().entrySet().iterator();
            Object[] objArr2 = this.f8565a;
            int i11 = this.f8566b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C1990id(this, (Comparable) entry.getKey(), entry.getValue());
            this.f8566b++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: m */
    public final int m10923m(Comparable comparable) {
        int i10 = this.f8566b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C1990id) this.f8565a[i11]).m10674a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C1990id) this.f8565a[i13]).m10674a());
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m10918h() {
        if (this.f8568d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: o */
    public final SortedMap m10925o() {
        m10918h();
        if (this.f8567c.isEmpty() && !(this.f8567c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8567c = treeMap;
            this.f8570f = treeMap.descendingMap();
        }
        return (SortedMap) this.f8567c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m10918h();
        Comparable comparable = (Comparable) obj;
        int iM10923m = m10923m(comparable);
        if (iM10923m >= 0) {
            return m10917g(iM10923m);
        }
        if (this.f8567c.isEmpty()) {
            return null;
        }
        return this.f8567c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8566b + this.f8567c.size();
    }
}
