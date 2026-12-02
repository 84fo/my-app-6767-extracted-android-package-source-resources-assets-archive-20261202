package p117f0;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import java.util.List;
import p144g0.InterfaceC5561t;
import p297n0.C8463e;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8533q3;
import p549x2.C12778g;
import p607z.C13542n2;
import p607z.C13626z0;

/* JADX INFO: renamed from: f0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4765h {

    /* JADX INFO: renamed from: a */
    public C13626z0 f19109a;

    /* JADX INFO: renamed from: b */
    public C13542n2 f19110b;

    /* JADX INFO: renamed from: c */
    public List<Pair<CameraCharacteristics.Key, Object>> f19111c;

    public C4765h(C13626z0 c13626z0) {
        this.f19109a = c13626z0;
    }

    /* JADX INFO: renamed from: a */
    public static C4765h m22607a(InterfaceC5561t interfaceC5561t) {
        InterfaceC8533q3 interfaceC8533q3M34783E;
        if (interfaceC5561t instanceof C13542n2) {
            return ((C13542n2) interfaceC5561t).m51539B();
        }
        InterfaceC8520o0 interfaceC8520o0Mo34767q = ((InterfaceC8520o0) interfaceC5561t).mo34767q();
        C12778g.m48582b(interfaceC8520o0Mo34767q instanceof C13626z0, "CameraInfo doesn't contain Camera2 implementation.");
        C4765h c4765hM51820B = ((C13626z0) interfaceC8520o0Mo34767q).m51820B();
        return (!(interfaceC5561t instanceof C8463e) || (interfaceC8533q3M34783E = ((C8463e) interfaceC5561t).m34783E()) == null) ? c4765hM51820B : new C4765h(c4765hM51820B.f19109a, interfaceC8533q3M34783E.m35096h());
    }

    /* JADX INFO: renamed from: b */
    public <T> T m22608b(CameraCharacteristics.Key<T> key) {
        List<Pair<CameraCharacteristics.Key, Object>> list = this.f19111c;
        if (list != null) {
            for (Pair<CameraCharacteristics.Key, Object> pair : list) {
                if (((CameraCharacteristics.Key) pair.first).equals(key)) {
                    return (T) pair.second;
                }
            }
        }
        return (T) this.f19109a.m51821C().m9a(key);
    }

    /* JADX INFO: renamed from: c */
    public String m22609c() {
        return this.f19109a.mo6202e();
    }

    public C4765h(C13626z0 c13626z0, List<Pair<CameraCharacteristics.Key, Object>> list) {
        this.f19109a = c13626z0;
        this.f19111c = list;
    }
}
