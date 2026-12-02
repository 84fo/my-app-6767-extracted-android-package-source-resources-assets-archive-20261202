package p111eo;

import co.C1680c;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: eo.e */
/* JADX INFO: loaded from: classes3.dex */
public class C4363e<D> {

    /* JADX INFO: renamed from: a */
    public final Class<D> f17830a;

    /* JADX INFO: renamed from: b */
    public final Map<String, D> f17831b = new LinkedHashMap();

    public C4363e(Class<D> cls) {
        this.f17830a = cls;
    }

    /* JADX INFO: renamed from: a */
    public void m21316a(C4363e<D> c4363e) {
        for (Map.Entry<String, D> entry : c4363e.f17831b.entrySet()) {
            this.f17831b.putIfAbsent(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: b */
    public D m21317b(String str) {
        return this.f17831b.get(C1680c.m9121c(str));
    }

    /* JADX INFO: renamed from: c */
    public Class<D> m21318c() {
        return this.f17830a;
    }

    /* JADX INFO: renamed from: d */
    public D m21319d(String str, D d10) {
        return this.f17831b.putIfAbsent(C1680c.m9121c(str), d10);
    }
}
