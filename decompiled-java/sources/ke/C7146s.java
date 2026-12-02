package ke;

import java.io.Serializable;

/* JADX INFO: renamed from: ke.s */
/* JADX INFO: loaded from: classes2.dex */
public class C7146s<K, V> extends AbstractC7114c<K, V> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final K f27950a;

    /* JADX INFO: renamed from: b */
    public final V f27951b;

    public C7146s(K k10, V v8) {
        this.f27950a = k10;
        this.f27951b = v8;
    }

    @Override // ke.AbstractC7114c, java.util.Map.Entry
    public final K getKey() {
        return this.f27950a;
    }

    @Override // ke.AbstractC7114c, java.util.Map.Entry
    public final V getValue() {
        return this.f27951b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v8) {
        throw new UnsupportedOperationException();
    }
}
