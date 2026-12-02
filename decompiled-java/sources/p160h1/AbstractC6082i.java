package p160h1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p297n0.InterfaceC8442a2;
import p549x2.C12778g;

/* JADX INFO: renamed from: h1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6082i implements InterfaceC8442a2 {
    /* JADX INFO: renamed from: h */
    public static AbstractC6082i m26605h(int i10, int i11, List<InterfaceC8442a2.a> list, List<InterfaceC8442a2.c> list2) {
        C12778g.m48582b(!list2.isEmpty(), "Should contain at least one VideoProfile.");
        return new C6074a(i10, i11, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)), !list.isEmpty() ? list.get(0) : null, list2.get(0));
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC6082i m26606i(InterfaceC8442a2 interfaceC8442a2) {
        return m26605h(interfaceC8442a2.mo26569a(), interfaceC8442a2.mo26571e(), interfaceC8442a2.mo26572f(), interfaceC8442a2.mo26570b());
    }

    /* JADX INFO: renamed from: j */
    public abstract InterfaceC8442a2.a mo26573j();

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC8442a2.c mo26574k();
}
