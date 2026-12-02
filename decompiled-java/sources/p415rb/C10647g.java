package p415rb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p046cb.C1521a;
import p046cb.C1523c;

/* JADX INFO: renamed from: rb.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10647g extends C1521a implements IInterface {
    public C10647g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    /* JADX INFO: renamed from: u2 */
    public final void m42025u2(C10650j c10650j, InterfaceC10646f interfaceC10646f) {
        Parcel parcelM8239r2 = m8239r2();
        C1523c.m8245c(parcelM8239r2, c10650j);
        C1523c.m8246d(parcelM8239r2, interfaceC10646f);
        m8240s2(12, parcelM8239r2);
    }
}
