package p297n0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144g0.C5547p1;
import p144g0.C5555r1;
import p144g0.C5577x;
import p372q0.C10212c;
import p404r0.C10577n;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.d1 */
/* JADX INFO: loaded from: classes.dex */
public class C8459d1 implements InterfaceC8507l2 {

    /* JADX INFO: renamed from: a */
    public final Object f32357a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<String, InterfaceC8525p0> f32358b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final Set<InterfaceC8525p0> f32359c = new HashSet();

    /* JADX INFO: renamed from: d */
    public InterfaceFutureC10017x<Void> f32360d;

    /* JADX INFO: renamed from: e */
    public C13018c.a<Void> f32361e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8515n0 f32362f;

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m34750i(C8459d1 c8459d1, InterfaceC8525p0 interfaceC8525p0) {
        synchronized (c8459d1.f32357a) {
            try {
                c8459d1.f32359c.remove(interfaceC8525p0);
                if (c8459d1.f32359c.isEmpty()) {
                    C12778g.m48587g(c8459d1.f32361e);
                    c8459d1.f32361e.m49680c(null);
                    c8459d1.f32361e = null;
                    c8459d1.f32360d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m34751j(C8459d1 c8459d1, C13018c.a aVar) {
        synchronized (c8459d1.f32357a) {
            c8459d1.f32361e = aVar;
        }
        return "CameraRepository-deinit";
    }

    @Override // p297n0.InterfaceC8507l2
    /* JADX INFO: renamed from: f */
    public void mo20256f(List<String> list) throws C8489i1 {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f32357a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f32358b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f32362f.mo34997b(str));
            }
            synchronized (this.f32357a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f32358b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.f32358b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str2 : list) {
                        if (this.f32358b.containsKey(str2)) {
                            linkedHashMap.put(str2, this.f32358b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (InterfaceC8525p0) map.get(str2));
                        }
                    }
                    this.f32358b.clear();
                    this.f32358b.putAll(linkedHashMap);
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        InterfaceC8525p0 interfaceC8525p0 = (InterfaceC8525p0) obj;
                        if (interfaceC8525p0 != null) {
                            interfaceC8525p0.mo35081p();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (C5577x e10) {
            throw new C8489i1("Failed to create CameraInternal", e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public InterfaceFutureC10017x<Void> m34752k() {
        synchronized (this.f32357a) {
            try {
                if (this.f32358b.isEmpty()) {
                    InterfaceFutureC10017x<Void> interfaceFutureC10017xM41845p = this.f32360d;
                    if (interfaceFutureC10017xM41845p == null) {
                        interfaceFutureC10017xM41845p = C10577n.m41845p(null);
                    }
                    return interfaceFutureC10017xM41845p;
                }
                InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a = this.f32360d;
                if (interfaceFutureC10017xM49677a == null) {
                    interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: n0.b1
                        @Override // p579y1.C13018c.c
                        /* JADX INFO: renamed from: a */
                        public final Object mo18588a(C13018c.a aVar) {
                            return C8459d1.m34751j(this.f32330a, aVar);
                        }
                    });
                    this.f32360d = interfaceFutureC10017xM49677a;
                }
                this.f32359c.addAll(this.f32358b.values());
                for (final InterfaceC8525p0 interfaceC8525p0 : this.f32358b.values()) {
                    interfaceC8525p0.mo6144a().mo39979a(new Runnable() { // from class: n0.c1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8459d1.m34750i(this.f32343a, interfaceC8525p0);
                        }
                    }, C10212c.m40915b());
                }
                this.f32358b.clear();
                return interfaceFutureC10017xM49677a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC8525p0 m34753l(String str) {
        InterfaceC8525p0 interfaceC8525p0;
        synchronized (this.f32357a) {
            try {
                interfaceC8525p0 = this.f32358b.get(str);
                if (interfaceC8525p0 == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC8525p0;
    }

    /* JADX INFO: renamed from: m */
    public LinkedHashSet<InterfaceC8525p0> m34754m() {
        LinkedHashSet<InterfaceC8525p0> linkedHashSet;
        synchronized (this.f32357a) {
            linkedHashSet = new LinkedHashSet<>(this.f32358b.values());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: n */
    public void m34755n(InterfaceC8515n0 interfaceC8515n0) {
        this.f32362f = interfaceC8515n0;
        synchronized (this.f32357a) {
            try {
                for (String str : interfaceC8515n0.mo34999d()) {
                    C5555r1.m25289a("CameraRepository", "Added camera: " + str);
                    InterfaceC8525p0 interfaceC8525p0Put = this.f32358b.put(str, interfaceC8515n0.mo34997b(str));
                    if (interfaceC8525p0Put != null) {
                        interfaceC8525p0Put.mo6144a();
                    }
                }
            } catch (C5577x e10) {
                throw new C5547p1(e10);
            }
        }
    }
}
