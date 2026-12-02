package p195ib;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p292mb.BinderC8001k;
import p292mb.InterfaceC8002l;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ib.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6463a0 extends AbstractC9975a {
    public static final Parcelable.Creator<C6463a0> CREATOR = new C6465b0();

    /* JADX INFO: renamed from: f */
    public final int f25068f;

    /* JADX INFO: renamed from: g */
    public final C6489y f25069g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8002l f25070h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC6468d f25071i;

    public C6463a0(int i10, C6489y c6489y, IBinder iBinder, IBinder iBinder2) {
        this.f25068f = i10;
        this.f25069g = c6489y;
        InterfaceC6468d c6466c = null;
        this.f25070h = iBinder == null ? null : BinderC8001k.m32639s2(iBinder);
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c6466c = iInterfaceQueryLocalInterface instanceof InterfaceC6468d ? (InterfaceC6468d) iInterfaceQueryLocalInterface : new C6466c(iBinder2);
        }
        this.f25071i = c6466c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f25068f);
        C9977c.m39931t(parcel, 2, this.f25069g, i10, false);
        InterfaceC8002l interfaceC8002l = this.f25070h;
        C9977c.m39924m(parcel, 3, interfaceC8002l == null ? null : interfaceC8002l.asBinder(), false);
        InterfaceC6468d interfaceC6468d = this.f25071i;
        C9977c.m39924m(parcel, 4, interfaceC6468d != null ? interfaceC6468d.asBinder() : null, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
