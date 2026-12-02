package p062d0;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.Iterator;
import java.util.List;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.i */
/* JADX INFO: loaded from: classes.dex */
public class C3499i {

    /* JADX INFO: renamed from: a */
    public final boolean f15142a;

    /* JADX INFO: renamed from: b */
    public final boolean f15143b;

    /* JADX INFO: renamed from: c */
    public final boolean f15144c;

    public C3499i(C8503k3 c8503k3, C8503k3 c8503k4) {
        this.f15142a = c8503k4.m34947a(TextureViewIsClosedQuirk.class);
        this.f15143b = c8503k3.m34947a(PreviewOrientationIncorrectQuirk.class);
        this.f15144c = c8503k3.m34947a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public void m18575a(List<AbstractC8551u1> list) {
        if (!m18576b() || list == null) {
            return;
        }
        Iterator<AbstractC8551u1> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo35144d();
        }
        C5555r1.m25289a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    /* JADX INFO: renamed from: b */
    public boolean m18576b() {
        return this.f15142a || this.f15143b || this.f15144c;
    }
}
