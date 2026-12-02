package p493v0;

import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import java.util.Collection;
import p144g0.AbstractC5576w2;
import p465u0.C11572b;

/* JADX INFO: renamed from: v0.e */
/* JADX INFO: loaded from: classes.dex */
public class C11957e {

    /* JADX INFO: renamed from: a */
    public final ImageCaptureFailedForSpecificCombinationQuirk f43879a = (ImageCaptureFailedForSpecificCombinationQuirk) C11572b.m44967b(ImageCaptureFailedForSpecificCombinationQuirk.class);

    /* JADX INFO: renamed from: b */
    public final PreviewGreenTintQuirk f43880b = (PreviewGreenTintQuirk) C11572b.m44967b(PreviewGreenTintQuirk.class);

    /* JADX INFO: renamed from: a */
    public boolean m46361a(String str, Collection<AbstractC5576w2> collection) {
        ImageCaptureFailedForSpecificCombinationQuirk imageCaptureFailedForSpecificCombinationQuirk = this.f43879a;
        if (imageCaptureFailedForSpecificCombinationQuirk != null) {
            return imageCaptureFailedForSpecificCombinationQuirk.m1481k(str, collection);
        }
        if (this.f43880b != null) {
            return PreviewGreenTintQuirk.m1502i(str, collection);
        }
        return false;
    }
}
