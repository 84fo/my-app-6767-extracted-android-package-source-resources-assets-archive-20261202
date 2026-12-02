package p061d;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: d.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3488a extends IInterface {

    /* JADX INFO: renamed from: n */
    public static final String f15132n = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* JADX INFO: renamed from: d.a$a */
    public static abstract class a extends Binder implements InterfaceC3488a {

        /* JADX INFO: renamed from: d.a$a$a, reason: collision with other inner class name */
        public static class C14030a implements InterfaceC3488a {

            /* JADX INFO: renamed from: a */
            public IBinder f15133a;

            public C14030a(IBinder iBinder) {
                this.f15133a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15133a;
            }

            @Override // p061d.InterfaceC3488a
            /* JADX INFO: renamed from: g2 */
            public void mo18556g2(String str, int i10, String str2, Notification notification) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3488a.f15132n);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str2);
                    b.m18559b(parcelObtain, notification, 0);
                    this.f15133a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: r2 */
        public static InterfaceC3488a m18557r2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3488a.f15132n);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3488a)) ? new C14030a(iBinder) : (InterfaceC3488a) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: d.a$b */
    public static class b {
        /* JADX INFO: renamed from: b */
        public static <T extends Parcelable> void m18559b(Parcel parcel, T t8, int i10) {
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t8.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: g2 */
    void mo18556g2(String str, int i10, String str2, Notification notification);
}
