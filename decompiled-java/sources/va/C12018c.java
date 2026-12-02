package va;

import android.os.Parcel;

/* JADX INFO: renamed from: va.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12018c {

    /* JADX INFO: renamed from: a */
    public static final ClassLoader f44033a = C12018c.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static void m46579a(Parcel parcel, boolean z10) {
        parcel.writeInt(1);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46580b(Parcel parcel) {
        return parcel.readInt() != 0;
    }
}
