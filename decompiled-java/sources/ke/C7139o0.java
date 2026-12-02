package ke;

import java.util.Map;

/* JADX INFO: renamed from: ke.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7139o0<K, V> extends AbstractC7142q<K, V> {

    /* JADX INFO: renamed from: j */
    public static final C7139o0<Object, Object> f27916j = new C7139o0<>();

    /* JADX INFO: renamed from: e */
    public final transient Object f27917e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f27918f;

    /* JADX INFO: renamed from: g */
    public final transient int f27919g;

    /* JADX INFO: renamed from: h */
    public final transient int f27920h;

    /* JADX INFO: renamed from: i */
    public final transient C7139o0<V, K> f27921i;

    /* JADX WARN: Multi-variable type inference failed */
    public C7139o0() {
        this.f27917e = null;
        this.f27918f = new Object[0];
        this.f27919g = 0;
        this.f27920h = 0;
        this.f27921i = this;
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: d */
    public AbstractC7154w<Map.Entry<K, V>> mo29786d() {
        return new C7143q0.a(this, this.f27918f, this.f27919g, this.f27920h);
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: e */
    public AbstractC7154w<K> mo29787e() {
        return new C7143q0.b(this, new C7143q0.c(this.f27918f, this.f27919g, this.f27920h));
    }

    @Override // ke.AbstractC7150u, java.util.Map
    public V get(Object obj) {
        V v8 = (V) C7143q0.m29818u(this.f27917e, this.f27918f, this.f27920h, this.f27919g, obj);
        if (v8 == null) {
            return null;
        }
        return v8;
    }

    @Override // ke.AbstractC7142q
    /* JADX INFO: renamed from: r */
    public AbstractC7142q<V, K> mo29788r() {
        return this.f27921i;
    }

    @Override // java.util.Map
    public int size() {
        return this.f27920h;
    }

    public C7139o0(Object[] objArr, int i10) {
        this.f27918f = objArr;
        this.f27920h = i10;
        this.f27919g = 0;
        int iM29897h = i10 >= 2 ? AbstractC7154w.m29897h(i10) : 0;
        this.f27917e = C7143q0.m29817t(objArr, i10, iM29897h, 0);
        this.f27921i = new C7139o0<>(C7143q0.m29817t(objArr, i10, iM29897h, 1), objArr, i10, this);
    }

    public C7139o0(Object obj, Object[] objArr, int i10, C7139o0<V, K> c7139o0) {
        this.f27917e = obj;
        this.f27918f = objArr;
        this.f27919g = 1;
        this.f27920h = i10;
        this.f27921i = c7139o0;
    }
}
