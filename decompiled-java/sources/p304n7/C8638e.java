package p304n7;

import android.graphics.PointF;
import java.util.List;
import p212j7.AbstractC6735a;
import p212j7.C6744j;
import p212j7.C6745k;
import p472u7.C11670a;

/* JADX INFO: renamed from: n7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8638e implements InterfaceC8648o<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final List<C11670a<PointF>> f33062a;

    public C8638e(List<C11670a<PointF>> list) {
        this.f33062a = list;
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: a */
    public AbstractC6735a<PointF, PointF> mo35562a() {
        return this.f33062a.get(0).m45239i() ? new C6745k(this.f33062a) : new C6744j(this.f33062a);
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: b */
    public List<C11670a<PointF>> mo35563b() {
        return this.f33062a;
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: c */
    public boolean mo35564c() {
        return this.f33062a.size() == 1 && this.f33062a.get(0).m45239i();
    }
}
