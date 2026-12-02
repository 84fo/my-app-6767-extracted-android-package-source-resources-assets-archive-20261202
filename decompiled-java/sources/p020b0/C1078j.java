package p020b0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: renamed from: b0.j */
/* JADX INFO: loaded from: classes.dex */
public class C1078j extends C1082n {
    public C1078j(Object obj) {
        super(obj);
    }

    @Override // p020b0.C1077i.a
    public Surface getSurface() {
        return ((OutputConfiguration) mo6025h()).getSurface();
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: h */
    public Object mo6025h() {
        throw null;
    }
}
