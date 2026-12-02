package p047ce;

import de.InterfaceC3779y0;
import java.io.File;
import p130fe.C5164d;

/* JADX INFO: renamed from: ce.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C1557l implements InterfaceC3779y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3779y0 f6470a;

    public C1557l(InterfaceC3779y0 interfaceC3779y0) {
        this.f6470a = interfaceC3779y0;
    }

    @Override // de.InterfaceC3779y0
    public final /* bridge */ /* synthetic */ Object zza() {
        File file = (File) this.f6470a.zza();
        if (file == null) {
            return null;
        }
        return C5164d.m24109a(file);
    }
}
