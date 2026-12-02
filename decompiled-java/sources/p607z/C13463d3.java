package p607z;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p297n0.AbstractC8549u;
import p297n0.C8554v;

/* JADX INFO: renamed from: z.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13463d3 {
    /* JADX INFO: renamed from: a */
    public static CameraCaptureSession.CaptureCallback m51217a(AbstractC8549u abstractC8549u) {
        if (abstractC8549u == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        m51218b(abstractC8549u, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : C13437a1.m51171a(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static void m51218b(AbstractC8549u abstractC8549u, List<CameraCaptureSession.CaptureCallback> list) {
        if (abstractC8549u instanceof C8554v.a) {
            Iterator<AbstractC8549u> it = ((C8554v.a) abstractC8549u).m35176e().iterator();
            while (it.hasNext()) {
                m51218b(it.next(), list);
            }
        } else if (abstractC8549u instanceof C13455c3) {
            list.add(((C13455c3) abstractC8549u).m51194f());
        } else {
            list.add(new C13447b3(abstractC8549u));
        }
    }
}
