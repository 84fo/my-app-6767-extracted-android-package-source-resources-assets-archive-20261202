package p304n7;

import android.graphics.PointF;
import java.util.List;
import p212j7.AbstractC6735a;
import p212j7.C6748n;
import p472u7.C11670a;

/* JADX INFO: renamed from: n7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C8642i implements InterfaceC8648o<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final C8635b f33063a;

    /* JADX INFO: renamed from: b */
    public final C8635b f33064b;

    public C8642i(C8635b c8635b, C8635b c8635b2) {
        this.f33063a = c8635b;
        this.f33064b = c8635b2;
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: a */
    public AbstractC6735a<PointF, PointF> mo35562a() {
        return new C6748n(this.f33063a.mo35562a(), this.f33064b.mo35562a());
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: b */
    public List<C11670a<PointF>> mo35563b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: c */
    public boolean mo35564c() {
        return this.f33063a.mo35564c() && this.f33064b.mo35564c();
    }
}
