package ke;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: ke.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7116d<K, V> implements InterfaceC7123g0<K, V> {
    @Override // ke.InterfaceC7123g0
    /* JADX INFO: renamed from: a */
    public abstract Map<K, Collection<V>> mo29649a();

    /* JADX INFO: renamed from: b */
    public boolean mo29650b(Object obj, Object obj2) {
        Collection<V> collection = mo29649a().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean equals(Object obj) {
        return C7125h0.m29671a(this, obj);
    }

    public int hashCode() {
        return mo29649a().hashCode();
    }

    public String toString() {
        return mo29649a().toString();
    }
}
