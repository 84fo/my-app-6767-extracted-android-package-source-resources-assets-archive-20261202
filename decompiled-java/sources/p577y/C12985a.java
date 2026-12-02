package p577y;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import p117f0.C4769l;
import p144g0.InterfaceC5530l0;
import p297n0.C8455c3;
import p297n0.C8567x2;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8562w2;

/* JADX INFO: renamed from: y.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12985a extends C4769l {

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC8516n1.a<Integer> f47607Q = InterfaceC8516n1.a.m35005a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: R */
    public static final InterfaceC8516n1.a<Long> f47608R = InterfaceC8516n1.a.m35005a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.a<CameraDevice.StateCallback> f47609S = InterfaceC8516n1.a.m35005a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: T */
    public static final InterfaceC8516n1.a<CameraCaptureSession.StateCallback> f47610T = InterfaceC8516n1.a.m35005a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: U */
    public static final InterfaceC8516n1.a<CameraCaptureSession.CaptureCallback> f47611U = InterfaceC8516n1.a.m35005a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* JADX INFO: renamed from: V */
    public static final InterfaceC8516n1.a<Object> f47612V = InterfaceC8516n1.a.m35005a("camera2.captureRequest.tag", Object.class);

    /* JADX INFO: renamed from: W */
    public static final InterfaceC8516n1.a<String> f47613W = InterfaceC8516n1.a.m35005a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: y.a$a */
    public static final class a implements InterfaceC5530l0<C12985a> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f47614a = C8567x2.m35219k0();

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f47614a;
        }

        /* JADX INFO: renamed from: b */
        public C12985a m49584b() {
            return new C12985a(C8455c3.m34736j0(this.f47614a));
        }

        /* JADX INFO: renamed from: c */
        public a m49585c(InterfaceC8516n1 interfaceC8516n1) {
            m49586d(interfaceC8516n1, InterfaceC8516n1.c.OPTIONAL);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m49586d(InterfaceC8516n1 interfaceC8516n1, InterfaceC8516n1.c cVar) {
            for (InterfaceC8516n1.a<?> aVar : interfaceC8516n1.mo34738b()) {
                this.f47614a.mo35186D(aVar, cVar, interfaceC8516n1.mo34741e(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public <ValueT> a m49587f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f47614a.mo35187G(C12985a.m49576h0(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public <ValueT> a m49588g(CaptureRequest.Key<ValueT> key, ValueT valuet, InterfaceC8516n1.c cVar) {
            this.f47614a.mo35186D(C12985a.m49576h0(key), cVar, valuet);
            return this;
        }
    }

    public C12985a(InterfaceC8516n1 interfaceC8516n1) {
        super(interfaceC8516n1);
    }

    /* JADX INFO: renamed from: h0 */
    public static InterfaceC8516n1.a<Object> m49576h0(CaptureRequest.Key<?> key) {
        return InterfaceC8516n1.a.m35006b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    /* JADX INFO: renamed from: i0 */
    public C4769l m49577i0() {
        return C4769l.a.m22614d(mo6143n()).m22615c();
    }

    /* JADX INFO: renamed from: j0 */
    public int m49578j0(int i10) {
        return ((Integer) mo6143n().mo34744h(f47607Q, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: k0 */
    public CameraDevice.StateCallback m49579k0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) mo6143n().mo34744h(f47609S, stateCallback);
    }

    /* JADX INFO: renamed from: l0 */
    public String m49580l0(String str) {
        return (String) mo6143n().mo34744h(f47613W, str);
    }

    /* JADX INFO: renamed from: m0 */
    public CameraCaptureSession.CaptureCallback m49581m0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) mo6143n().mo34744h(f47611U, captureCallback);
    }

    /* JADX INFO: renamed from: n0 */
    public CameraCaptureSession.StateCallback m49582n0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) mo6143n().mo34744h(f47610T, stateCallback);
    }

    /* JADX INFO: renamed from: o0 */
    public long m49583o0(long j10) {
        return ((Long) mo6143n().mo34744h(f47608R, Long.valueOf(j10))).longValue();
    }
}
