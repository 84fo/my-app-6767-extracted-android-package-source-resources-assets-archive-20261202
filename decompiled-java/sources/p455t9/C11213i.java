package p455t9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p046cb.C1521a;
import p046cb.C1523c;
import p291m9.InterfaceC7924g;

/* JADX INFO: renamed from: t9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C11213i extends C1521a implements IInterface {
    public C11213i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    /* JADX INFO: renamed from: u2 */
    public final void m44142u2(InterfaceC11212h interfaceC11212h, C11205a c11205a) {
        Parcel parcelM8239r2 = m8239r2();
        C1523c.m8246d(parcelM8239r2, interfaceC11212h);
        C1523c.m8245c(parcelM8239r2, c11205a);
        m8240s2(1, parcelM8239r2);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m44143v2(InterfaceC11212h interfaceC11212h, C11205a c11205a, InterfaceC11215k interfaceC11215k) {
        Parcel parcelM8239r2 = m8239r2();
        C1523c.m8246d(parcelM8239r2, interfaceC11212h);
        C1523c.m8245c(parcelM8239r2, c11205a);
        C1523c.m8246d(parcelM8239r2, interfaceC11215k);
        m8240s2(2, parcelM8239r2);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m44144w2(InterfaceC7924g interfaceC7924g, InterfaceC11215k interfaceC11215k) {
        Parcel parcelM8239r2 = m8239r2();
        C1523c.m8246d(parcelM8239r2, interfaceC7924g);
        C1523c.m8246d(parcelM8239r2, interfaceC11215k);
        m8240s2(6, parcelM8239r2);
    }
}
