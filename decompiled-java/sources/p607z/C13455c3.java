package p607z;

import android.hardware.camera2.CameraCaptureSession;
import p297n0.AbstractC8549u;

/* JADX INFO: renamed from: z.c3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13455c3 extends AbstractC8549u {

    /* JADX INFO: renamed from: a */
    public final CameraCaptureSession.CaptureCallback f49047a;

    public C13455c3(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f49047a = captureCallback;
    }

    /* JADX INFO: renamed from: e */
    public static C13455c3 m51193e(CameraCaptureSession.CaptureCallback captureCallback) {
        return new C13455c3(captureCallback);
    }

    /* JADX INFO: renamed from: f */
    public CameraCaptureSession.CaptureCallback m51194f() {
        return this.f49047a;
    }
}
