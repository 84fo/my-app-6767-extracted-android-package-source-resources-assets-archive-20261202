package p607z;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p062d0.C3515y;
import p117f0.C4769l;
import p144g0.C5555r1;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8506l1;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8516n1;

/* JADX INFO: renamed from: z.k2 */
/* JADX INFO: loaded from: classes.dex */
public class C13518k2 {

    /* JADX INFO: renamed from: z.k2$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static CaptureRequest.Builder m51473a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m51465a(C8506l1 c8506l1, CaptureRequest.Builder builder) {
        Range<Integer> rangeM34956e = c8506l1.m34956e();
        if (!rangeM34956e.equals(AbstractC8548t3.f32666a)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeM34956e);
        }
        C5555r1.m25289a("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + rangeM34956e);
    }

    /* JADX INFO: renamed from: b */
    public static void m51466b(CaptureRequest.Builder builder, InterfaceC8516n1 interfaceC8516n1) {
        C4769l c4769lM22615c = C4769l.a.m22614d(interfaceC8516n1).m22615c();
        for (InterfaceC8516n1.a<?> aVar : c4769lM22615c.mo34738b()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.mo34931d();
            try {
                builder.set(key, c4769lM22615c.mo34741e(aVar));
            } catch (IllegalArgumentException unused) {
                C5555r1.m25291c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m51467c(CaptureRequest.Builder builder, int i10, C3515y c3515y) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : c3515y.m18603a(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m51468d(C8506l1 c8506l1, CaptureRequest.Builder builder) {
        Integer numM51472h = m51472h(c8506l1);
        if (numM51472h != null) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numM51472h);
        }
        C5555r1.m25289a("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + numM51472h);
    }

    /* JADX INFO: renamed from: e */
    public static CaptureRequest m51469e(C8506l1 c8506l1, CameraDevice cameraDevice, Map<AbstractC8551u1, Surface> map, boolean z10, C3515y c3515y) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listM51471g = m51471g(c8506l1.m34960i(), map);
        if (listM51471g.isEmpty()) {
            return null;
        }
        InterfaceC8464e0 interfaceC8464e0M34955d = c8506l1.m34955d();
        if (c8506l1.m34962k() == 5 && interfaceC8464e0M34955d != null && (interfaceC8464e0M34955d.mo34787e() instanceof TotalCaptureResult)) {
            C5555r1.m25289a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.m51473a(cameraDevice, (TotalCaptureResult) interfaceC8464e0M34955d.mo34787e());
        } else {
            C5555r1.m25289a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (c8506l1.m34962k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c8506l1.m34962k());
            }
        }
        m51467c(builderCreateCaptureRequest, c8506l1.m34962k(), c3515y);
        m51465a(c8506l1, builderCreateCaptureRequest);
        m51468d(c8506l1, builderCreateCaptureRequest);
        InterfaceC8516n1 interfaceC8516n1M34958g = c8506l1.m34958g();
        InterfaceC8516n1.a<Integer> aVar = C8506l1.f32505i;
        if (interfaceC8516n1M34958g.mo34737a(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) c8506l1.m34958g().mo34741e(aVar));
        }
        InterfaceC8516n1 interfaceC8516n1M34958g2 = c8506l1.m34958g();
        InterfaceC8516n1.a<Integer> aVar2 = C8506l1.f32506j;
        if (interfaceC8516n1M34958g2.mo34737a(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c8506l1.m34958g().mo34741e(aVar2)).byteValue()));
        }
        m51466b(builderCreateCaptureRequest, c8506l1.m34958g());
        Iterator<Surface> it = listM51471g.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(c8506l1.m34961j());
        return builderCreateCaptureRequest.build();
    }

    /* JADX INFO: renamed from: f */
    public static CaptureRequest m51470f(C8506l1 c8506l1, CameraDevice cameraDevice, C3515y c3515y) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        C5555r1.m25289a("Camera2CaptureRequestBuilder", "template type = " + c8506l1.m34962k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c8506l1.m34962k());
        m51467c(builderCreateCaptureRequest, c8506l1.m34962k(), c3515y);
        m51465a(c8506l1, builderCreateCaptureRequest);
        m51466b(builderCreateCaptureRequest, c8506l1.m34958g());
        return builderCreateCaptureRequest.build();
    }

    /* JADX INFO: renamed from: g */
    public static List<Surface> m51471g(List<AbstractC8551u1> list, Map<AbstractC8551u1, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC8551u1> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static Integer m51472h(C8506l1 c8506l1) {
        if (c8506l1.m34959h() == 1 || c8506l1.m34963l() == 1) {
            return 0;
        }
        if (c8506l1.m34959h() == 2) {
            return 2;
        }
        return c8506l1.m34963l() == 2 ? 1 : null;
    }
}
