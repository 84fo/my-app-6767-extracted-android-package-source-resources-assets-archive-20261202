package de;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: renamed from: de.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3733i0 extends C3728g1 implements InterfaceC3739k0 {
    public C3733i0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // de.InterfaceC3739k0
    /* JADX INFO: renamed from: V0 */
    public final void mo19327V0(String str, List list, Bundle bundle, InterfaceC3745m0 interfaceC3745m0) {
        Parcel parcelM19324r2 = m19324r2();
        parcelM19324r2.writeString(str);
        parcelM19324r2.writeTypedList(list);
        C3734i1.m19332c(parcelM19324r2, bundle);
        parcelM19324r2.writeStrongBinder(interfaceC3745m0);
        m19325s2(7, parcelM19324r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // de.InterfaceC3739k0
    /* JADX INFO: renamed from: l0 */
    public final void mo19328l0(String str, List list, Bundle bundle, InterfaceC3745m0 interfaceC3745m0) {
        Parcel parcelM19324r2 = m19324r2();
        parcelM19324r2.writeString(str);
        parcelM19324r2.writeTypedList(list);
        C3734i1.m19332c(parcelM19324r2, bundle);
        parcelM19324r2.writeStrongBinder(interfaceC3745m0);
        m19325s2(2, parcelM19324r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // de.InterfaceC3739k0
    /* JADX INFO: renamed from: u1 */
    public final void mo19329u1(String str, List list, Bundle bundle, InterfaceC3745m0 interfaceC3745m0) {
        Parcel parcelM19324r2 = m19324r2();
        parcelM19324r2.writeString(str);
        parcelM19324r2.writeTypedList(list);
        C3734i1.m19332c(parcelM19324r2, bundle);
        parcelM19324r2.writeStrongBinder(interfaceC3745m0);
        m19325s2(8, parcelM19324r2);
    }
}
