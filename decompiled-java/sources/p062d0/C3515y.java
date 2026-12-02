package p062d0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.y */
/* JADX INFO: loaded from: classes.dex */
public class C3515y {

    /* JADX INFO: renamed from: a */
    public final boolean f15167a;

    /* JADX INFO: renamed from: b */
    public final boolean f15168b;

    public C3515y(C8503k3 c8503k3) {
        this.f15167a = CaptureIntentPreviewQuirk.m1292d(c8503k3);
        this.f15168b = c8503k3.m34947a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public Map<CaptureRequest.Key<?>, Object> m18603a(int i10) {
        if (i10 == 3 && this.f15167a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i10 != 4 || !this.f15168b) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
