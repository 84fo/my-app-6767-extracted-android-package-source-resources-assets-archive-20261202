package lt;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mt.C8381a;

/* JADX INFO: renamed from: lt.q */
/* JADX INFO: loaded from: classes3.dex */
public class C7706q implements InterfaceC7699j.a {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC7699j> f29338a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC7699j> f29339b;

    /* JADX INFO: renamed from: c */
    public final Set<InterfaceC7699j> f29340c = new HashSet(3);

    public C7706q(@NonNull List<InterfaceC7699j> list) {
        this.f29338a = list;
        this.f29339b = new ArrayList(list.size());
    }

    /* JADX INFO: renamed from: a */
    public final void m31829a(@NonNull InterfaceC7699j interfaceC7699j) {
        if (this.f29339b.contains(interfaceC7699j)) {
            return;
        }
        if (this.f29340c.contains(interfaceC7699j)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f29340c);
        }
        this.f29340c.add(interfaceC7699j);
        interfaceC7699j.mo31771e(this);
        this.f29340c.remove(interfaceC7699j);
        if (this.f29339b.contains(interfaceC7699j)) {
            return;
        }
        if (C8381a.class.isAssignableFrom(interfaceC7699j.getClass())) {
            this.f29339b.add(0, interfaceC7699j);
        } else {
            this.f29339b.add(interfaceC7699j);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<InterfaceC7699j> m31830b() {
        Iterator<InterfaceC7699j> it = this.f29338a.iterator();
        while (it.hasNext()) {
            m31829a(it.next());
        }
        return this.f29339b;
    }
}
