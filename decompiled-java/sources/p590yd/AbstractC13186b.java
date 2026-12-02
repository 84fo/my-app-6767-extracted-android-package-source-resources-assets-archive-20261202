package p590yd;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: yd.b */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public abstract class AbstractC13186b implements Parcelable {
    public static final Parcelable.Creator<AbstractC13186b> CREATOR = new C13190f();

    /* JADX INFO: renamed from: a */
    public abstract PendingIntent mo50387a();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(mo50387a(), 0);
        parcel.writeInt(zzb() ? 1 : 0);
    }

    public abstract boolean zzb();
}
