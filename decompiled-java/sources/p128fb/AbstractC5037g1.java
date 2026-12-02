package p128fb;

import java.util.Map;

/* JADX INFO: renamed from: fb.g1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5037g1 extends AbstractC5043h1 {
    @Override // p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = mo23916q().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: g */
    public final boolean mo23915g() {
        return false;
    }

    @Override // p128fb.AbstractC5043h1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return C5145y1.m24044a(mo23916q().m23911c());
    }

    /* JADX INFO: renamed from: q */
    public abstract AbstractC5031f1 mo23916q();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return mo23916q().size();
    }
}
