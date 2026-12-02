package p001a0;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p020b0.C1077i;
import p020b0.C1083o;
import p144g0.C5555r1;
import p549x2.C12778g;

/* JADX INFO: renamed from: a0.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C0026l0 implements C0010d0.a {

    /* JADX INFO: renamed from: a */
    public final CameraDevice f47a;

    /* JADX INFO: renamed from: b */
    public final Object f48b;

    /* JADX INFO: renamed from: a0.l0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Handler f49a;

        public a(Handler handler) {
            this.f49a = handler;
        }
    }

    public C0026l0(CameraDevice cameraDevice, Object obj) {
        this.f47a = (CameraDevice) C12778g.m48587g(cameraDevice);
        this.f48b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static void m59b(CameraDevice cameraDevice, List<C1077i> list) {
        String id2 = cameraDevice.getId();
        Iterator<C1077i> it = list.iterator();
        while (it.hasNext()) {
            String strM6011c = it.next().m6011c();
            if (strM6011c != null && !strM6011c.isEmpty()) {
                C5555r1.m25300l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strM6011c + ". Ignoring.");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m60c(CameraDevice cameraDevice, C1083o c1083o) {
        C12778g.m48587g(cameraDevice);
        C12778g.m48587g(c1083o);
        C12778g.m48587g(c1083o.m6035e());
        List<C1077i> listM6033c = c1083o.m6033c();
        if (listM6033c == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (c1083o.m6031a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        m59b(cameraDevice, listM6033c);
    }

    /* JADX INFO: renamed from: d */
    public static List<Surface> m61d(List<C1077i> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C1077i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m6012d());
        }
        return arrayList;
    }
}
