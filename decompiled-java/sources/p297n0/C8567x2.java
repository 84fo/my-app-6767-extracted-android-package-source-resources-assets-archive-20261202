package p297n0;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: n0.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8567x2 extends C8455c3 implements InterfaceC8562w2 {

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.c f32767S = InterfaceC8516n1.c.OPTIONAL;

    public C8567x2(TreeMap<InterfaceC8516n1.a<?>, Map<InterfaceC8516n1.c, Object>> treeMap) {
        super(treeMap);
    }

    /* JADX INFO: renamed from: k0 */
    public static C8567x2 m35219k0() {
        return new C8567x2(new TreeMap(C8455c3.f32346Q));
    }

    /* JADX INFO: renamed from: l0 */
    public static C8567x2 m35220l0(InterfaceC8516n1 interfaceC8516n1) {
        TreeMap treeMap = new TreeMap(C8455c3.f32346Q);
        for (InterfaceC8516n1.a<?> aVar : interfaceC8516n1.mo34738b()) {
            Set<InterfaceC8516n1.c> setMo34742f = interfaceC8516n1.mo34742f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (InterfaceC8516n1.c cVar : setMo34742f) {
                arrayMap.put(cVar, interfaceC8516n1.mo34739c(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new C8567x2(treeMap);
    }

    @Override // p297n0.InterfaceC8562w2
    /* JADX INFO: renamed from: D */
    public <ValueT> void mo35186D(InterfaceC8516n1.a<ValueT> aVar, InterfaceC8516n1.c cVar, ValueT valuet) {
        Map<InterfaceC8516n1.c, Object> map = this.f32348P.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f32348P.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        InterfaceC8516n1.c cVar2 = (InterfaceC8516n1.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !InterfaceC8516n1.m35004y(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.mo34930c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }

    @Override // p297n0.InterfaceC8562w2
    /* JADX INFO: renamed from: G */
    public <ValueT> void mo35187G(InterfaceC8516n1.a<ValueT> aVar, ValueT valuet) {
        mo35186D(aVar, f32767S, valuet);
    }

    /* JADX INFO: renamed from: m0 */
    public <ValueT> ValueT m35221m0(InterfaceC8516n1.a<ValueT> aVar) {
        return (ValueT) this.f32348P.remove(aVar);
    }
}
