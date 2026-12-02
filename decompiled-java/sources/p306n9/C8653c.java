package p306n9;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p329o9.C9177s;

/* JADX INFO: renamed from: n9.c */
/* JADX INFO: loaded from: classes.dex */
public class C8653c<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC8652b f33090a;

    /* JADX INFO: renamed from: b */
    public int f33091b = -1;

    public C8653c(@NonNull InterfaceC8652b interfaceC8652b) {
        this.f33090a = (InterfaceC8652b) C9177s.m37507l(interfaceC8652b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33091b < this.f33090a.getCount() + (-1);
    }

    @Override // java.util.Iterator
    @NonNull
    public Object next() {
        if (hasNext()) {
            InterfaceC8652b interfaceC8652b = this.f33090a;
            int i10 = this.f33091b + 1;
            this.f33091b = i10;
            return interfaceC8652b.get(i10);
        }
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.f33091b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
