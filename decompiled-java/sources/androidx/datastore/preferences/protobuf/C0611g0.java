package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0611g0 implements InterfaceC0608f0 {
    /* JADX INFO: renamed from: d */
    public static <E> C0662z.f<E> m2706d(Object obj, long j10) {
        return (C0662z.f) C0642q1.m3241z(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0608f0
    /* JADX INFO: renamed from: a */
    public void mo2632a(Object obj, long j10) {
        m2706d(obj, j10).mo2598k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0608f0
    /* JADX INFO: renamed from: b */
    public <E> void mo2633b(Object obj, Object obj2, long j10) {
        C0662z.f fVarM2706d = m2706d(obj, j10);
        C0662z.f fVarM2706d2 = m2706d(obj2, j10);
        int size = fVarM2706d.size();
        int size2 = fVarM2706d2.size();
        if (size > 0 && size2 > 0) {
            if (!fVarM2706d.mo2599o()) {
                fVarM2706d = fVarM2706d.mo2620p(size2 + size);
            }
            fVarM2706d.addAll(fVarM2706d2);
        }
        if (size > 0) {
            fVarM2706d2 = fVarM2706d;
        }
        C0642q1.m3213O(obj, j10, fVarM2706d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0608f0
    /* JADX INFO: renamed from: c */
    public <L> List<L> mo2634c(Object obj, long j10) {
        C0662z.f fVarM2706d = m2706d(obj, j10);
        if (fVarM2706d.mo2599o()) {
            return fVarM2706d;
        }
        int size = fVarM2706d.size();
        C0662z.f fVarMo2620p = fVarM2706d.mo2620p(size == 0 ? 10 : size * 2);
        C0642q1.m3213O(obj, j10, fVarMo2620p);
        return fVarMo2620p;
    }
}
