package p329o9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import p242k9.C7038b;

/* JADX INFO: renamed from: o9.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9149i1 extends AbstractC9187v0 {

    /* JADX INFO: renamed from: g */
    public final IBinder f34884g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC9132d f34885h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9149i1(AbstractC9132d abstractC9132d, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC9132d, i10, bundle);
        Objects.requireNonNull(abstractC9132d);
        this.f34885h = abstractC9132d;
        this.f34884g = iBinder;
    }

    @Override // p329o9.AbstractC9187v0
    /* JADX INFO: renamed from: e */
    public final boolean mo37450e() {
        try {
            IBinder iBinder = this.f34884g;
            C9177s.m37507l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC9132d abstractC9132d = this.f34885h;
            if (!abstractC9132d.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = abstractC9132d.getServiceDescriptor();
                StringBuilder sb2 = new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb2.append("service descriptor mismatch: ");
                sb2.append(serviceDescriptor);
                sb2.append(" vs. ");
                sb2.append(interfaceDescriptor);
                Log.w("GmsClient", sb2.toString());
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = abstractC9132d.createServiceInterface(this.f34884g);
            if (iInterfaceCreateServiceInterface == null || !(abstractC9132d.zze(2, 4, iInterfaceCreateServiceInterface) || abstractC9132d.zze(3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            abstractC9132d.zzn(null);
            AbstractC9132d.a aVarZzk = abstractC9132d.zzk();
            Bundle connectionHint = abstractC9132d.getConnectionHint();
            if (aVarZzk == null) {
                return true;
            }
            abstractC9132d.zzk().onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p329o9.AbstractC9187v0
    /* JADX INFO: renamed from: f */
    public final void mo37451f(C7038b c7038b) {
        AbstractC9132d abstractC9132d = this.f34885h;
        if (abstractC9132d.zzl() != null) {
            abstractC9132d.zzl().onConnectionFailed(c7038b);
        }
        abstractC9132d.onConnectionFailed(c7038b);
    }
}
