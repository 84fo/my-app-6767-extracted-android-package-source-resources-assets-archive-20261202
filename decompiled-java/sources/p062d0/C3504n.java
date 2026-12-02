package p062d0;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.n */
/* JADX INFO: loaded from: classes.dex */
public class C3504n {

    /* JADX INFO: renamed from: a */
    public final boolean f15150a;

    /* JADX INFO: renamed from: b */
    public boolean f15151b = false;

    public C3504n(C8503k3 c8503k3) {
        this.f15150a = c8503k3.m34948b(AutoFlashUnderExposedQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public void m18583a() {
        this.f15151b = false;
    }

    /* JADX INFO: renamed from: b */
    public void m18584b() {
        this.f15151b = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m18585c(int i10) {
        return this.f15151b && i10 == 0 && this.f15150a;
    }
}
