package p488ut;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p543wt.C12695b;
import p543wt.C12701h;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: ut.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C11911b<T> implements InterfaceC11910a<T> {

    /* JADX INFO: renamed from: a */
    public final Map<String, InterfaceC13406a<InterfaceC11910a.a<?>>> f43648a;

    /* JADX INFO: renamed from: ut.b$a */
    public static final class a extends RuntimeException {
        public a(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    public C11911b(Map<Class<?>, InterfaceC13406a<InterfaceC11910a.a<?>>> map, Map<String, InterfaceC13406a<InterfaceC11910a.a<?>>> map2) {
        this.f43648a = m46082d(map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static <C, V> Map<String, InterfaceC13406a<InterfaceC11910a.a<?>>> m46082d(Map<Class<? extends C>, V> map, Map<String, V> map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapM48397c = C12695b.m48397c(map.size() + map2.size());
        linkedHashMapM48397c.putAll(map2);
        for (Map.Entry<Class<? extends C>, V> entry : map.entrySet()) {
            linkedHashMapM48397c.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapM48397c);
    }

    @Override // p488ut.InterfaceC11910a
    /* JADX INFO: renamed from: a */
    public void mo16866a(T t8) {
        if (!m46084c(t8)) {
            throw new IllegalArgumentException(m46083b(t8));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m46083b(T t8) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t8.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.f43648a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", t8.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t8.getClass().getCanonicalName(), arrayList);
    }

    /* JADX INFO: renamed from: c */
    public boolean m46084c(T t8) {
        InterfaceC13406a<InterfaceC11910a.a<?>> interfaceC13406a = this.f43648a.get(t8.getClass().getName());
        if (interfaceC13406a == null) {
            return false;
        }
        InterfaceC11910a.a<?> aVar = interfaceC13406a.get();
        try {
            ((InterfaceC11910a) C12701h.m48414d(aVar.mo16864a(t8), "%s.create(I) should not return null.", aVar.getClass())).mo16866a(t8);
            return true;
        } catch (ClassCastException e10) {
            throw new a(String.format("%s does not implement AndroidInjector.Factory<%s>", aVar.getClass().getCanonicalName(), t8.getClass().getCanonicalName()), e10);
        }
    }
}
