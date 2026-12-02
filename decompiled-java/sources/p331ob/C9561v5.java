package p331ob;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p329o9.AbstractC9132d;

/* JADX INFO: renamed from: ob.v5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9561v5 extends AbstractC9132d {
    public C9561v5(Context context, Looper looper, AbstractC9132d.a aVar, AbstractC9132d.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9345i5 ? (InterfaceC9345i5) iInterfaceQueryLocalInterface : new C9294f5(iBinder);
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.measurement.START";
    }
}
