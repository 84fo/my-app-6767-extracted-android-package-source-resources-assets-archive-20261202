package p100ea;

import android.annotation.SuppressLint;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import p243ka.C7082e;

/* JADX INFO: renamed from: ea.f0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ParcelCreator"})
public final class C4136f0 extends C4153v implements InterfaceC4146o {

    /* JADX INFO: renamed from: d */
    public final C7082e f17136d;

    public C4136f0(DataHolder dataHolder, int i10, C7082e c7082e) {
        super(dataHolder, i10);
        this.f17136d = c7082e;
    }

    @Override // p100ea.InterfaceC4146o
    /* JADX INFO: renamed from: c0 */
    public final int mo20510c0() {
        return m20534q(this.f17136d.f27791H, -1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return C4132d0.m20507A3(this, obj);
    }

    @Override // p306n9.InterfaceC8655e
    public final /* synthetic */ InterfaceC4146o freeze() {
        return new C4132d0(this);
    }

    public final int hashCode() {
        return C4132d0.m20509a(this);
    }

    public final String toString() {
        return C4132d0.m20508B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C4134e0.m20511a(new C4132d0(this), parcel, i10);
    }

    @Override // p100ea.InterfaceC4146o
    public final String zza() {
        return m20533p(this.f17136d.f27792I, null);
    }

    @Override // p100ea.InterfaceC4146o
    public final String zzb() {
        return m20533p(this.f17136d.f27793J, null);
    }

    @Override // p100ea.InterfaceC4146o
    public final String zzc() {
        return m20533p(this.f17136d.f27794K, null);
    }
}
