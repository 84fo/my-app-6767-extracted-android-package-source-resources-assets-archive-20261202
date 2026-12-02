package p607z;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import p297n0.AbstractC8549u;
import p297n0.C8559w;
import p297n0.C8578z3;
import p549x2.C12778g;

/* JADX INFO: renamed from: z.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13447b3 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a */
    public final AbstractC8549u f49027a;

    public C13447b3(AbstractC8549u abstractC8549u) {
        if (abstractC8549u == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f49027a = abstractC8549u;
    }

    /* JADX INFO: renamed from: a */
    public final int m51176a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof C8578z3) && (num = (Integer) ((C8578z3) captureRequest.getTag()).m35278d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        C8578z3 c8578z3M35276b;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            C12778g.m48582b(tag instanceof C8578z3, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            c8578z3M35276b = (C8578z3) tag;
        } else {
            c8578z3M35276b = C8578z3.m35276b();
        }
        this.f49027a.mo1467b(m51176a(captureRequest), new C13491h(c8578z3M35276b, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f49027a.mo35140c(m51176a(captureRequest), new C8559w(C8559w.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.f49027a.mo32080d(m51176a(captureRequest));
    }
}
