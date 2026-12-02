package p297n0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144g0.InterfaceC5561t;

/* JADX INFO: renamed from: n0.q3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8533q3 {

    /* JADX INFO: renamed from: n0.q3$a */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    void m35089a();

    /* JADX INFO: renamed from: b */
    int m35090b(boolean z10, C8578z3 c8578z3, a aVar);

    /* JADX INFO: renamed from: c */
    void m35091c();

    /* JADX INFO: renamed from: d */
    void m35092d();

    /* JADX INFO: renamed from: e */
    default Set<Integer> m35093e() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: f */
    default Map<Integer, List<Size>> m35094f(Size size) {
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: g */
    void m35095g(InterfaceC8516n1 interfaceC8516n1);

    /* JADX INFO: renamed from: h */
    default List<Pair<CameraCharacteristics.Key, Object>> m35096h() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: i */
    C8523o3 m35097i(InterfaceC5561t interfaceC5561t, AbstractC8467e3 abstractC8467e3);

    /* JADX INFO: renamed from: j */
    default Range<Float> m35098j() {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        for (Pair<CameraCharacteristics.Key, Object> pair : m35096h()) {
            if (((CameraCharacteristics.Key) pair.first).equals(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE)) {
                return (Range) pair.second;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    void m35099k(InterfaceC8513m3 interfaceC8513m3);

    /* JADX INFO: renamed from: l */
    int m35100l(C8578z3 c8578z3, a aVar);

    /* JADX INFO: renamed from: m */
    default int[] m35101m() {
        for (Pair<CameraCharacteristics.Key, Object> pair : m35096h()) {
            if (((CameraCharacteristics.Key) pair.first).equals(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) {
                return (int[]) pair.second;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    default int m35102n(InterfaceC8516n1 interfaceC8516n1, C8578z3 c8578z3, a aVar) {
        return -1;
    }
}
