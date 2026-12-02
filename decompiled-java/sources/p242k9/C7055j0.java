package p242k9;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import p329o9.AbstractBinderC9194x1;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p617z9.BinderC13763b;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: k9.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7055j0 extends AbstractC9975a {
    public static final Parcelable.Creator<C7055j0> CREATOR = new C7057k0();

    /* JADX INFO: renamed from: f */
    public final String f27755f;

    /* JADX INFO: renamed from: g */
    public final AbstractBinderC7077z f27756g;

    /* JADX INFO: renamed from: h */
    public final boolean f27757h;

    /* JADX INFO: renamed from: i */
    public final boolean f27758i;

    public C7055j0(String str, AbstractBinderC7077z abstractBinderC7077z, boolean z10, boolean z11) {
        this.f27755f = str;
        this.f27756g = abstractBinderC7077z;
        this.f27757h = z10;
        this.f27758i = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f27755f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        AbstractBinderC7077z abstractBinderC7077z = this.f27756g;
        if (abstractBinderC7077z == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            abstractBinderC7077z = null;
        }
        C9977c.m39924m(parcel, 2, abstractBinderC7077z, false);
        C9977c.m39914c(parcel, 3, this.f27757h);
        C9977c.m39914c(parcel, 4, this.f27758i);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C7055j0(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f27755f = str;
        BinderC7037a0 binderC7037a0 = null;
        if (iBinder != null) {
            try {
                InterfaceC13762a interfaceC13762aZzd = AbstractBinderC9194x1.m37542s2(iBinder).zzd();
                byte[] bArr = interfaceC13762aZzd == null ? null : (byte[]) BinderC13763b.m52295t2(interfaceC13762aZzd);
                if (bArr != null) {
                    binderC7037a0 = new BinderC7037a0(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f27756g = binderC7037a0;
        this.f27757h = z10;
        this.f27758i = z11;
    }
}
