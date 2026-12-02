package ge;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ge.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5903o extends AbstractC5921x {

    /* JADX INFO: renamed from: a */
    public final int f22984a;

    /* JADX INFO: renamed from: b */
    public int f22985b;

    public AbstractC5903o(int i10, int i11) {
        C5899m.m26121b(i11, i10, "index");
        this.f22984a = i10;
        this.f22985b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo26129a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22985b < this.f22984a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22985b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22985b;
        this.f22985b = i10 + 1;
        return mo26129a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22985b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22985b - 1;
        this.f22985b = i10;
        return mo26129a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22985b - 1;
    }
}
