package p062d0;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import p036c0.C1434e;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.a */
/* JADX INFO: loaded from: classes.dex */
public class C3489a {

    /* JADX INFO: renamed from: a */
    public final boolean f15134a;

    /* JADX INFO: renamed from: b */
    public final boolean f15135b;

    public C3489a(C8503k3 c8503k3) {
        this.f15134a = c8503k3.m34947a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f15135b = C1434e.m7711b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public int m18560a(int i10) {
        if ((this.f15134a || this.f15135b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
