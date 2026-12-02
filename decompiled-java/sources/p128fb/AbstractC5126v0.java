package p128fb;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: fb.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5126v0 extends AbstractC5020d2 {

    /* JADX INFO: renamed from: a */
    public final int f20429a;

    /* JADX INFO: renamed from: b */
    public int f20430b;

    public AbstractC5126v0(int i10, int i11) {
        C5078n0.m23997b(i11, i10, "index");
        this.f20429a = i10;
        this.f20430b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo23867a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f20430b < this.f20429a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20430b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f20430b;
        this.f20430b = i10 + 1;
        return mo23867a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20430b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f20430b - 1;
        this.f20430b = i10;
        return mo23867a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20430b - 1;
    }
}
