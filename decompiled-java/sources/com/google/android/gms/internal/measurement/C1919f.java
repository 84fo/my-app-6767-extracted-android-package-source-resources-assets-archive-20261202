package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1919f implements Iterable, InterfaceC2123q, InterfaceC2051m {

    /* JADX INFO: renamed from: a */
    public final SortedMap f8442a;

    /* JADX INFO: renamed from: b */
    public final Map f8443b;

    public C1919f() {
        this.f8442a = new TreeMap();
        this.f8443b = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        C1919f c1919f = new C1919f();
        for (Map.Entry entry : this.f8442a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC2051m) {
                c1919f.f8442a.put((Integer) entry.getKey(), (InterfaceC2123q) entry.getValue());
            } else {
                c1919f.f8442a.put((Integer) entry.getKey(), ((InterfaceC2123q) entry.getValue()).mo10508a());
            }
        }
        return c1919f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: c */
    public final InterfaceC2123q mo10509c(String str) {
        InterfaceC2123q interfaceC2123q;
        if ("length".equals(str)) {
            return new C1994j(Double.valueOf(m10514j()));
        }
        return (!mo10511g(str) || (interfaceC2123q = (InterfaceC2123q) this.f8443b.get(str)) == null) ? InterfaceC2123q.f8819Co : interfaceC2123q;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: d */
    public final void mo10510d(String str, InterfaceC2123q interfaceC2123q) {
        if (interfaceC2123q == null) {
            this.f8443b.remove(str);
        } else {
            this.f8443b.put(str, interfaceC2123q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? C1882d0.m10174a(str, this, c2272y4, list) : InterfaceC2051m.m10990b(this, new C2195u(str), c2272y4, list);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1919f)) {
            return false;
        }
        C1919f c1919f = (C1919f) obj;
        if (m10514j() != c1919f.m10514j()) {
            return false;
        }
        SortedMap sortedMap = this.f8442a;
        if (sortedMap.isEmpty()) {
            return c1919f.f8442a.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!m10516m(iIntValue).equals(c1919f.m10516m(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: g */
    public final boolean mo10511g(String str) {
        return "length".equals(str) || this.f8443b.containsKey(str);
    }

    /* JADX INFO: renamed from: h */
    public final List m10512h() {
        ArrayList arrayList = new ArrayList(m10514j());
        for (int i10 = 0; i10 < m10514j(); i10++) {
            arrayList.add(m10516m(i10));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f8442a.hashCode() * 31;
    }

    /* JADX INFO: renamed from: i */
    public final Iterator m10513i() {
        return this.f8442a.keySet().iterator();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1900e(this);
    }

    /* JADX INFO: renamed from: j */
    public final int m10514j() {
        SortedMap sortedMap = this.f8442a;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    /* JADX INFO: renamed from: l */
    public final int m10515l() {
        return this.f8442a.size();
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC2123q m10516m(int i10) {
        InterfaceC2123q interfaceC2123q;
        if (i10 < m10514j()) {
            return (!m10518q(i10) || (interfaceC2123q = (InterfaceC2123q) this.f8442a.get(Integer.valueOf(i10))) == null) ? InterfaceC2123q.f8819Co : interfaceC2123q;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    /* JADX INFO: renamed from: n */
    public final void m10517n(int i10, InterfaceC2123q interfaceC2123q) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
            sb2.append("Out of bounds index: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (interfaceC2123q == null) {
            this.f8442a.remove(Integer.valueOf(i10));
        } else {
            this.f8442a.put(Integer.valueOf(i10), interfaceC2123q);
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10518q(int i10) {
        if (i10 >= 0) {
            SortedMap sortedMap = this.f8442a;
            if (i10 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i10));
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i10);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    /* JADX INFO: renamed from: t */
    public final void m10519t() {
        this.f8442a.clear();
    }

    public final String toString() {
        return m10522x(",");
    }

    /* JADX INFO: renamed from: v */
    public final void m10520v(int i10, InterfaceC2123q interfaceC2123q) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
            sb2.append("Invalid value index: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 >= m10514j()) {
            m10517n(i10, interfaceC2123q);
            return;
        }
        SortedMap sortedMap = this.f8442a;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i10; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC2123q interfaceC2123q2 = (InterfaceC2123q) sortedMap.get(numValueOf);
            if (interfaceC2123q2 != null) {
                m10517n(iIntValue + 1, interfaceC2123q2);
                sortedMap.remove(numValueOf);
            }
        }
        m10517n(i10, interfaceC2123q);
    }

    /* JADX INFO: renamed from: w */
    public final void m10521w(int i10) {
        SortedMap sortedMap = this.f8442a;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i10 > iIntValue || i10 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i10));
        if (i10 == iIntValue) {
            int i11 = i10 - 1;
            Integer numValueOf = Integer.valueOf(i11);
            if (sortedMap.containsKey(numValueOf) || i11 < 0) {
                return;
            }
            sortedMap.put(numValueOf, InterfaceC2123q.f8819Co);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i10);
            InterfaceC2123q interfaceC2123q = (InterfaceC2123q) sortedMap.get(numValueOf2);
            if (interfaceC2123q != null) {
                sortedMap.put(Integer.valueOf(i10 - 1), interfaceC2123q);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final String m10522x(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f8442a.isEmpty()) {
            int i10 = 0;
            while (true) {
                str2 = str == null ? BuildConfig.FLAVOR : str;
                if (i10 >= m10514j()) {
                    break;
                }
                InterfaceC2123q interfaceC2123qM10516m = m10516m(i10);
                sb2.append(str2);
                if (!(interfaceC2123qM10516m instanceof C2213v) && !(interfaceC2123qM10516m instanceof C2087o)) {
                    sb2.append(interfaceC2123qM10516m.zzc());
                }
                i10++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return m10522x(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        SortedMap sortedMap = this.f8442a;
        if (sortedMap.size() == 1) {
            return m10516m(0).zzd();
        }
        return sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return new C1881d(this, this.f8442a.keySet().iterator(), this.f8443b.keySet().iterator());
    }

    public C1919f(List list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                m10517n(i10, (InterfaceC2123q) list.get(i10));
            }
        }
    }
}
