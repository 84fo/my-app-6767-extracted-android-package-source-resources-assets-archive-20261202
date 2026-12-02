package p099e9;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import p268l9.AbstractC7487h;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import za.C13790r;

/* JADX INFO: renamed from: e9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4108i extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final GoogleSignInOptions f17117e;

    public C4108i(Context context, Looper looper, C9138f c9138f, GoogleSignInOptions googleSignInOptions, AbstractC7487h.a aVar, AbstractC7487h.b bVar) {
        super(context, looper, 91, c9138f, aVar, bVar);
        GoogleSignInOptions.C1803a c1803a = googleSignInOptions != null ? new GoogleSignInOptions.C1803a(googleSignInOptions) : new GoogleSignInOptions.C1803a();
        c1803a.m9732e(C13790r.m52310a());
        if (!c9138f.m37407d().isEmpty()) {
            Iterator<Scope> it = c9138f.m37407d().iterator();
            while (it.hasNext()) {
                c1803a.m9731d(it.next(), new Scope[0]);
            }
        }
        this.f17117e = c1803a.m9728a();
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C4120u ? (C4120u) iInterfaceQueryLocalInterface : new C4120u(iBinder);
    }

    /* JADX INFO: renamed from: g */
    public final GoogleSignInOptions m20484g() {
        return this.f17117e;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
