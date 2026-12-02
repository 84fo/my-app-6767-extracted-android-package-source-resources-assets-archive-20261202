package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p6 */
/* JADX INFO: loaded from: classes.dex */
public class C2478p6 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public Object[] f9357a;

    /* JADX INFO: renamed from: b */
    public int f9358b;

    /* JADX INFO: renamed from: c */
    public Map f9359c;

    /* JADX INFO: renamed from: d */
    public boolean f9360d;

    /* JADX INFO: renamed from: e */
    public volatile C2456n6 f9361e;

    /* JADX INFO: renamed from: f */
    public Map f9362f;

    public /* synthetic */ C2478p6(C2467o6 c2467o6) {
        Map map = Collections.EMPTY_MAP;
        this.f9359c = map;
        this.f9362f = map;
    }

    /* JADX INFO: renamed from: a */
    public void mo11888a() {
        if (this.f9360d) {
            return;
        }
        this.f9359c = this.f9359c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f9359c);
        this.f9362f = this.f9362f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f9362f);
        this.f9360d = true;
    }

    /* JADX INFO: renamed from: c */
    public final int m12033c() {
        return this.f9358b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m12041o();
        if (this.f9358b != 0) {
            this.f9357a = null;
            this.f9358b = 0;
        }
        if (this.f9359c.isEmpty()) {
            return;
        }
        this.f9359c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m12038l(comparable) >= 0 || this.f9359c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Iterable m12034d() {
        return this.f9359c.isEmpty() ? Collections.EMPTY_SET : this.f9359c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f9361e == null) {
            this.f9361e = new C2456n6(this, null);
        }
        return this.f9361e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2478p6)) {
            return super.equals(obj);
        }
        C2478p6 c2478p6 = (C2478p6) obj;
        int size = size();
        if (size != c2478p6.size()) {
            return false;
        }
        int i10 = this.f9358b;
        if (i10 != c2478p6.f9358b) {
            return entrySet().equals(c2478p6.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!m12036g(i11).equals(c2478p6.m12036g(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f9359c.equals(c2478p6.f9359c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m12041o();
        int iM12038l = m12038l(comparable);
        if (iM12038l >= 0) {
            return ((C2423k6) this.f9357a[iM12038l]).setValue(obj);
        }
        m12041o();
        if (this.f9357a == null) {
            this.f9357a = new Object[16];
        }
        int i10 = -(iM12038l + 1);
        if (i10 >= 16) {
            return m12040n().put(comparable, obj);
        }
        if (this.f9358b == 16) {
            C2423k6 c2423k6 = (C2423k6) this.f9357a[15];
            this.f9358b = 15;
            m12040n().put(c2423k6.m11910a(), c2423k6.getValue());
        }
        Object[] objArr = this.f9357a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f9357a[i10] = new C2423k6(this, comparable, obj);
        this.f9358b++;
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Map.Entry m12036g(int i10) {
        if (i10 < this.f9358b) {
            return (C2423k6) this.f9357a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM12038l = m12038l(comparable);
        return iM12038l >= 0 ? ((C2423k6) this.f9357a[iM12038l]).getValue() : this.f9359c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f9358b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f9357a[i11].hashCode();
        }
        return this.f9359c.size() > 0 ? iHashCode + this.f9359c.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12037j() {
        return this.f9360d;
    }

    /* JADX INFO: renamed from: l */
    public final int m12038l(Comparable comparable) {
        int i10 = this.f9358b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C2423k6) this.f9357a[i11]).m11910a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C2423k6) this.f9357a[i13]).m11910a());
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

    /* JADX INFO: renamed from: m */
    public final Object m12039m(int i10) {
        m12041o();
        Object value = ((C2423k6) this.f9357a[i10]).getValue();
        Object[] objArr = this.f9357a;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f9358b - i10) - 1);
        this.f9358b--;
        if (!this.f9359c.isEmpty()) {
            Iterator it = m12040n().entrySet().iterator();
            Object[] objArr2 = this.f9357a;
            int i11 = this.f9358b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C2423k6(this, (Comparable) entry.getKey(), entry.getValue());
            this.f9358b++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: n */
    public final SortedMap m12040n() {
        m12041o();
        if (this.f9359c.isEmpty() && !(this.f9359c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f9359c = treeMap;
            this.f9362f = treeMap.descendingMap();
        }
        return (SortedMap) this.f9359c;
    }

    /* JADX INFO: renamed from: o */
    public final void m12041o() {
        if (this.f9360d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m12041o();
        Comparable comparable = (Comparable) obj;
        int iM12038l = m12038l(comparable);
        if (iM12038l >= 0) {
            return m12039m(iM12038l);
        }
        if (this.f9359c.isEmpty()) {
            return null;
        }
        return this.f9359c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f9358b + this.f9359c.size();
    }
}
