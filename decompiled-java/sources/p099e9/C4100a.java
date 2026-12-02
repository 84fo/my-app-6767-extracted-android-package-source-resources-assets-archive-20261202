package p099e9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: e9.a */
/* JADX INFO: loaded from: classes.dex */
public class C4100a extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C4100a> CREATOR = new C4103d();

    /* JADX INFO: renamed from: f */
    public final int f17104f;

    /* JADX INFO: renamed from: g */
    public int f17105g;

    /* JADX INFO: renamed from: h */
    public Bundle f17106h;

    public C4100a(int i10, int i11, Bundle bundle) {
        this.f17104f = i10;
        this.f17105g = i11;
        this.f17106h = bundle;
    }

    public int getType() {
        return this.f17105g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f17104f);
        C9977c.m39925n(parcel, 2, getType());
        C9977c.m39917f(parcel, 3, this.f17106h, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
