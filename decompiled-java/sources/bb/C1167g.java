package bb;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p242k9.C7042d;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: bb.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1167g extends AbstractC9147i {
    public C1167g(Context context, Looper looper, C9138f c9138f, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 258, c9138f, interfaceC7918e, interfaceC7945n);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        return iInterfaceQueryLocalInterface instanceof C1168h ? (C1168h) iInterfaceQueryLocalInterface : new C1168h(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return C1163c.f4887l;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.blockstore.service.START";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
