package p297n0;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: renamed from: n0.z2 */
/* JADX INFO: loaded from: classes.dex */
public class C8577z2 extends C8578z3 {
    public C8577z2(Map<String, Object> map) {
        super(map);
    }

    /* JADX INFO: renamed from: g */
    public static C8577z2 m35271g() {
        return new C8577z2(new ArrayMap());
    }

    /* JADX INFO: renamed from: h */
    public static C8577z2 m35272h(C8578z3 c8578z3) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c8578z3.m35279e()) {
            arrayMap.put(str, c8578z3.m35278d(str));
        }
        return new C8577z2(arrayMap);
    }

    /* JADX INFO: renamed from: f */
    public void m35273f(C8578z3 c8578z3) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f32805a;
        if (map2 == null || (map = c8578z3.f32805a) == null) {
            return;
        }
        map2.putAll(map);
    }

    /* JADX INFO: renamed from: i */
    public void m35274i(String str, Object obj) {
        this.f32805a.put(str, obj);
    }
}
