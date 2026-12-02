package p035c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: c.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1429b extends IInterface {

    /* JADX INFO: renamed from: m */
    public static final String f5933m = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: c.b$a */
    public static abstract class a extends Binder implements InterfaceC1429b {

        /* JADX INFO: renamed from: c.b$a$a, reason: collision with other inner class name */
        public static class C13997a implements InterfaceC1429b {

            /* JADX INFO: renamed from: a */
            public IBinder f5934a;

            public C13997a(IBinder iBinder) {
                this.f5934a = iBinder;
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: B0 */
            public int mo7695B0(InterfaceC1428a interfaceC1428a, String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeStrongInterface(interfaceC1428a);
                    parcelObtain.writeString(str);
                    b.m7703b(parcelObtain, bundle, 0);
                    this.f5934a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: K */
            public boolean mo7696K(InterfaceC1428a interfaceC1428a) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeStrongInterface(interfaceC1428a);
                    this.f5934a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5934a;
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: m */
            public boolean mo7697m(InterfaceC1428a interfaceC1428a, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeStrongInterface(interfaceC1428a);
                    b.m7703b(parcelObtain, bundle, 0);
                    this.f5934a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: m2 */
            public boolean mo7698m2(InterfaceC1428a interfaceC1428a, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeStrongInterface(interfaceC1428a);
                    b.m7703b(parcelObtain, uri, 0);
                    b.m7703b(parcelObtain, bundle, 0);
                    this.f5934a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: p1 */
            public boolean mo7699p1(long j10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeLong(j10);
                    this.f5934a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p035c.InterfaceC1429b
            /* JADX INFO: renamed from: r1 */
            public boolean mo7700r1(InterfaceC1428a interfaceC1428a, Uri uri) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1429b.f5933m);
                    parcelObtain.writeStrongInterface(interfaceC1428a);
                    b.m7703b(parcelObtain, uri, 0);
                    this.f5934a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: r2 */
        public static InterfaceC1429b m7701r2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1429b.f5933m);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1429b)) ? new C13997a(iBinder) : (InterfaceC1429b) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: c.b$b */
    public static class b {
        /* JADX INFO: renamed from: b */
        public static <T extends Parcelable> void m7703b(Parcel parcel, T t8, int i10) {
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t8.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    int mo7695B0(InterfaceC1428a interfaceC1428a, String str, Bundle bundle);

    /* JADX INFO: renamed from: K */
    boolean mo7696K(InterfaceC1428a interfaceC1428a);

    /* JADX INFO: renamed from: m */
    boolean mo7697m(InterfaceC1428a interfaceC1428a, Bundle bundle);

    /* JADX INFO: renamed from: m2 */
    boolean mo7698m2(InterfaceC1428a interfaceC1428a, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: p1 */
    boolean mo7699p1(long j10);

    /* JADX INFO: renamed from: r1 */
    boolean mo7700r1(InterfaceC1428a interfaceC1428a, Uri uri);
}
