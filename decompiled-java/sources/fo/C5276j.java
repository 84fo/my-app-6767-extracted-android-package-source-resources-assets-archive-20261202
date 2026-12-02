package fo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p111eo.C4383y;

/* JADX INFO: renamed from: fo.j */
/* JADX INFO: loaded from: classes3.dex */
public class C5276j {

    /* JADX INFO: renamed from: a */
    public final List<C5275i> f20846a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static C5276j m24415b() {
        return new C5276j();
    }

    /* JADX INFO: renamed from: g */
    public static C5276j m24416g(C5275i c5275i) {
        C5276j c5276j = new C5276j();
        c5276j.m24418a(c5275i);
        return c5276j;
    }

    /* JADX INFO: renamed from: h */
    public static C5276j m24417h(List<C5275i> list) {
        C5276j c5276j = new C5276j();
        c5276j.f20846a.addAll(list);
        return c5276j;
    }

    /* JADX INFO: renamed from: a */
    public void m24418a(C5275i c5275i) {
        this.f20846a.add(c5275i);
    }

    /* JADX INFO: renamed from: c */
    public String m24419c() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f20846a.size(); i10++) {
            if (i10 != 0) {
                sb2.append('\n');
            }
            sb2.append(this.f20846a.get(i10).m24412a());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public List<C5275i> m24420d() {
        return this.f20846a;
    }

    /* JADX INFO: renamed from: e */
    public List<C4383y> m24421e() {
        ArrayList arrayList = new ArrayList();
        Iterator<C5275i> it = this.f20846a.iterator();
        while (it.hasNext()) {
            C4383y c4383yM24413b = it.next().m24413b();
            if (c4383yM24413b != null) {
                arrayList.add(c4383yM24413b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public boolean m24422f() {
        return this.f20846a.isEmpty();
    }
}
