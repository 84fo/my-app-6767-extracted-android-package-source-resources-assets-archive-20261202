package p585y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: y7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13168c {
    static {
        C13168c.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static <T extends Parcelable> T m50376a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m50377b(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
