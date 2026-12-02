package p062d0;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.c */
/* JADX INFO: loaded from: classes.dex */
public class C3493c {
    /* JADX INFO: renamed from: a */
    public static boolean m18564a(C8503k3 c8503k3) {
        return c8503k3.m34947a(LegacyCameraOutputConfigNullPointerQuirk.class) || c8503k3.m34947a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
    }
}
