package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2272y4 {

    /* JADX INFO: renamed from: a */
    public final C2272y4 f9022a;

    /* JADX INFO: renamed from: b */
    public final C2267y f9023b;

    /* JADX INFO: renamed from: c */
    public final Map f9024c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map f9025d = new HashMap();

    public C2272y4(C2272y4 c2272y4, C2267y c2267y) {
        this.f9022a = c2272y4;
        this.f9023b = c2267y;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q m11440a(InterfaceC2123q interfaceC2123q) {
        return this.f9023b.m11438b(this, interfaceC2123q);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2123q m11441b(C1919f c1919f) {
        InterfaceC2123q interfaceC2123qM11438b = InterfaceC2123q.f8819Co;
        Iterator itM10513i = c1919f.m10513i();
        while (itM10513i.hasNext()) {
            interfaceC2123qM11438b = this.f9023b.m11438b(this, c1919f.m10516m(((Integer) itM10513i.next()).intValue()));
            if (interfaceC2123qM11438b instanceof C1957h) {
                break;
            }
        }
        return interfaceC2123qM11438b;
    }

    /* JADX INFO: renamed from: c */
    public final C2272y4 m11442c() {
        return new C2272y4(this, this.f9023b);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11443d(String str) {
        if (this.f9024c.containsKey(str)) {
            return true;
        }
        C2272y4 c2272y4 = this.f9022a;
        if (c2272y4 != null) {
            return c2272y4.m11443d(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m11444e(String str, InterfaceC2123q interfaceC2123q) {
        C2272y4 c2272y4;
        Map map = this.f9024c;
        if (!map.containsKey(str) && (c2272y4 = this.f9022a) != null && c2272y4.m11443d(str)) {
            c2272y4.m11444e(str, interfaceC2123q);
        } else {
            if (this.f9025d.containsKey(str)) {
                return;
            }
            if (interfaceC2123q == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC2123q);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11445f(String str, InterfaceC2123q interfaceC2123q) {
        if (this.f9025d.containsKey(str)) {
            return;
        }
        if (interfaceC2123q == null) {
            this.f9024c.remove(str);
        } else {
            this.f9024c.put(str, interfaceC2123q);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11446g(String str, InterfaceC2123q interfaceC2123q) {
        m11445f(str, interfaceC2123q);
        this.f9025d.put(str, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q m11447h(String str) {
        Map map = this.f9024c;
        if (map.containsKey(str)) {
            return (InterfaceC2123q) map.get(str);
        }
        C2272y4 c2272y4 = this.f9022a;
        if (c2272y4 != null) {
            return c2272y4.m11447h(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }
}
