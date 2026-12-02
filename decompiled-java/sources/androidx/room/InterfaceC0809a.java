package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0809a extends IInterface {

    /* JADX INFO: renamed from: j */
    public static final String f3695j = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', '.');

    /* JADX INFO: renamed from: androidx.room.a$a */
    public static abstract class a extends Binder implements InterfaceC0809a {

        /* JADX INFO: renamed from: androidx.room.a$a$a, reason: collision with other inner class name */
        public static class C13990a implements InterfaceC0809a {

            /* JADX INFO: renamed from: a */
            public IBinder f3696a;

            public C13990a(IBinder iBinder) {
                this.f3696a = iBinder;
            }

            @Override // androidx.room.InterfaceC0809a
            /* JADX INFO: renamed from: C */
            public void mo4840C(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0809a.f3695j);
                    parcelObtain.writeStringArray(strArr);
                    this.f3696a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3696a;
            }
        }

        public a() {
            attachInterface(this, InterfaceC0809a.f3695j);
        }

        /* JADX INFO: renamed from: r2 */
        public static InterfaceC0809a m4841r2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0809a.f3695j);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0809a)) ? new C13990a(iBinder) : (InterfaceC0809a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = InterfaceC0809a.f3695j;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            mo4840C(parcel.createStringArray());
            return true;
        }
    }

    /* JADX INFO: renamed from: C */
    void mo4840C(String[] strArr);
}
