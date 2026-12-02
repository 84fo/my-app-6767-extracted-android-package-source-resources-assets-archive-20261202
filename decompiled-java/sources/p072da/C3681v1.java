package p072da;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: da.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3681v1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return C3649l.m19163a(parcel.readInt());
        } catch (C3649l.a e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3649l[i10];
    }
}
