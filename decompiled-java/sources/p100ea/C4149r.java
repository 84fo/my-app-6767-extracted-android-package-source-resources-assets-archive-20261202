package p100ea;

import android.annotation.SuppressLint;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import p243ka.C7082e;

/* JADX INFO: renamed from: ea.r */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ParcelCreator"})
public final class C4149r extends C4153v implements InterfaceC4131d {

    /* JADX INFO: renamed from: d */
    public final C7082e f17150d;

    public C4149r(DataHolder dataHolder, int i10, C7082e c7082e) {
        super(dataHolder, i10);
        this.f17150d = c7082e;
    }

    @Override // p100ea.InterfaceC4131d
    /* JADX INFO: renamed from: C1 */
    public final int mo20506C1() {
        return m20534q(this.f17150d.f27795L, 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return C4147p.m20528A3(this, obj);
    }

    @Override // p306n9.InterfaceC8655e
    public final /* synthetic */ InterfaceC4131d freeze() {
        return new C4147p(this);
    }

    public final int hashCode() {
        return C4147p.m20530a(this);
    }

    public final String toString() {
        return C4147p.m20529B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C4148q.m20531a(new C4147p(this), parcel, i10);
    }

    public final boolean zza() {
        String str = this.f17150d.f27795L;
        return m35591k(str) && !m35592l(str);
    }
}
