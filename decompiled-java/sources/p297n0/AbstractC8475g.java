package p297n0;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p144g0.C5526k0;

/* JADX INFO: renamed from: n0.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8475g {
    /* JADX INFO: renamed from: a */
    public static AbstractC8475g m34808a(SurfaceConfig surfaceConfig, int i10, Size size, C5526k0 c5526k0, List<InterfaceC8498j4.b> list, InterfaceC8516n1 interfaceC8516n1, int i11, Range<Integer> range, boolean z10) {
        return new C8481h(surfaceConfig, i10, size, c5526k0, list, interfaceC8516n1, i11, range, z10);
    }

    /* JADX INFO: renamed from: b */
    public abstract List<InterfaceC8498j4.b> mo34809b();

    /* JADX INFO: renamed from: c */
    public abstract C5526k0 mo34810c();

    /* JADX INFO: renamed from: d */
    public abstract int mo34811d();

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC8516n1 mo34812e();

    /* JADX INFO: renamed from: f */
    public abstract int mo34813f();

    /* JADX INFO: renamed from: g */
    public abstract Size mo34814g();

    /* JADX INFO: renamed from: h */
    public abstract SurfaceConfig mo34815h();

    /* JADX INFO: renamed from: i */
    public abstract Range<Integer> mo34816i();

    /* JADX INFO: renamed from: j */
    public abstract boolean mo34817j();

    /* JADX INFO: renamed from: k */
    public AbstractC8548t3 m34818k(InterfaceC8516n1 interfaceC8516n1) {
        return AbstractC8548t3.m35138a(mo34814g()).mo35119g(mo34813f()).mo35115c(mo34816i()).mo35114b(mo34810c()).mo35116d(interfaceC8516n1).mo35113a();
    }
}
