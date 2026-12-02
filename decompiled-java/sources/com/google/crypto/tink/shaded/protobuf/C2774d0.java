package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2774d0 extends C2777e0 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC2819s0 f10901e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C2774d0> f10902a;

        /* JADX INFO: renamed from: a */
        public C2774d0 m13777a() {
            return this.f10902a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f10902a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C2774d0 value = this.f10902a.getValue();
            if (value == null) {
                return null;
            }
            return value.m13776f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC2819s0) {
                return this.f10902a.getValue().m13830d((InterfaceC2819s0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, C2774d0> entry) {
            this.f10902a = entry;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public Iterator<Map.Entry<K, Object>> f10903a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f10903a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f10903a.next();
            return next.getValue() instanceof C2774d0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10903a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f10903a.remove();
        }
    }

    public boolean equals(Object obj) {
        return m13776f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC2819s0 m13776f() {
        return m13829c(this.f10901e);
    }

    public int hashCode() {
        return m13776f().hashCode();
    }

    public String toString() {
        return m13776f().toString();
    }
}
