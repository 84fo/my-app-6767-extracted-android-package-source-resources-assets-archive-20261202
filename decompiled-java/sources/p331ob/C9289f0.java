package p331ob;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: ob.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9289f0 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f35310a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9306g0 f35311b;

    public C9289f0(C9306g0 c9306g0) {
        Objects.requireNonNull(c9306g0);
        this.f35311b = c9306g0;
        this.f35310a = c9306g0.m37817E3().keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f35310a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35310a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
