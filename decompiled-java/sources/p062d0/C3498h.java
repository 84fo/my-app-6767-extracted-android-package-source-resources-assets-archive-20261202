package p062d0;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p297n0.C8503k3;
import p607z.InterfaceC13497h5;

/* JADX INFO: renamed from: d0.h */
/* JADX INFO: loaded from: classes.dex */
public class C3498h {

    /* JADX INFO: renamed from: a */
    public final CaptureSessionOnClosedNotCalledQuirk f15141a;

    /* JADX INFO: renamed from: d0.h$a */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18574a(InterfaceC13497h5 interfaceC13497h5);
    }

    public C3498h(C8503k3 c8503k3) {
        this.f15141a = (CaptureSessionOnClosedNotCalledQuirk) c8503k3.m34948b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public final void m18570a(Set<InterfaceC13497h5> set) {
        for (InterfaceC13497h5 interfaceC13497h5 : set) {
            interfaceC13497h5.mo51415b().mo51432r(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18571b(Set<InterfaceC13497h5> set) {
        for (InterfaceC13497h5 interfaceC13497h5 : set) {
            interfaceC13497h5.mo51415b().mo51433s(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18572c(InterfaceC13497h5 interfaceC13497h5, List<InterfaceC13497h5> list, List<InterfaceC13497h5> list2, a aVar) {
        InterfaceC13497h5 next;
        InterfaceC13497h5 next2;
        if (m18573d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<InterfaceC13497h5> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != interfaceC13497h5) {
                linkedHashSet.add(next2);
            }
            m18571b(linkedHashSet);
        }
        aVar.mo18574a(interfaceC13497h5);
        if (m18573d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<InterfaceC13497h5> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != interfaceC13497h5) {
                linkedHashSet2.add(next);
            }
            m18570a(linkedHashSet2);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m18573d() {
        return this.f15141a != null;
    }
}
