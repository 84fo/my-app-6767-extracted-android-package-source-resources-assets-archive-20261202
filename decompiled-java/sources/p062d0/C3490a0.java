package p062d0;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import p144g0.C5555r1;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C3490a0 {

    /* JADX INFO: renamed from: a */
    public final TorchFlashRequiredFor3aUpdateQuirk f15136a;

    public C3490a0(C8503k3 c8503k3) {
        this.f15136a = (TorchFlashRequiredFor3aUpdateQuirk) c8503k3.m34948b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public boolean m18561a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f15136a;
        boolean z10 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.m1402j();
        C5555r1.m25289a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z10);
        return z10;
    }
}
