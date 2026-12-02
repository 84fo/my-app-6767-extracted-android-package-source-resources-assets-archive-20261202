package p543wt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: wt.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C12703j<T> implements InterfaceC12697d<Set<T>> {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC12697d<Set<Object>> f46251c = C12698e.m48403a(Collections.EMPTY_SET);

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC12702i<T>> f46252a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC12702i<Collection<T>>> f46253b;

    /* JADX INFO: renamed from: wt.j$b */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12702i<T>> f46254a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC12702i<Collection<T>>> f46255b;

        /* JADX INFO: renamed from: a */
        public b<T> m48418a(InterfaceC12702i<? extends Collection<? extends T>> interfaceC12702i) {
            this.f46255b.add(interfaceC12702i);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b<T> m48419b(InterfaceC12702i<? extends T> interfaceC12702i) {
            this.f46254a.add(interfaceC12702i);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C12703j<T> m48420c() {
            return new C12703j<>(this.f46254a, this.f46255b);
        }

        public b(int i10, int i11) {
            this.f46254a = C12695b.m48398d(i10);
            this.f46255b = C12695b.m48398d(i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> b<T> m48416a(int i10, int i11) {
        return new b<>(i10, i11);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        int size = this.f46252a.size();
        ArrayList arrayList = new ArrayList(this.f46253b.size());
        int size2 = this.f46253b.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection<T> collection = this.f46253b.get(i10).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetM48396b = C12695b.m48396b(size);
        int size3 = this.f46252a.size();
        for (int i11 = 0; i11 < size3; i11++) {
            hashSetM48396b.add(C12701h.m48412b(this.f46252a.get(i11).get()));
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            Iterator it = ((Collection) arrayList.get(i12)).iterator();
            while (it.hasNext()) {
                hashSetM48396b.add(C12701h.m48412b(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetM48396b);
    }

    public C12703j(List<InterfaceC12702i<T>> list, List<InterfaceC12702i<Collection<T>>> list2) {
        this.f46252a = list;
        this.f46253b = list2;
    }
}
