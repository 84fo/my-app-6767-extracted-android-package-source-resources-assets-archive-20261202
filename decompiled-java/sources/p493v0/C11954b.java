package p493v0;

import androidx.camera.core.InterfaceC0298d;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import p297n0.C8506l1;
import p465u0.C11572b;
import p518w0.C12391b;

/* JADX INFO: renamed from: v0.b */
/* JADX INFO: loaded from: classes.dex */
public class C11954b {
    /* JADX INFO: renamed from: a */
    public boolean m46356a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) C11572b.m44967b(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.m1489k(C8506l1.f32505i);
    }

    /* JADX INFO: renamed from: b */
    public boolean m46357b(InterfaceC0298d interfaceC0298d) {
        return m46356a() && C12391b.m47841j(interfaceC0298d.getFormat());
    }
}
