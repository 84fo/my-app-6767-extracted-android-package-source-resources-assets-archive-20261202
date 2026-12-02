package p062d0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import java.util.Iterator;
import java.util.List;
import p036c0.C1434e;
import p297n0.AbstractC8551u1;
import p297n0.C8506l1;
import p577y.C12985a;

/* JADX INFO: renamed from: d0.z */
/* JADX INFO: loaded from: classes.dex */
public class C3516z {

    /* JADX INFO: renamed from: a */
    public final boolean f15169a;

    public C3516z() {
        this.f15169a = C1434e.m7711b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public C8506l1 m18604a(C8506l1 c8506l1) {
        C8506l1.a aVar = new C8506l1.a();
        aVar.m34987v(c8506l1.m34962k());
        Iterator<AbstractC8551u1> it = c8506l1.m34960i().iterator();
        while (it.hasNext()) {
            aVar.m34973f(it.next());
        }
        aVar.m34972e(c8506l1.m34958g());
        C12985a.a aVar2 = new C12985a.a();
        aVar2.m49587f(CaptureRequest.FLASH_MODE, 0);
        aVar.m34972e(aVar2.m49584b());
        return aVar.m34975h();
    }

    /* JADX INFO: renamed from: b */
    public boolean m18605b(List<CaptureRequest> list, boolean z10) {
        if (!this.f15169a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
