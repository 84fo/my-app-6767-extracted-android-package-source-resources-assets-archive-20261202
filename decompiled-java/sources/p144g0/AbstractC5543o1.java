package p144g0;

import android.graphics.Matrix;
import p297n0.C8578z3;
import p353p0.C9827i;

/* JADX INFO: renamed from: g0.o1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5543o1 implements InterfaceC5519i1 {
    /* JADX INFO: renamed from: f */
    public static InterfaceC5519i1 m25280f(C8578z3 c8578z3, long j10, int i10, Matrix matrix, int i11) {
        return new C5509g(c8578z3, j10, i10, matrix, i11);
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: a */
    public void mo25226a(C9827i.b bVar) {
        bVar.m39343m(mo25170d());
    }

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: b */
    public abstract int mo25168b();

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: c */
    public abstract C8578z3 mo25169c();

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: d */
    public abstract int mo25170d();

    @Override // p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: e */
    public abstract Matrix mo25171e();

    @Override // p144g0.InterfaceC5519i1
    public abstract long getTimestamp();
}
