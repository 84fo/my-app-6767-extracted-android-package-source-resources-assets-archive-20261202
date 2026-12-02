package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C0599c0 extends C0602d0 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC0644r0 f2520e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C0599c0> f2521a;

        /* JADX INFO: renamed from: a */
        public C0599c0 m2601a() {
            return this.f2521a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f2521a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C0599c0 value = this.f2521a.getValue();
            if (value == null) {
                return null;
            }
            return value.m2600f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC0644r0) {
                return this.f2521a.getValue().m2613d((InterfaceC0644r0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, C0599c0> entry) {
            this.f2521a = entry;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public Iterator<Map.Entry<K, Object>> f2522a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f2522a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f2522a.next();
            return next.getValue() instanceof C0599c0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2522a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f2522a.remove();
        }
    }

    public boolean equals(Object obj) {
        return m2600f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC0644r0 m2600f() {
        return m2612c(this.f2520e);
    }

    public int hashCode() {
        return m2600f().hashCode();
    }

    public String toString() {
        return m2600f().toString();
    }
}
