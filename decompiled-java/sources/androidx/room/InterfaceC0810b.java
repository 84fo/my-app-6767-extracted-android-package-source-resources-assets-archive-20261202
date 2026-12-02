package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0810b extends IInterface {

    /* JADX INFO: renamed from: k */
    public static final String f3697k = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* JADX INFO: renamed from: androidx.room.b$a */
    public static abstract class a extends Binder implements InterfaceC0810b {

        /* JADX INFO: renamed from: androidx.room.b$a$a, reason: collision with other inner class name */
        public static class C13991a implements InterfaceC0810b {

            /* JADX INFO: renamed from: a */
            public IBinder f3698a;

            public C13991a(IBinder iBinder) {
                this.f3698a = iBinder;
            }

            @Override // androidx.room.InterfaceC0810b
            /* JADX INFO: renamed from: J0 */
            public void mo4836J0(int i10, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0810b.f3697k);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f3698a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3698a;
            }

            @Override // androidx.room.InterfaceC0810b
            /* JADX INFO: renamed from: i1 */
            public int mo4837i1(InterfaceC0809a interfaceC0809a, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0810b.f3697k);
                    parcelObtain.writeStrongInterface(interfaceC0809a);
                    parcelObtain.writeString(str);
                    this.f3698a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC0810b
            /* JADX INFO: renamed from: n2 */
            public void mo4838n2(InterfaceC0809a interfaceC0809a, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0810b.f3697k);
                    parcelObtain.writeStrongInterface(interfaceC0809a);
                    parcelObtain.writeInt(i10);
                    this.f3698a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC0810b.f3697k);
        }

        /* JADX INFO: renamed from: r2 */
        public static InterfaceC0810b m4842r2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0810b.f3697k);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0810b)) ? new C13991a(iBinder) : (InterfaceC0810b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = InterfaceC0810b.f3697k;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 1) {
                int iMo4837i1 = mo4837i1(InterfaceC0809a.a.m4841r2(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo4837i1);
            } else if (i10 == 2) {
                mo4838n2(InterfaceC0809a.a.m4841r2(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                mo4836J0(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: J0 */
    void mo4836J0(int i10, String[] strArr);

    /* JADX INFO: renamed from: i1 */
    int mo4837i1(InterfaceC0809a interfaceC0809a, String str);

    /* JADX INFO: renamed from: n2 */
    void mo4838n2(InterfaceC0809a interfaceC0809a, int i10);
}
