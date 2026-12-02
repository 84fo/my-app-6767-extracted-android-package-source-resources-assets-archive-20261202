package ke;

import java.util.Objects;
import je.C6866n;

/* JADX INFO: renamed from: ke.p0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7141p0<E> extends AbstractC7148t<E> {

    /* JADX INFO: renamed from: e */
    public static final AbstractC7148t<Object> f27922e = new C7141p0(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f27923c;

    /* JADX INFO: renamed from: d */
    public final transient int f27924d;

    public C7141p0(Object[] objArr, int i10) {
        this.f27923c = objArr;
        this.f27924d = i10;
    }

    @Override // ke.AbstractC7148t, ke.AbstractC7144r
    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        System.arraycopy(this.f27923c, 0, objArr, i10, this.f27924d);
        return i10 + this.f27924d;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: c */
    public Object[] mo29793c() {
        return this.f27923c;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: d */
    public int mo29794d() {
        return this.f27924d;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: e */
    public int mo29795e() {
        return 0;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: f */
    public boolean mo29796f() {
        return false;
    }

    @Override // java.util.List
    public E get(int i10) {
        C6866n.m28864j(i10, this.f27924d);
        E e10 = (E) this.f27923c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f27924d;
    }
}
