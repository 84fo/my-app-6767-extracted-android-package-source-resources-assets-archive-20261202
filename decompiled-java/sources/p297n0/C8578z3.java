package p297n0;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: n0.z3 */
/* JADX INFO: loaded from: classes.dex */
public class C8578z3 {

    /* JADX INFO: renamed from: b */
    public static final C8578z3 f32804b = new C8578z3(new ArrayMap());

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f32805a;

    public C8578z3(Map<String, Object> map) {
        this.f32805a = map;
    }

    /* JADX INFO: renamed from: a */
    public static C8578z3 m35275a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new C8578z3(arrayMap);
    }

    /* JADX INFO: renamed from: b */
    public static C8578z3 m35276b() {
        return f32804b;
    }

    /* JADX INFO: renamed from: c */
    public static C8578z3 m35277c(C8578z3 c8578z3) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c8578z3.m35279e()) {
            arrayMap.put(str, c8578z3.m35278d(str));
        }
        return new C8578z3(arrayMap);
    }

    /* JADX INFO: renamed from: d */
    public Object m35278d(String str) {
        return this.f32805a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public Set<String> m35279e() {
        return this.f32805a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
