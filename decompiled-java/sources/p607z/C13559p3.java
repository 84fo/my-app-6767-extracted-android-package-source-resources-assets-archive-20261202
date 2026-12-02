package p607z;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import p001a0.C0008c0;
import p144g0.InterfaceC5533m;
import p297n0.InterfaceC8516n1;
import p549x2.C12778g;
import p577y.C12985a;
import p579y1.C13018c;

/* JADX INFO: renamed from: z.p3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13559p3 implements C13490g6.b {

    /* JADX INFO: renamed from: a */
    public final C0008c0 f49406a;

    /* JADX INFO: renamed from: c */
    public C13018c.a<Void> f49408c;

    /* JADX INFO: renamed from: b */
    public Rect f49407b = null;

    /* JADX INFO: renamed from: d */
    public Rect f49409d = null;

    public C13559p3(C0008c0 c0008c0) {
        this.f49406a = c0008c0;
    }

    /* JADX INFO: renamed from: h */
    public static Rect m51571h(Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: a */
    public void mo51186a(TotalCaptureResult totalCaptureResult) {
        if (this.f49408c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f49409d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f49408c.m49680c(null);
            this.f49408c = null;
            this.f49409d = null;
        }
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: b */
    public float mo51187b() {
        return 1.0f;
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: c */
    public void mo51188c() {
        this.f49409d = null;
        this.f49407b = null;
        C13018c.a<Void> aVar = this.f49408c;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            this.f49408c = null;
        }
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: d */
    public float mo51189d() {
        Float f10 = (Float) this.f49406a.m9a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < mo51187b() ? mo51187b() : f10.floatValue();
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: e */
    public void mo51190e(float f10, C13018c.a<Void> aVar) {
        this.f49407b = m51571h(m51572i(), f10);
        C13018c.a<Void> aVar2 = this.f49408c;
        if (aVar2 != null) {
            aVar2.m49683f(new InterfaceC5533m.a("There is a new zoomRatio being set"));
        }
        this.f49409d = this.f49407b;
        this.f49408c = aVar;
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: f */
    public Rect mo51191f() {
        Rect rect = this.f49407b;
        return rect != null ? rect : m51572i();
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: g */
    public void mo51192g(C12985a.a aVar) {
        Rect rect = this.f49407b;
        if (rect != null) {
            aVar.m49588g(CaptureRequest.SCALER_CROP_REGION, rect, InterfaceC8516n1.c.REQUIRED);
        }
    }

    /* JADX INFO: renamed from: i */
    public final Rect m51572i() {
        return (Rect) C12778g.m48587g((Rect) this.f49406a.m9a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
