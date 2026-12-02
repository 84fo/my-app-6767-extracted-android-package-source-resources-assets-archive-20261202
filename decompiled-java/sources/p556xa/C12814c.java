package p556xa;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: xa.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12814c {

    /* JADX INFO: renamed from: a */
    public static final ClassLoader f47048a = C12814c.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static <T extends Parcelable> T m49096a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m49097b(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m49098c(Parcel parcel, IInterface iInterface) {
        parcel.writeStrongBinder(iInterface);
    }
}
