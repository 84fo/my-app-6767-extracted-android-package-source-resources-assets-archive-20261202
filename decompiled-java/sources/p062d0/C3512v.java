package p062d0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import java.util.Iterator;
import java.util.List;
import p036c0.C1434e;

/* JADX INFO: renamed from: d0.v */
/* JADX INFO: loaded from: classes.dex */
public class C3512v {

    /* JADX INFO: renamed from: a */
    public final boolean f15163a;

    public C3512v() {
        this.f15163a = ((StillCaptureFlashStopRepeatingQuirk) C1434e.m7711b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18600a(List<CaptureRequest> list, boolean z10) {
        if (this.f15163a && z10) {
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next().get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
