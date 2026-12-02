package p128fb;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: fb.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5031f1 implements Map, Serializable {

    /* JADX INFO: renamed from: b */
    public static final Map.Entry[] f20250b = new Map.Entry[0];

    /* JADX INFO: renamed from: a */
    public transient AbstractC5043h1 f20251a;

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5149z0 mo23909a();

    /* JADX INFO: renamed from: b */
    public abstract AbstractC5043h1 mo23910b();

    /* JADX INFO: renamed from: c */
    public final AbstractC5043h1 m23911c() {
        AbstractC5043h1 abstractC5043h1 = this.f20251a;
        if (abstractC5043h1 != null) {
            return abstractC5043h1;
        }
        AbstractC5043h1 abstractC5043h1Mo23910b = mo23910b();
        this.f20251a = abstractC5043h1Mo23910b;
        return abstractC5043h1Mo23910b;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return mo23909a().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return C5145y1.m24044a(m23911c());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
