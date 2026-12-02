package p160h1;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import p118f1.C4815o;
import p118f1.C4842x;
import p144g0.C5526k0;
import p283m1.InterfaceC7845r1;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;
import p298n1.C8580b;
import p298n1.C8581c;
import p353p0.C9823e;
import p518w0.C12393d;
import p549x2.C12778g;

/* JADX INFO: renamed from: h1.h */
/* JADX INFO: loaded from: classes.dex */
public class C6081h implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f23368c;

    /* JADX INFO: renamed from: d */
    public final Set<C4842x> f23369d;

    /* JADX INFO: renamed from: e */
    public final Set<Size> f23370e;

    /* JADX INFO: renamed from: f */
    public final Set<C5526k0> f23371f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7845r1.a f23372g;

    /* JADX INFO: renamed from: h */
    public final Map<Integer, InterfaceC8442a2> f23373h = new HashMap();

    /* JADX INFO: renamed from: i */
    public final Map<C5526k0, C4815o> f23374i = new HashMap();

    public C6081h(InterfaceC8576z1 interfaceC8576z1, Collection<C4842x> collection, Collection<C5526k0> collection2, Collection<Size> collection3, InterfaceC7845r1.a aVar) {
        m26597c(collection2);
        this.f23368c = interfaceC8576z1;
        this.f23369d = new HashSet(collection);
        this.f23371f = new HashSet(collection2);
        this.f23370e = new HashSet(collection3);
        this.f23372g = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static void m26597c(Collection<C5526k0> collection) {
        for (C5526k0 c5526k0 : collection) {
            if (!c5526k0.m25247e()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + c5526k0);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC8442a2 m26598g(int i10) {
        if (this.f23373h.containsKey(Integer.valueOf(i10))) {
            return this.f23373h.get(Integer.valueOf(i10));
        }
        InterfaceC8442a2 interfaceC8442a2Mo26584b = this.f23368c.mo26584b(i10);
        C4842x.b bVarM26602e = m26602e(i10);
        if (bVarM26602e != null && !m26604h(interfaceC8442a2Mo26584b)) {
            interfaceC8442a2Mo26584b = m26600j(interfaceC8442a2Mo26584b, m26601d(bVarM26602e));
        }
        this.f23373h.put(Integer.valueOf(i10), interfaceC8442a2Mo26584b);
        return interfaceC8442a2Mo26584b;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m26599i(InterfaceC8442a2 interfaceC8442a2, C5526k0 c5526k0) {
        if (interfaceC8442a2 == null) {
            return false;
        }
        Iterator<InterfaceC8442a2.c> it = interfaceC8442a2.mo26570b().iterator();
        while (it.hasNext()) {
            if (C8580b.m35288f(it.next(), c5526k0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC8442a2 m26600j(InterfaceC8442a2 interfaceC8442a2, InterfaceC8442a2 interfaceC8442a3) {
        if (interfaceC8442a2 == null && interfaceC8442a3 == null) {
            return null;
        }
        int iMo26569a = interfaceC8442a2 != null ? interfaceC8442a2.mo26569a() : interfaceC8442a3.mo26569a();
        int iMo26571e = interfaceC8442a2 != null ? interfaceC8442a2.mo26571e() : interfaceC8442a3.mo26571e();
        List<InterfaceC8442a2.a> listMo26572f = interfaceC8442a2 != null ? interfaceC8442a2.mo26572f() : interfaceC8442a3.mo26572f();
        ArrayList arrayList = new ArrayList();
        if (interfaceC8442a2 != null) {
            arrayList.addAll(interfaceC8442a2.mo26570b());
        }
        if (interfaceC8442a3 != null) {
            arrayList.addAll(interfaceC8442a3.mo26570b());
        }
        return InterfaceC8442a2.b.m34700h(iMo26569a, iMo26571e, listMo26572f, arrayList);
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return m26598g(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        return m26598g(i10);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC8442a2 m26601d(C4842x.b bVar) {
        AbstractC6082i abstractC6082iM22736c;
        C12778g.m48581a(this.f23369d.contains(bVar));
        InterfaceC8442a2 interfaceC8442a2Mo26584b = this.f23368c.mo26584b(bVar.m22994e(1));
        for (Size size : bVar.mo22724f()) {
            if (this.f23370e.contains(size)) {
                TreeMap treeMap = new TreeMap(new C9823e());
                ArrayList arrayList = new ArrayList();
                for (C5526k0 c5526k0 : this.f23371f) {
                    if (!m26599i(interfaceC8442a2Mo26584b, c5526k0) && (abstractC6082iM22736c = m26603f(c5526k0).m22736c(size)) != null) {
                        InterfaceC8442a2.c cVarMo26574k = abstractC6082iM22736c.mo26574k();
                        InterfaceC7845r1 interfaceC7845r1Mo32300a = this.f23372g.mo32300a(cVarMo26574k.mo34709i());
                        if (interfaceC7845r1Mo32300a != null && interfaceC7845r1Mo32300a.m32299e(size.getWidth(), size.getHeight())) {
                            treeMap.put(cVarMo26574k.m34711k(), abstractC6082iM22736c);
                            arrayList.add(C8581c.m35291a(cVarMo26574k, size, interfaceC7845r1Mo32300a.mo32293g()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    InterfaceC8442a2 interfaceC8442a2 = (InterfaceC8442a2) C12393d.m47849a(size, treeMap);
                    Objects.requireNonNull(interfaceC8442a2);
                    InterfaceC8442a2 interfaceC8442a3 = interfaceC8442a2;
                    return InterfaceC8442a2.b.m34700h(interfaceC8442a3.mo26569a(), interfaceC8442a3.mo26571e(), interfaceC8442a3.mo26572f(), arrayList);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final C4842x.b m26602e(int i10) {
        Iterator<C4842x> it = this.f23369d.iterator();
        while (it.hasNext()) {
            C4842x.b bVar = (C4842x.b) it.next();
            if (bVar.m22994e(1) == i10) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final C4815o m26603f(C5526k0 c5526k0) {
        if (this.f23374i.containsKey(c5526k0)) {
            C4815o c4815o = this.f23374i.get(c5526k0);
            Objects.requireNonNull(c4815o);
            return c4815o;
        }
        C4815o c4815o2 = new C4815o(new C6078e(this.f23368c, c5526k0), 1);
        this.f23374i.put(c5526k0, c4815o2);
        return c4815o2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m26604h(InterfaceC8442a2 interfaceC8442a2) {
        if (interfaceC8442a2 == null) {
            return false;
        }
        Iterator<C5526k0> it = this.f23371f.iterator();
        while (it.hasNext()) {
            if (!m26599i(interfaceC8442a2, it.next())) {
                return false;
            }
        }
        return true;
    }
}
