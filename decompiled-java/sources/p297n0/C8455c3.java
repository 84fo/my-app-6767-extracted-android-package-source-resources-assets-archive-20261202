package p297n0;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: n0.c3 */
/* JADX INFO: loaded from: classes.dex */
public class C8455c3 implements InterfaceC8516n1 {

    /* JADX INFO: renamed from: Q */
    public static final Comparator<InterfaceC8516n1.a<?>> f32346Q;

    /* JADX INFO: renamed from: R */
    public static final C8455c3 f32347R;

    /* JADX INFO: renamed from: P */
    public final TreeMap<InterfaceC8516n1.a<?>, Map<InterfaceC8516n1.c, Object>> f32348P;

    static {
        Comparator<InterfaceC8516n1.a<?>> comparator = new Comparator() { // from class: n0.b3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((InterfaceC8516n1.a) obj).mo34930c().compareTo(((InterfaceC8516n1.a) obj2).mo34930c());
            }
        };
        f32346Q = comparator;
        f32347R = new C8455c3(new TreeMap(comparator));
    }

    public C8455c3(TreeMap<InterfaceC8516n1.a<?>, Map<InterfaceC8516n1.c, Object>> treeMap) {
        this.f32348P = treeMap;
    }

    /* JADX INFO: renamed from: i0 */
    public static C8455c3 m34735i0() {
        return f32347R;
    }

    /* JADX INFO: renamed from: j0 */
    public static C8455c3 m34736j0(InterfaceC8516n1 interfaceC8516n1) {
        if (C8455c3.class.equals(interfaceC8516n1.getClass())) {
            return (C8455c3) interfaceC8516n1;
        }
        TreeMap treeMap = new TreeMap(f32346Q);
        for (InterfaceC8516n1.a<?> aVar : interfaceC8516n1.mo34738b()) {
            Set<InterfaceC8516n1.c> setMo34742f = interfaceC8516n1.mo34742f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (InterfaceC8516n1.c cVar : setMo34742f) {
                arrayMap.put(cVar, interfaceC8516n1.mo34739c(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new C8455c3(treeMap);
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: a */
    public boolean mo34737a(InterfaceC8516n1.a<?> aVar) {
        return this.f32348P.containsKey(aVar);
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: b */
    public Set<InterfaceC8516n1.a<?>> mo34738b() {
        return Collections.unmodifiableSet(this.f32348P.keySet());
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: c */
    public <ValueT> ValueT mo34739c(InterfaceC8516n1.a<ValueT> aVar, InterfaceC8516n1.c cVar) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: d */
    public void mo34740d(String str, InterfaceC8516n1.b bVar) {
        for (Map.Entry<InterfaceC8516n1.a<?>, Map<InterfaceC8516n1.c, Object>> entry : this.f32348P.tailMap(InterfaceC8516n1.a.m35005a(str, Void.class)).entrySet()) {
            if (!entry.getKey().mo34930c().startsWith(str) || !bVar.mo22612a(entry.getKey())) {
                return;
            }
        }
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: e */
    public <ValueT> ValueT mo34741e(InterfaceC8516n1.a<ValueT> aVar) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        if (map != null) {
            return (ValueT) map.get((InterfaceC8516n1.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: f */
    public Set<InterfaceC8516n1.c> mo34742f(InterfaceC8516n1.a<?> aVar) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: g */
    public InterfaceC8516n1.c mo34743g(InterfaceC8516n1.a<?> aVar) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        if (map != null) {
            return (InterfaceC8516n1.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // p297n0.InterfaceC8516n1
    /* JADX INFO: renamed from: h */
    public <ValueT> ValueT mo34744h(InterfaceC8516n1.a<ValueT> aVar, ValueT valuet) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        return map == null ? valuet : (ValueT) map.get((InterfaceC8516n1.c) Collections.min(map.keySet()));
    }
}
