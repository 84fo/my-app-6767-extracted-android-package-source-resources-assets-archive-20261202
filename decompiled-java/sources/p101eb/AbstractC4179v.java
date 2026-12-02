package p101eb;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: eb.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4179v extends AbstractC4170m {

    /* JADX INFO: renamed from: a */
    public final int f17198a;

    /* JADX INFO: renamed from: b */
    public int f17199b;

    public AbstractC4179v(int i10, int i11) {
        C4176s.m20572c(i11, i10, "index");
        this.f17198a = i10;
        this.f17199b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo20551a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f17199b < this.f17198a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f17199b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f17199b;
        this.f17199b = i10 + 1;
        return mo20551a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f17199b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f17199b - 1;
        this.f17199b = i10;
        return mo20551a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f17199b - 1;
    }
}
