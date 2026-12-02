package p297n0;

import android.util.Size;
import android.view.Surface;
import p404r0.C10577n;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8502k2 extends AbstractC8551u1 {

    /* JADX INFO: renamed from: o */
    public final Surface f32496o;

    public C8502k2(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f32496o = surface;
    }

    @Override // p297n0.AbstractC8551u1
    /* JADX INFO: renamed from: o */
    public InterfaceFutureC10017x<Surface> mo25394o() {
        return C10577n.m41845p(this.f32496o);
    }

    public C8502k2(Surface surface) {
        this.f32496o = surface;
    }
}
