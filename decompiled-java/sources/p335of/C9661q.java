package p335of;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: of.q */
/* JADX INFO: loaded from: classes2.dex */
public class C9661q {

    /* JADX INFO: renamed from: of.q$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C9643c<?> f36318a;

        /* JADX INFO: renamed from: b */
        public final Set<b> f36319b = new HashSet();

        /* JADX INFO: renamed from: c */
        public final Set<b> f36320c = new HashSet();

        public b(C9643c<?> c9643c) {
            this.f36318a = c9643c;
        }

        /* JADX INFO: renamed from: a */
        public void m38685a(b bVar) {
            this.f36319b.add(bVar);
        }

        /* JADX INFO: renamed from: b */
        public void m38686b(b bVar) {
            this.f36320c.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public C9643c<?> m38687c() {
            return this.f36318a;
        }

        /* JADX INFO: renamed from: d */
        public Set<b> m38688d() {
            return this.f36319b;
        }

        /* JADX INFO: renamed from: e */
        public boolean m38689e() {
            return this.f36319b.isEmpty();
        }

        /* JADX INFO: renamed from: f */
        public boolean m38690f() {
            return this.f36320c.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        public void m38691g(b bVar) {
            this.f36320c.remove(bVar);
        }
    }

    /* JADX INFO: renamed from: of.q$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final C9648e0<?> f36321a;

        /* JADX INFO: renamed from: b */
        public final boolean f36322b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f36321a.equals(this.f36321a) && cVar.f36322b == this.f36322b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f36321a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f36322b).hashCode();
        }

        public c(C9648e0<?> c9648e0, boolean z10) {
            this.f36321a = c9648e0;
            this.f36322b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38682a(List<C9643c<?>> list) {
        Set<b> setM38684c = m38684c(list);
        Set<b> setM38683b = m38683b(setM38684c);
        int i10 = 0;
        while (!setM38683b.isEmpty()) {
            b next = setM38683b.iterator().next();
            setM38683b.remove(next);
            i10++;
            for (b bVar : next.m38688d()) {
                bVar.m38691g(next);
                if (bVar.m38690f()) {
                    setM38683b.add(bVar);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setM38684c) {
            if (!bVar2.m38690f() && !bVar2.m38689e()) {
                arrayList.add(bVar2.m38687c());
            }
        }
        throw new C9663s(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static Set<b> m38683b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.m38690f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public static Set<b> m38684c(List<C9643c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<C9643c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (C9662r c9662r : bVar.m38687c().m38619g()) {
                            if (c9662r.m38703d() && (set = (Set) map.get(new c(c9662r.m38701b(), c9662r.m38705f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.m38685a(bVar2);
                                    bVar2.m38686b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C9643c<?> next = it.next();
            b bVar3 = new b(next);
            for (C9648e0<? super Object> c9648e0 : next.m38622j()) {
                c cVar = new c(c9648e0, !next.m38626p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f36322b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", c9648e0));
                }
                set2.add(bVar3);
            }
        }
    }
}
