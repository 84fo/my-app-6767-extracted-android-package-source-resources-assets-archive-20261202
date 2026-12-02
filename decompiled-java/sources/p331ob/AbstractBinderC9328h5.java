package p331ob;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import backtraceio.library.services.BacktraceMetrics;
import com.google.android.gms.internal.measurement.BinderC2106p0;
import com.google.android.gms.internal.measurement.C2124q0;
import com.google.mlkit.common.MlKitException;
import java.util.List;

/* JADX INFO: renamed from: ob.h5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9328h5 extends BinderC2106p0 implements InterfaceC9345i5 {
    public AbstractBinderC9328h5() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC2106p0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo10092r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        InterfaceC9446o5 c9412m5 = null;
        InterfaceC9395l5 c9361j5 = null;
        switch (i10) {
            case 1:
                C9340i0 c9340i0 = (C9340i0) C2124q0.m11083b(parcel, C9340i0.CREATOR);
                C9338hf c9338hf = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37741y1(c9340i0, c9338hf);
                parcel2.writeNoException();
                return true;
            case 2:
                C9236bf c9236bf = (C9236bf) C2124q0.m11083b(parcel, C9236bf.CREATOR);
                C9338hf c9338hf2 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37721G(c9236bf, c9338hf2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                C9338hf c9338hf3 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37733i0(c9338hf3);
                parcel2.writeNoException();
                return true;
            case 5:
                C9340i0 c9340i1 = (C9340i0) C2124q0.m11083b(parcel, C9340i0.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                C2124q0.m11087f(parcel);
                mo37963X0(c9340i1, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                C9338hf c9338hf4 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37723H0(c9338hf4);
                parcel2.writeNoException();
                return true;
            case 7:
                C9338hf c9338hf5 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                boolean zM11082a = C2124q0.m11082a(parcel);
                C2124q0.m11087f(parcel);
                List listMo37965p2 = mo37965p2(c9338hf5, zM11082a);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37965p2);
                return true;
            case 9:
                C9340i0 c9340i2 = (C9340i0) C2124q0.m11083b(parcel, C9340i0.CREATOR);
                String string3 = parcel.readString();
                C2124q0.m11087f(parcel);
                byte[] bArrMo37728V1 = mo37728V1(c9340i2, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo37728V1);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                C2124q0.m11087f(parcel);
                mo37732d1(j10, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                C9338hf c9338hf6 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                String strMo37730Y0 = mo37730Y0(c9338hf6);
                parcel2.writeNoException();
                parcel2.writeString(strMo37730Y0);
                return true;
            case 12:
                C9339i c9339i = (C9339i) C2124q0.m11083b(parcel, C9339i.CREATOR);
                C9338hf c9338hf7 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37720F1(c9339i, c9338hf7);
                parcel2.writeNoException();
                return true;
            case 13:
                C9339i c9339i2 = (C9339i) C2124q0.m11083b(parcel, C9339i.CREATOR);
                C2124q0.m11087f(parcel);
                mo37964a0(c9339i2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM11082a2 = C2124q0.m11082a(parcel);
                C9338hf c9338hf8 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                List listMo37739x1 = mo37739x1(string7, string8, zM11082a2, c9338hf8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37739x1);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zM11082a3 = C2124q0.m11082a(parcel);
                C2124q0.m11087f(parcel);
                List listMo37735o = mo37735o(string9, string10, string11, zM11082a3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37735o);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                C9338hf c9338hf9 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                List listMo37734l1 = mo37734l1(string12, string13, c9338hf9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37734l1);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                C2124q0.m11087f(parcel);
                List listMo37725L = mo37725L(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37725L);
                return true;
            case MlKitException.UNSUPPORTED /* 18 */:
                C9338hf c9338hf10 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37738v(c9338hf10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                C9338hf c9338hf11 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37726L1(bundle, c9338hf11);
                parcel2.writeNoException();
                return true;
            case 20:
                C9338hf c9338hf12 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37727O(c9338hf12);
                parcel2.writeNoException();
                return true;
            case 21:
                C9338hf c9338hf13 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                C9457p c9457pMo37729Y = mo37729Y(c9338hf13);
                parcel2.writeNoException();
                if (c9457pMo37729Y == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    c9457pMo37729Y.writeToParcel(parcel2, 1);
                }
                return true;
            case 24:
                C9338hf c9338hf14 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                Bundle bundle2 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                C2124q0.m11087f(parcel);
                List listMo37962R = mo37962R(c9338hf14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo37962R);
                return true;
            case 25:
                C9338hf c9338hf15 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37737t0(c9338hf15);
                parcel2.writeNoException();
                return true;
            case 26:
                C9338hf c9338hf16 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37724I0(c9338hf16);
                parcel2.writeNoException();
                return true;
            case 27:
                C9338hf c9338hf17 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C2124q0.m11087f(parcel);
                mo37736q(c9338hf17);
                parcel2.writeNoException();
                return true;
            case 29:
                C9338hf c9338hf18 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C9252ce c9252ce = (C9252ce) C2124q0.m11083b(parcel, C9252ce.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c9412m5 = iInterfaceQueryLocalInterface instanceof InterfaceC9446o5 ? (InterfaceC9446o5) iInterfaceQueryLocalInterface : new C9412m5(strongBinder);
                }
                C2124q0.m11087f(parcel);
                mo37740y(c9338hf18, c9252ce, c9412m5);
                parcel2.writeNoException();
                return true;
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                C9338hf c9338hf19 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                C9305g c9305g = (C9305g) C2124q0.m11083b(parcel, C9305g.CREATOR);
                C2124q0.m11087f(parcel);
                mo37731d0(c9338hf19, c9305g);
                parcel2.writeNoException();
                return true;
            case 31:
                C9338hf c9338hf20 = (C9338hf) C2124q0.m11083b(parcel, C9338hf.CREATOR);
                Bundle bundle3 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c9361j5 = iInterfaceQueryLocalInterface2 instanceof InterfaceC9395l5 ? (InterfaceC9395l5) iInterfaceQueryLocalInterface2 : new C9361j5(strongBinder2);
                }
                C2124q0.m11087f(parcel);
                mo37722H(c9338hf20, bundle3, c9361j5);
                parcel2.writeNoException();
                return true;
        }
    }
}
