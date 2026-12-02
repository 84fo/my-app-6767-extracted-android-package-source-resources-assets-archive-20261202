package p099e9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.mlkit.common.MlKitException;
import za.C13765a;
import za.C13792t;

/* JADX INFO: renamed from: e9.u */
/* JADX INFO: loaded from: classes.dex */
public final class C4120u extends C13765a implements IInterface {
    public C4120u(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m20495t2(InterfaceC4119t interfaceC4119t, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC4119t);
        C13792t.m52313c(parcelM52297r2, googleSignInOptions);
        m52298s2(103, parcelM52297r2);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m20496u2(InterfaceC4119t interfaceC4119t, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC4119t);
        C13792t.m52313c(parcelM52297r2, googleSignInOptions);
        m52298s2(MlKitException.MODEL_HASH_MISMATCH, parcelM52297r2);
    }
}
