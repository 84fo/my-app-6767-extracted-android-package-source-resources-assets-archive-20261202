package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.ce */
/* JADX INFO: loaded from: classes.dex */
public final class C9252ce extends AbstractC9975a {
    public static final Parcelable.Creator<C9252ce> CREATOR = new C9269de();

    /* JADX INFO: renamed from: f */
    public final List f35101f;

    public C9252ce(List list) {
        this.f35101f = list;
    }

    /* JADX INFO: renamed from: a */
    public static C9252ce m37685a(EnumC9283eb... enumC9283ebArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(enumC9283ebArr[0].zza()));
        return new C9252ce(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f35101f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39927p(parcel, 1, list, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
