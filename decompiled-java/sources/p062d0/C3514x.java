package p062d0;

import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import p001a0.C0008c0;
import p036c0.C1430a;
import p036c0.C1434e;

/* JADX INFO: renamed from: d0.x */
/* JADX INFO: loaded from: classes.dex */
public class C3514x {
    /* JADX INFO: renamed from: a */
    public int m18602a(String str, C0008c0 c0008c0) {
        Nexus4AndroidLTargetAspectRatioQuirk nexus4AndroidLTargetAspectRatioQuirk = (Nexus4AndroidLTargetAspectRatioQuirk) C1434e.m7711b(Nexus4AndroidLTargetAspectRatioQuirk.class);
        if (nexus4AndroidLTargetAspectRatioQuirk != null) {
            return nexus4AndroidLTargetAspectRatioQuirk.m1376g();
        }
        AspectRatioLegacyApi21Quirk aspectRatioLegacyApi21Quirk = (AspectRatioLegacyApi21Quirk) C1430a.m7704a(str, c0008c0).m34948b(AspectRatioLegacyApi21Quirk.class);
        if (aspectRatioLegacyApi21Quirk != null) {
            return aspectRatioLegacyApi21Quirk.m1288g();
        }
        return 3;
    }
}
