package p160h1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p144g0.C5526k0;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;
import p298n1.C8580b;

/* JADX INFO: renamed from: h1.e */
/* JADX INFO: loaded from: classes.dex */
public class C6078e implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f23363c;

    /* JADX INFO: renamed from: d */
    public final C5526k0 f23364d;

    /* JADX INFO: renamed from: e */
    public final Map<Integer, InterfaceC8442a2> f23365e = new HashMap();

    public C6078e(InterfaceC8576z1 interfaceC8576z1, C5526k0 c5526k0) {
        this.f23363c = interfaceC8576z1;
        this.f23364d = c5526k0;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8442a2 m26594c(InterfaceC8442a2 interfaceC8442a2, C5526k0 c5526k0) {
        if (interfaceC8442a2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC8442a2.c cVar : interfaceC8442a2.mo26570b()) {
            if (C8580b.m35288f(cVar, c5526k0)) {
                arrayList.add(cVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC8442a2.b.m34700h(interfaceC8442a2.mo26569a(), interfaceC8442a2.mo26571e(), interfaceC8442a2.mo26572f(), arrayList);
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC8442a2 m26595d(int i10) {
        if (this.f23365e.containsKey(Integer.valueOf(i10))) {
            return this.f23365e.get(Integer.valueOf(i10));
        }
        if (!this.f23363c.mo26583a(i10)) {
            return null;
        }
        InterfaceC8442a2 interfaceC8442a2M26594c = m26594c(this.f23363c.mo26584b(i10), this.f23364d);
        this.f23365e.put(Integer.valueOf(i10), interfaceC8442a2M26594c);
        return interfaceC8442a2M26594c;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return this.f23363c.mo26583a(i10) && m26595d(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        return m26595d(i10);
    }
}
