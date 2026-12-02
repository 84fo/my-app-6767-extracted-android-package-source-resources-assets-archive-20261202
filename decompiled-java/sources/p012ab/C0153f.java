package p012ab;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: ab.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0153f extends C0148a implements IInterface {
    public C0153f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m448t2(InterfaceC0155h interfaceC0155h) {
        Parcel parcelM441r2 = m441r2();
        C0152e.m447c(parcelM441r2, interfaceC0155h);
        m442s2(1, parcelM441r2);
    }
}
