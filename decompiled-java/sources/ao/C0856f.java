package ao;

import java.util.HashMap;
import java.util.Map;
import p111eo.C4363e;

/* JADX INFO: renamed from: ao.f */
/* JADX INFO: loaded from: classes3.dex */
public class C0856f {

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, C4363e<?>> f3946a = new HashMap();

    /* JADX INFO: renamed from: a */
    public <D> void m5179a(C4363e<D> c4363e) {
        C4363e c4363eM5181c = m5181c(c4363e.m21318c());
        if (c4363eM5181c == null) {
            this.f3946a.put(c4363e.m21318c(), c4363e);
        } else {
            c4363eM5181c.m21316a(c4363e);
        }
    }

    /* JADX INFO: renamed from: b */
    public <V> V m5180b(Class<V> cls, String str) {
        C4363e<V> c4363eM5181c = m5181c(cls);
        if (c4363eM5181c == null) {
            return null;
        }
        return c4363eM5181c.m21317b(str);
    }

    /* JADX INFO: renamed from: c */
    public final <V> C4363e<V> m5181c(Class<V> cls) {
        return (C4363e) this.f3946a.get(cls);
    }
}
