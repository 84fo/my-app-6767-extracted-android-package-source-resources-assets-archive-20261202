package gb;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: gb.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5799e1 extends AbstractC5850s1 {

    /* JADX INFO: renamed from: a */
    public final int f22856a;

    /* JADX INFO: renamed from: b */
    public int f22857b;

    public AbstractC5799e1(int i10, int i11) {
        C5783a1.m25977b(i11, i10, "index");
        this.f22856a = i10;
        this.f22857b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo26002a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22857b < this.f22856a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22857b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22857b;
        this.f22857b = i10 + 1;
        return mo26002a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22857b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22857b - 1;
        this.f22857b = i10;
        return mo26002a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22857b - 1;
    }
}
