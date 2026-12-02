package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1832a7 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC2123q m9996a(Object obj) {
        if (obj == null) {
            return InterfaceC2123q.f8820Do;
        }
        if (obj instanceof String) {
            return new C2195u((String) obj);
        }
        if (obj instanceof Double) {
            return new C1994j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C1994j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C1994j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C1938g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C1919f c1919f = new C1919f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c1919f.m10517n(c1919f.m10514j(), m9996a(it.next()));
            }
            return c1919f;
        }
        C2069n c2069n = new C2069n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC2123q interfaceC2123qM9996a = m9996a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c2069n.mo10510d((String) string, interfaceC2123qM9996a);
            }
        }
        return c2069n;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2123q m9997b(C1947g8 c1947g8) {
        if (c1947g8 == null) {
            return InterfaceC2123q.f8819Co;
        }
        int iM10606O = c1947g8.m10606O() - 1;
        if (iM10606O == 1) {
            return c1947g8.m10600H() ? new C2195u(c1947g8.m10601I()) : InterfaceC2123q.f8826Ko;
        }
        if (iM10606O == 2) {
            return c1947g8.m10604L() ? new C1994j(Double.valueOf(c1947g8.m10605M())) : new C1994j(null);
        }
        if (iM10606O == 3) {
            return c1947g8.m10602J() ? new C1938g(Boolean.valueOf(c1947g8.m10603K())) : new C1938g(null);
        }
        if (iM10606O != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listM10598F = c1947g8.m10598F();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM10598F.iterator();
        while (it.hasNext()) {
            arrayList.add(m9997b((C1947g8) it.next()));
        }
        return new C2141r(c1947g8.m10599G(), arrayList);
    }
}
