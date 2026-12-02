package ke;

import je.C6866n;

/* JADX INFO: renamed from: ke.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7151u0<E> extends AbstractC7154w<E> {

    /* JADX INFO: renamed from: c */
    public final transient E f27977c;

    public C7151u0(E e10) {
        this.f27977c = (E) C6866n.m28866l(e10);
    }

    @Override // ke.AbstractC7154w, ke.AbstractC7144r
    /* JADX INFO: renamed from: a */
    public AbstractC7148t<E> mo29825a() {
        return AbstractC7148t.m29844A(this.f27977c);
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        objArr[i10] = this.f27977c;
        return i10 + 1;
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f27977c.equals(obj);
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: f */
    public boolean mo29796f() {
        return false;
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g */
    public AbstractC7159y0<E> iterator() {
        return C7113b0.m29646e(this.f27977c);
    }

    @Override // ke.AbstractC7154w, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f27977c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String string = this.f27977c.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2);
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
