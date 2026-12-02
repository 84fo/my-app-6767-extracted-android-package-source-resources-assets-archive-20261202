package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2105p extends AbstractC2013k implements InterfaceC2051m {

    /* JADX INFO: renamed from: c */
    public final List f8793c;

    /* JADX INFO: renamed from: d */
    public final List f8794d;

    /* JADX INFO: renamed from: e */
    public C2272y4 f8795e;

    public C2105p(C2105p c2105p) {
        super(c2105p.f8530a);
        ArrayList arrayList = new ArrayList(c2105p.f8793c.size());
        this.f8793c = arrayList;
        arrayList.addAll(c2105p.f8793c);
        ArrayList arrayList2 = new ArrayList(c2105p.f8794d.size());
        this.f8794d = arrayList2;
        arrayList2.addAll(c2105p.f8794d);
        this.f8795e = c2105p.f8795e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k, com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return new C2105p(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        C2272y4 c2272y4M11442c = this.f8795e.m11442c();
        int i10 = 0;
        while (true) {
            List list2 = this.f8793c;
            if (i10 >= list2.size()) {
                break;
            }
            if (i10 < list.size()) {
                c2272y4M11442c.m11445f((String) list2.get(i10), c2272y4.m11440a((InterfaceC2123q) list.get(i10)));
            } else {
                c2272y4M11442c.m11445f((String) list2.get(i10), InterfaceC2123q.f8819Co);
            }
            i10++;
        }
        for (InterfaceC2123q interfaceC2123q : this.f8794d) {
            InterfaceC2123q interfaceC2123qM11440a = c2272y4M11442c.m11440a(interfaceC2123q);
            if (interfaceC2123qM11440a instanceof C2141r) {
                interfaceC2123qM11440a = c2272y4M11442c.m11440a(interfaceC2123q);
            }
            if (interfaceC2123qM11440a instanceof C1957h) {
                return ((C1957h) interfaceC2123qM11440a).m10634b();
            }
        }
        return InterfaceC2123q.f8819Co;
    }

    public C2105p(String str, List list, List list2, C2272y4 c2272y4) {
        super(str);
        this.f8793c = new ArrayList();
        this.f8795e = c2272y4;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f8793c.add(((InterfaceC2123q) it.next()).zzc());
            }
        }
        this.f8794d = new ArrayList(list2);
    }
}
