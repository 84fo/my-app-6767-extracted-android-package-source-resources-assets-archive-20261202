package gb;

import com.google.android.gms.tasks.Task;
import p100ea.C4129c;
import p100ea.InterfaceC4137g;

/* JADX INFO: renamed from: gb.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5840p0 implements InterfaceC4137g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5833n f22906a;

    /* JADX INFO: renamed from: b */
    public final C5813i f22907b;

    public C5840p0(InterfaceC5833n interfaceC5833n, C5813i c5813i) {
        this.f22906a = interfaceC5833n;
        this.f22907b = c5813i;
    }

    @Override // p100ea.InterfaceC4137g
    /* JADX INFO: renamed from: a */
    public final Task<C4129c> mo20515a() {
        return this.f22906a.zzc();
    }
}
