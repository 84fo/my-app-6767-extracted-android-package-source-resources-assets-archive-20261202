package p062d0;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import p036c0.C1434e;
import p577y.C12985a;

/* JADX INFO: renamed from: d0.j */
/* JADX INFO: loaded from: classes.dex */
public class C3500j {
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m18577a(int i10, C12985a.a aVar) {
        if (((ImageCapturePixelHDRPlusQuirk) C1434e.m7711b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            aVar.m49587f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            aVar.m49587f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
