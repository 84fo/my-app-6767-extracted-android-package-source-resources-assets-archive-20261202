package ke;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import je.C6862j;
import je.C6866n;

/* JADX INFO: renamed from: ke.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7113b0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ke.b0$a */
    public class a<T> extends AbstractC7159y0<T> {

        /* JADX INFO: renamed from: a */
        public boolean f27870a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f27871b;

        public a(Object obj) {
            this.f27871b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f27870a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f27870a) {
                throw new NoSuchElementException();
            }
            this.f27870a = true;
            return (T) this.f27871b;
        }
    }

    /* JADX INFO: renamed from: ke.b0$b */
    public static final class b<T> extends AbstractC7110a<T> {

        /* JADX INFO: renamed from: e */
        public static final AbstractC7161z0<Object> f27872e = new b(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: c */
        public final T[] f27873c;

        /* JADX INFO: renamed from: d */
        public final int f27874d;

        public b(T[] tArr, int i10, int i11, int i12) {
            super(i11, i12);
            this.f27873c = tArr;
            this.f27874d = i10;
        }

        @Override // ke.AbstractC7110a
        /* JADX INFO: renamed from: a */
        public T mo29634a(int i10) {
            return this.f27873c[this.f27874d + i10];
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m29642a(Collection<T> collection, Iterator<? extends T> it) {
        C6866n.m28866l(collection);
        C6866n.m28866l(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29643b(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C6862j.m28848a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: c */
    public static <T> AbstractC7159y0<T> m29644c() {
        return m29645d();
    }

    /* JADX INFO: renamed from: d */
    public static <T> AbstractC7161z0<T> m29645d() {
        return (AbstractC7161z0<T>) b.f27872e;
    }

    /* JADX INFO: renamed from: e */
    public static <T> AbstractC7159y0<T> m29646e(T t8) {
        return new a(t8);
    }

    /* JADX INFO: renamed from: f */
    public static String m29647f(Iterator<?> it) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }
}
