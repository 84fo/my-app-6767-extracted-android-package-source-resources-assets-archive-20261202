package kg;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p335of.C9643c;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p335of.InterfaceC9653i;

/* JADX INFO: renamed from: kg.b */
/* JADX INFO: loaded from: classes2.dex */
public class C7167b implements InterfaceC9653i {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m29934b(String str, C9643c c9643c, InterfaceC9645d interfaceC9645d) {
        try {
            C7168c.m29937b(str);
            return c9643c.m38620h().create(interfaceC9645d);
        } finally {
            C7168c.m29936a();
        }
    }

    @Override // p335of.InterfaceC9653i
    /* JADX INFO: renamed from: a */
    public List<C9643c<?>> mo29935a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C9643c<?> c9643cM38627r : componentRegistrar.getComponents()) {
            final String strM38621i = c9643cM38627r.m38621i();
            if (strM38621i != null) {
                c9643cM38627r = c9643cM38627r.m38627r(new InterfaceC9651g() { // from class: kg.a
                    @Override // p335of.InterfaceC9651g
                    public final Object create(InterfaceC9645d interfaceC9645d) {
                        return C7167b.m29934b(strM38621i, c9643cM38627r, interfaceC9645d);
                    }
                });
            }
            arrayList.add(c9643cM38627r);
        }
        return arrayList;
    }
}
