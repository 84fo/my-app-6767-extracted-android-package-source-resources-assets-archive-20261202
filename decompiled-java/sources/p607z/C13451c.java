package p607z;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import p001a0.C0008c0;
import p020b0.C1070b;
import p144g0.InterfaceC5533m;
import p297n0.InterfaceC8516n1;
import p549x2.C12778g;
import p577y.C12985a;
import p579y1.C13018c;

/* JADX INFO: renamed from: z.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13451c implements C13490g6.b {

    /* JADX INFO: renamed from: a */
    public final C0008c0 f49032a;

    /* JADX INFO: renamed from: b */
    public final Range<Float> f49033b;

    /* JADX INFO: renamed from: d */
    public C13018c.a<Void> f49035d;

    /* JADX INFO: renamed from: f */
    public boolean f49037f;

    /* JADX INFO: renamed from: c */
    public float f49034c = 1.0f;

    /* JADX INFO: renamed from: e */
    public float f49036e = 1.0f;

    public C13451c(C0008c0 c0008c0) {
        this.f49037f = false;
        this.f49032a = c0008c0;
        this.f49033b = (Range) c0008c0.m9a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f49037f = c0008c0.m17i();
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: a */
    public void mo51186a(TotalCaptureResult totalCaptureResult) {
        if (this.f49035d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f49036e == f10.floatValue()) {
                this.f49035d.m49680c(null);
                this.f49035d = null;
            }
        }
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: b */
    public float mo51187b() {
        return ((Float) this.f49033b.getLower()).floatValue();
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: c */
    public void mo51188c() {
        this.f49034c = 1.0f;
        C13018c.a<Void> aVar = this.f49035d;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            this.f49035d = null;
        }
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: d */
    public float mo51189d() {
        return ((Float) this.f49033b.getUpper()).floatValue();
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: e */
    public void mo51190e(float f10, C13018c.a<Void> aVar) {
        this.f49034c = f10;
        C13018c.a<Void> aVar2 = this.f49035d;
        if (aVar2 != null) {
            aVar2.m49683f(new InterfaceC5533m.a("There is a new zoomRatio being set"));
        }
        this.f49036e = this.f49034c;
        this.f49035d = aVar;
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: f */
    public Rect mo51191f() {
        return (Rect) C12778g.m48587g((Rect) this.f49032a.m9a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // p607z.C13490g6.b
    /* JADX INFO: renamed from: g */
    public void mo51192g(C12985a.a aVar) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f49034c);
        InterfaceC8516n1.c cVar = InterfaceC8516n1.c.REQUIRED;
        aVar.m49588g(key, fValueOf, cVar);
        if (this.f49037f) {
            C1070b.m5990a(aVar, cVar);
        }
    }
}
