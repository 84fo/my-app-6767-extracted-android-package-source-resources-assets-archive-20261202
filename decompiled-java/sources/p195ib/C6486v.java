package p195ib;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ib.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6486v {

    /* JADX INFO: renamed from: a */
    public static final ClassLoader f25102a = C6486v.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static void m27625a(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public static <T extends Parcelable> T m27626b(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: c */
    public static void m27627c(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
