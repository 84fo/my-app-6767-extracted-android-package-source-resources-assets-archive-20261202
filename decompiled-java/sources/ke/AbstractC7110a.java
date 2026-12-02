package ke;

import java.util.NoSuchElementException;
import je.C6866n;

/* JADX INFO: renamed from: ke.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7110a<E> extends AbstractC7161z0<E> {

    /* JADX INFO: renamed from: a */
    public final int f27860a;

    /* JADX INFO: renamed from: b */
    public int f27861b;

    public AbstractC7110a(int i10, int i11) {
        C6866n.m28869o(i11, i10);
        this.f27860a = i10;
        this.f27861b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract E mo29634a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f27861b < this.f27860a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f27861b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27861b;
        this.f27861b = i10 + 1;
        return mo29634a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f27861b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27861b - 1;
        this.f27861b = i10;
        return mo29634a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f27861b - 1;
    }
}
