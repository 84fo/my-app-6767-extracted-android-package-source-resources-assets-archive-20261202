package p111eo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: eo.z */
/* JADX INFO: loaded from: classes3.dex */
public class C4384z {

    /* JADX INFO: renamed from: a */
    public List<C4383y> f17869a;

    /* JADX INFO: renamed from: c */
    public static C4384z m21371c() {
        return new C4384z();
    }

    /* JADX INFO: renamed from: a */
    public void m21372a(List<C4383y> list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f17869a == null) {
            this.f17869a = new ArrayList();
        }
        if (this.f17869a.isEmpty()) {
            this.f17869a.addAll(list);
            return;
        }
        int size = this.f17869a.size() - 1;
        C4383y c4383y = this.f17869a.get(size);
        C4383y c4383y2 = list.get(0);
        if (c4383y.m21366b() + c4383y.m21367c() != c4383y2.m21366b()) {
            this.f17869a.addAll(list);
        } else {
            this.f17869a.set(size, C4383y.m21364e(c4383y.m21368d(), c4383y.m21365a(), c4383y.m21366b(), c4383y.m21367c() + c4383y2.m21367c()));
            this.f17869a.addAll(list.subList(1, list.size()));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21373b(Iterable<? extends AbstractC4377s> iterable) {
        Iterator<? extends AbstractC4377s> it = iterable.iterator();
        while (it.hasNext()) {
            m21372a(it.next().m21351h());
        }
    }

    /* JADX INFO: renamed from: d */
    public List<C4383y> m21374d() {
        List<C4383y> list = this.f17869a;
        return list != null ? list : Collections.EMPTY_LIST;
    }
}
