package p331ob;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2088o0;
import java.util.List;

/* JADX INFO: renamed from: ob.j5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9361j5 extends C2088o0 implements InterfaceC9395l5 {
    public C9361j5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // p331ob.InterfaceC9395l5
    /* JADX INFO: renamed from: D0 */
    public final void mo37971D0(List list) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeTypedList(list);
        m11023u2(2, parcelM11021s2);
    }
}
