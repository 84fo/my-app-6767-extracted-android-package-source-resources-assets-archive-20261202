package p380q9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p046cb.C1521a;
import p046cb.C1523c;
import p329o9.C9189w;

/* JADX INFO: renamed from: q9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10247a extends C1521a implements IInterface {
    public C10247a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    /* JADX INFO: renamed from: u2 */
    public final void m41075u2(C9189w c9189w) {
        Parcel parcelM8239r2 = m8239r2();
        C1523c.m8245c(parcelM8239r2, c9189w);
        m8241t2(1, parcelM8239r2);
    }
}
