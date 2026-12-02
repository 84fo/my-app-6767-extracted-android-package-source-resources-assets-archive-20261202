package p037c1;

import android.hardware.camera2.params.SessionConfiguration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: c1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1436a implements InterfaceC1439d {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1439d> f5937a;

    public C1436a(List<InterfaceC1439d> list) {
        this.f5937a = list;
    }

    @Override // p037c1.InterfaceC1439d
    /* JADX INFO: renamed from: a */
    public InterfaceC1439d.a mo7714a(SessionConfiguration sessionConfiguration) {
        Iterator<InterfaceC1439d> it = this.f5937a.iterator();
        while (it.hasNext()) {
            InterfaceC1439d.a aVarMo7714a = it.next().mo7714a(sessionConfiguration);
            if (aVarMo7714a.m7717a() != 0) {
                return aVarMo7714a;
            }
        }
        return new InterfaceC1439d.a(0, 0, 0L);
    }
}
