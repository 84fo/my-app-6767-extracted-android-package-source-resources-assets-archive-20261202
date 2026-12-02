package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p001a0.C0008c0;
import p001a0.C0044u0;
import p144g0.C5555r1;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public final C0044u0 f1425a;

    /* JADX INFO: renamed from: b */
    public List<Size> f1426b = null;

    public CamcorderProfileResolutionQuirk(C0008c0 c0008c0) {
        this.f1425a = c0008c0.m13e();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1289h(C0008c0 c0008c0) {
        Integer num = (Integer) c0008c0.m9a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* JADX INFO: renamed from: g */
    public List<Size> m1290g() {
        if (this.f1426b == null) {
            Size[] sizeArrM95g = this.f1425a.m95g(34);
            this.f1426b = sizeArrM95g != null ? Arrays.asList((Size[]) sizeArrM95g.clone()) : Collections.EMPTY_LIST;
            C5555r1.m25289a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f1426b);
        }
        return new ArrayList(this.f1426b);
    }
}
