package p590yd;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p619zd.C13809i;

/* JADX INFO: renamed from: yd.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C13198n {

    /* JADX INFO: renamed from: a */
    public static final Map f48364a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f48364a = new HashMap();
        new C13809i("PlayCoreVersion");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Map m50396a() {
        Map map;
        map = f48364a;
        map.put("java", 20002);
        return map;
    }
}
