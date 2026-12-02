package p433s0;

import android.graphics.Matrix;
import p144g0.InterfaceC5519i1;
import p297n0.C8578z3;
import p297n0.InterfaceC8464e0;
import p353p0.C9827i;

/* JADX INFO: renamed from: s0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10855c implements InterfaceC5519i1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8464e0 f40229a;

    public C10855c(InterfaceC8464e0 interfaceC8464e0) {
        this.f40229a = interfaceC8464e0;
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: a */
    public void mo25226a(C9827i.b bVar) {
        this.f40229a.mo34786a(bVar);
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: b */
    public int mo25168b() {
        return this.f40229a.mo6186b().m34749b();
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: c */
    public C8578z3 mo25169c() {
        return this.f40229a.mo6187c();
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: d */
    public int mo25170d() {
        return 0;
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: e */
    public Matrix mo25171e() {
        return new Matrix();
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC8464e0 m42778f() {
        return this.f40229a;
    }

    @Override // p144g0.InterfaceC5519i1
    public long getTimestamp() {
        return this.f40229a.getTimestamp();
    }
}
