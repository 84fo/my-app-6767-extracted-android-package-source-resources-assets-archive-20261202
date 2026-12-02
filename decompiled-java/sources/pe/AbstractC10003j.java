package pe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ke.AbstractC7144r;
import ke.C7117d0;

/* JADX INFO: renamed from: pe.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10003j<V, C> extends AbstractC9998g<V, C> {

    /* JADX INFO: renamed from: p */
    public List<b<V>> f37700p;

    /* JADX INFO: renamed from: pe.j$a */
    public static final class a<V> extends AbstractC10003j<V, List<V>> {
        public a(AbstractC7144r<? extends InterfaceFutureC10017x<? extends V>> abstractC7144r, boolean z10) {
            super(abstractC7144r, z10);
            m40029W();
        }

        @Override // pe.AbstractC10003j
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public List<V> mo40049a0(List<b<V>> list) {
            ArrayList arrayListM29658h = C7117d0.m29658h(list.size());
            Iterator<b<V>> it = list.iterator();
            while (it.hasNext()) {
                b<V> next = it.next();
                arrayListM29658h.add(next != null ? next.f37701a : null);
            }
            return Collections.unmodifiableList(arrayListM29658h);
        }
    }

    /* JADX INFO: renamed from: pe.j$b */
    public static final class b<V> {

        /* JADX INFO: renamed from: a */
        public V f37701a;

        public b(V v8) {
            this.f37701a = v8;
        }
    }

    public AbstractC10003j(AbstractC7144r<? extends InterfaceFutureC10017x<? extends V>> abstractC7144r, boolean z10) {
        super(abstractC7144r, z10, true);
        List<b<V>> listM29658h = abstractC7144r.isEmpty() ? Collections.EMPTY_LIST : C7117d0.m29658h(abstractC7144r.size());
        for (int i10 = 0; i10 < abstractC7144r.size(); i10++) {
            listM29658h.add(null);
        }
        this.f37700p = listM29658h;
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: R */
    public final void mo40024R(int i10, V v8) {
        List<b<V>> list = this.f37700p;
        if (list != null) {
            list.set(i10, new b<>(v8));
        }
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: U */
    public final void mo40027U() {
        List<b<V>> list = this.f37700p;
        if (list != null) {
            mo39975D(mo40049a0(list));
        }
    }

    @Override // pe.AbstractC9998g
    /* JADX INFO: renamed from: Z */
    public void mo40031Z(AbstractC9998g.a aVar) {
        super.mo40031Z(aVar);
        this.f37700p = null;
    }

    /* JADX INFO: renamed from: a0 */
    public abstract C mo40049a0(List<b<V>> list);
}
