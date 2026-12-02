package p195ib;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p292mb.AbstractBinderC8004n;
import p292mb.AbstractBinderC8007q;
import p292mb.InterfaceC8005o;
import p292mb.InterfaceC8008r;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ib.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6482r extends AbstractC9975a {
    public static final Parcelable.Creator<C6482r> CREATOR = new C6483s();

    /* JADX INFO: renamed from: f */
    public final int f25096f;

    /* JADX INFO: renamed from: g */
    public final C6480p f25097g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8008r f25098h;

    /* JADX INFO: renamed from: i */
    public final PendingIntent f25099i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC8005o f25100j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC6468d f25101k;

    public C6482r(int i10, C6480p c6480p, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f25096f = i10;
        this.f25097g = c6480p;
        InterfaceC6468d c6466c = null;
        this.f25098h = iBinder == null ? null : AbstractBinderC8007q.m32641s2(iBinder);
        this.f25099i = pendingIntent;
        this.f25100j = iBinder2 == null ? null : AbstractBinderC8004n.m32640s2(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c6466c = iInterfaceQueryLocalInterface instanceof InterfaceC6468d ? (InterfaceC6468d) iInterfaceQueryLocalInterface : new C6466c(iBinder3);
        }
        this.f25101k = c6466c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, mb.o] */
    /* JADX INFO: renamed from: A3 */
    public static C6482r m27623A3(InterfaceC8005o interfaceC8005o, InterfaceC6468d interfaceC6468d) {
        if (interfaceC6468d == null) {
            interfaceC6468d = null;
        }
        return new C6482r(2, null, null, null, interfaceC8005o, interfaceC6468d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, mb.r] */
    /* JADX INFO: renamed from: a */
    public static C6482r m27624a(InterfaceC8008r interfaceC8008r, InterfaceC6468d interfaceC6468d) {
        if (interfaceC6468d == null) {
            interfaceC6468d = null;
        }
        return new C6482r(2, null, interfaceC8008r, null, null, interfaceC6468d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f25096f);
        C9977c.m39931t(parcel, 2, this.f25097g, i10, false);
        InterfaceC8008r interfaceC8008r = this.f25098h;
        C9977c.m39924m(parcel, 3, interfaceC8008r == null ? null : interfaceC8008r.asBinder(), false);
        C9977c.m39931t(parcel, 4, this.f25099i, i10, false);
        InterfaceC8005o interfaceC8005o = this.f25100j;
        C9977c.m39924m(parcel, 5, interfaceC8005o == null ? null : interfaceC8005o.asBinder(), false);
        InterfaceC6468d interfaceC6468d = this.f25101k;
        C9977c.m39924m(parcel, 6, interfaceC6468d != null ? interfaceC6468d.asBinder() : null, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
