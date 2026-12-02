package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p118f1.C4842x;
import p297n0.InterfaceC8520o0;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    /* JADX INFO: renamed from: g */
    private static boolean m1586g() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1587h() {
        return m1586g();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* JADX INFO: renamed from: c */
    public boolean mo1534c(InterfaceC8520o0 interfaceC8520o0, C4842x c4842x) {
        return m1586g() && interfaceC8520o0.mo25311i() == 0 && c4842x == C4842x.f19459a;
    }
}
