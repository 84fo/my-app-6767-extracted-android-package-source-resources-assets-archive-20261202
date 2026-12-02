package p214j9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: j9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6793j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new C6795l(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C6795l[i10];
    }
}
