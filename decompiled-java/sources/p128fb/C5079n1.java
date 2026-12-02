package p128fb;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: fb.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5079n1 extends AbstractC5014c2 {

    /* JADX INFO: renamed from: b */
    public static final Object f20306b = new Object();

    /* JADX INFO: renamed from: a */
    public Object f20307a;

    public C5079n1(Object obj) {
        this.f20307a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20307a != f20306b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f20307a;
        Object obj2 = f20306b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f20307a = obj2;
        return obj;
    }
}
