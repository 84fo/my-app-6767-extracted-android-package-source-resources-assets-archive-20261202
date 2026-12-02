package p502vd;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManager;
import ge.C5875a0;
import ge.C5923y;
import ge.InterfaceC5882d0;
import ge.InterfaceC5925z;

/* JADX INFO: renamed from: vd.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12061l1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5882d0 f44080a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5882d0 f44081b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5882d0 f44082c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC5882d0 f44083d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5882d0 f44084e;

    public /* synthetic */ C12061l1(Context context, C12058k1 c12058k1) {
        InterfaceC5925z interfaceC5925zM26073b = C5875a0.m26073b(context);
        this.f44080a = interfaceC5925zM26073b;
        InterfaceC5882d0 interfaceC5882d0M26150b = C5923y.m26150b(C12044g.f44051a);
        this.f44081b = interfaceC5882d0M26150b;
        C12085u c12085u = new C12085u(interfaceC5925zM26073b, C12040e1.f44047a);
        this.f44082c = c12085u;
        InterfaceC5882d0 interfaceC5882d0M26150b2 = C5923y.m26150b(new C12068o(interfaceC5925zM26073b, interfaceC5882d0M26150b, c12085u, C12040e1.f44047a));
        this.f44083d = interfaceC5882d0M26150b2;
        this.f44084e = C5923y.m26150b(new C12041f(interfaceC5882d0M26150b2));
    }

    /* JADX INFO: renamed from: a */
    public final IntegrityManager m46623a() {
        return (IntegrityManager) this.f44084e.mo26074a();
    }
}
