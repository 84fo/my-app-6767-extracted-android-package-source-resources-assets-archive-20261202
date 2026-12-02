package p047ce;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ce.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1558l0 {

    /* JADX INFO: renamed from: a */
    public final Map f6471a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final C1558l0 m8316a(String str, String str2, String str3) {
        if (!this.f6471a.containsKey(str2)) {
            this.f6471a.put(str2, new HashMap());
        }
        ((Map) this.f6471a.get(str2)).put(str, str3);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C1562n0 m8317b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f6471a.entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new C1562n0(Collections.unmodifiableMap(map), null);
    }
}
