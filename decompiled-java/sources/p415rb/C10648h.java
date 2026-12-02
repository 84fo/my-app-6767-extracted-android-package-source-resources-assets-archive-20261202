package p415rb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;
import p268l9.InterfaceC7495p;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: rb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10648h extends AbstractC9975a implements InterfaceC7495p {
    public static final Parcelable.Creator<C10648h> CREATOR = new C10649i();

    /* JADX INFO: renamed from: f */
    public final List f39649f;

    /* JADX INFO: renamed from: g */
    public final String f39650g;

    public C10648h(List list, String str) {
        this.f39649f = list;
        this.f39650g = str;
    }

    @Override // p268l9.InterfaceC7495p
    /* JADX INFO: renamed from: n */
    public final Status mo9750n() {
        return this.f39650g != null ? Status.f7975k : Status.f7979o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f39649f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39935x(parcel, 1, list, false);
        C9977c.m39933v(parcel, 2, this.f39650g, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
