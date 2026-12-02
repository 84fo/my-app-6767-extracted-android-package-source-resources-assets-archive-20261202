package p415rb;

import android.os.Parcel;
import p046cb.BinderC1522b;
import p046cb.C1523c;

/* JADX INFO: renamed from: rb.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC10645e extends BinderC1522b implements InterfaceC10646f {
    public AbstractBinderC10645e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // p046cb.BinderC1522b
    /* JADX INFO: renamed from: r2 */
    public final boolean mo8242r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                C1523c.m8244b(parcel);
                break;
            case 4:
                C1523c.m8244b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                C1523c.m8244b(parcel);
                break;
            case 7:
                C1523c.m8244b(parcel);
                break;
            case 8:
                C10652l c10652l = (C10652l) C1523c.m8243a(parcel, C10652l.CREATOR);
                C1523c.m8244b(parcel);
                mo32478o0(c10652l);
                break;
            case 9:
                C1523c.m8244b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
