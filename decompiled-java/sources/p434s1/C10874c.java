package p434s1;

import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.List;
import p297n0.C8485h3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: renamed from: s1.c */
/* JADX INFO: loaded from: classes.dex */
public class C10874c {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC8479g3> m42894a(C8485h3 c8485h3) {
        ArrayList arrayList = new ArrayList();
        if (c8485h3.m34861a(SurfaceViewStretchedQuirk.class, SurfaceViewStretchedQuirk.m1674j())) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (c8485h3.m34861a(SurfaceViewNotCroppedByParentQuirk.class, SurfaceViewNotCroppedByParentQuirk.m1670g())) {
            arrayList.add(new SurfaceViewNotCroppedByParentQuirk());
        }
        return arrayList;
    }
}
