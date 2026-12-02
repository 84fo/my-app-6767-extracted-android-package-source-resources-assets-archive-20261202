package p297n0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: n0.v2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8557v2<C> {

    /* JADX INFO: renamed from: a */
    public Set<C> f32706a = new HashSet();

    /* JADX INFO: renamed from: a */
    public void m35177a(List<C> list) {
        this.f32706a.addAll(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC8557v2<C> clone();

    /* JADX INFO: renamed from: c */
    public List<C> m35179c() {
        return Collections.unmodifiableList(new ArrayList(this.f32706a));
    }
}
