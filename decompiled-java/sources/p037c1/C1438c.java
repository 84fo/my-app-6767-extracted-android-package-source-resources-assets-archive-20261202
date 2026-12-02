package p037c1;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: c1.c */
/* JADX INFO: loaded from: classes.dex */
public class C1438c implements InterfaceC1441f {

    /* JADX INFO: renamed from: a */
    public final CameraManager f5939a;

    public C1438c(Context context) {
        this.f5939a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // p037c1.InterfaceC1441f
    /* JADX INFO: renamed from: a */
    public InterfaceC1439d mo7716a(String str) {
        return new C1437b(this.f5939a, str);
    }
}
