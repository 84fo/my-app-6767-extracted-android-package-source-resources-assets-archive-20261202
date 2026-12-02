package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.ee */
/* JADX INFO: loaded from: classes.dex */
public final class C9286ee extends AbstractC9975a {
    public static final Parcelable.Creator<C9286ee> CREATOR = new C9303fe();

    /* JADX INFO: renamed from: f */
    public final List f35309f;

    public C9286ee(List list) {
        this.f35309f = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f35309f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, list, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
