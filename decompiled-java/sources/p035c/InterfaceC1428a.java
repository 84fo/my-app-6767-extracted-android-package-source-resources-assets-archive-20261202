package p035c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: c.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1428a extends IInterface {

    /* JADX INFO: renamed from: l */
    public static final String f5932l = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a */
    public static abstract class a extends Binder implements InterfaceC1428a {
        public a() {
            attachInterface(this, InterfaceC1428a.f5932l);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = InterfaceC1428a.f5932l;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    mo7683S1(parcel.readInt(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo7687n0(parcel.readString(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo7685f2((Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo7684d2(parcel.readString(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo7686h2(parcel.readInt(), (Uri) b.m7693c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo7682M = mo7682M(parcel.readString(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.m7694d(parcel2, bundleMo7682M, 1);
                    return true;
                case 8:
                    mo7681B1(parcel.readInt(), parcel.readInt(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 9:
                    mo7688q0((Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 10:
                    mo7680A(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 11:
                    mo7689t1((Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                case 12:
                    mo7690w1((Bundle) b.m7693c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    /* JADX INFO: renamed from: c.a$b */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m7693c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m7694d(Parcel parcel, T t8, int i10) {
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t8.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    void mo7680A(int i10, int i11, int i12, int i13, int i14, Bundle bundle);

    /* JADX INFO: renamed from: B1 */
    void mo7681B1(int i10, int i11, Bundle bundle);

    /* JADX INFO: renamed from: M */
    Bundle mo7682M(String str, Bundle bundle);

    /* JADX INFO: renamed from: S1 */
    void mo7683S1(int i10, Bundle bundle);

    /* JADX INFO: renamed from: d2 */
    void mo7684d2(String str, Bundle bundle);

    /* JADX INFO: renamed from: f2 */
    void mo7685f2(Bundle bundle);

    /* JADX INFO: renamed from: h2 */
    void mo7686h2(int i10, Uri uri, boolean z10, Bundle bundle);

    /* JADX INFO: renamed from: n0 */
    void mo7687n0(String str, Bundle bundle);

    /* JADX INFO: renamed from: q0 */
    void mo7688q0(Bundle bundle);

    /* JADX INFO: renamed from: t1 */
    void mo7689t1(Bundle bundle);

    /* JADX INFO: renamed from: w1 */
    void mo7690w1(Bundle bundle);
}
