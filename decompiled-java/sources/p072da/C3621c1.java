package p072da;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: da.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3621c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return C3612a0.a.m19110a(parcel.readString());
        } catch (C3612a0.b e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3612a0.a[i10];
    }
}
