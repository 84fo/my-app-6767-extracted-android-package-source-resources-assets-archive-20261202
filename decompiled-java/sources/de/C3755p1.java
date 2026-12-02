package de;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p558xd.InterfaceC12833a;

/* JADX INFO: renamed from: de.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3755p1 {

    /* JADX INFO: renamed from: a */
    public final Set f15873a = new HashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized void m19361a(InterfaceC12833a interfaceC12833a) {
        this.f15873a.add(interfaceC12833a);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m19362b(InterfaceC12833a interfaceC12833a) {
        this.f15873a.remove(interfaceC12833a);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m19363c(Object obj) {
        Iterator it = this.f15873a.iterator();
        while (it.hasNext()) {
            ((InterfaceC12833a) it.next()).mo636a(obj);
        }
    }
}
