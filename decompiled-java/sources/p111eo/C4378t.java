package p111eo;

import java.util.Iterator;

/* JADX INFO: renamed from: eo.t */
/* JADX INFO: loaded from: classes3.dex */
public class C4378t {

    /* JADX INFO: renamed from: eo.t$a */
    public static class a implements Iterable<AbstractC4377s> {

        /* JADX INFO: renamed from: a */
        public final AbstractC4377s f17859a;

        /* JADX INFO: renamed from: b */
        public final AbstractC4377s f17860b;

        @Override // java.lang.Iterable
        public Iterator<AbstractC4377s> iterator() {
            return new b(this.f17859a, this.f17860b);
        }

        public a(AbstractC4377s abstractC4377s, AbstractC4377s abstractC4377s2) {
            this.f17859a = abstractC4377s;
            this.f17860b = abstractC4377s2;
        }
    }

    /* JADX INFO: renamed from: eo.t$b */
    public static class b implements Iterator<AbstractC4377s> {

        /* JADX INFO: renamed from: a */
        public AbstractC4377s f17861a;

        /* JADX INFO: renamed from: b */
        public final AbstractC4377s f17862b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC4377s next() {
            AbstractC4377s abstractC4377s = this.f17861a;
            this.f17861a = abstractC4377s.m21350f();
            return abstractC4377s;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            AbstractC4377s abstractC4377s = this.f17861a;
            return (abstractC4377s == null || abstractC4377s == this.f17862b) ? false : true;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        public b(AbstractC4377s abstractC4377s, AbstractC4377s abstractC4377s2) {
            this.f17861a = abstractC4377s;
            this.f17862b = abstractC4377s2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Iterable<AbstractC4377s> m21356a(AbstractC4377s abstractC4377s, AbstractC4377s abstractC4377s2) {
        return new a(abstractC4377s.m21350f(), abstractC4377s2);
    }
}
