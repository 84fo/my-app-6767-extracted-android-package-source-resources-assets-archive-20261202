package p297n0;

import java.util.ArrayList;
import java.util.List;
import p144g0.InterfaceC5553r;
import p144g0.InterfaceC5561t;
import p549x2.C12778g;

/* JADX INFO: renamed from: n0.m2 */
/* JADX INFO: loaded from: classes.dex */
public class C8512m2 implements InterfaceC5553r {

    /* JADX INFO: renamed from: b */
    public final int f32535b;

    public C8512m2(int i10) {
        this.f32535b = i10;
    }

    @Override // p144g0.InterfaceC5553r
    /* JADX INFO: renamed from: b */
    public List<InterfaceC5561t> mo25288b(List<InterfaceC5561t> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC5561t interfaceC5561t : list) {
            C12778g.m48582b(interfaceC5561t instanceof InterfaceC8520o0, "The camera info doesn't contain internal implementation.");
            if (interfaceC5561t.mo25311i() == this.f32535b) {
                arrayList.add(interfaceC5561t);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public int m34995c() {
        return this.f32535b;
    }
}
