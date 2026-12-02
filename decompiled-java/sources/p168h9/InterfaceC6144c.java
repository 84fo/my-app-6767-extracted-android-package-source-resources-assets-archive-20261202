package p168h9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import bb.BinderC1164d;
import bb.C1161a;
import bb.C1165e;
import p153g9.C5769a;
import p153g9.C5773e;

/* JADX INFO: renamed from: h9.c */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6144c extends IInterface {

    /* JADX INFO: renamed from: h9.c$a */
    public static abstract class a extends BinderC1164d implements InterfaceC6144c {

        /* JADX INFO: renamed from: h9.c$a$a, reason: collision with other inner class name */
        public static class C14107a extends C1161a implements InterfaceC6144c {
            public C14107a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService");
            }

            @Override // p168h9.InterfaceC6144c
            /* JADX INFO: renamed from: h0 */
            public void mo26712h0(@NonNull C5769a c5769a, @NonNull InterfaceC6142a interfaceC6142a) {
                Parcel parcelM6449r2 = m6449r2();
                C1165e.m6459b(parcelM6449r2, c5769a);
                C1165e.m6460c(parcelM6449r2, interfaceC6142a);
                m6450s2(3, parcelM6449r2);
            }

            @Override // p168h9.InterfaceC6144c
            /* JADX INFO: renamed from: r */
            public void mo26713r(@NonNull C5773e c5773e, @NonNull InterfaceC6143b interfaceC6143b) {
                Parcel parcelM6449r2 = m6449r2();
                C1165e.m6459b(parcelM6449r2, c5773e);
                C1165e.m6460c(parcelM6449r2, interfaceC6143b);
                m6450s2(2, parcelM6449r2);
            }
        }

        @NonNull
        /* JADX INFO: renamed from: u2 */
        public static InterfaceC6144c m26714u2(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC6144c ? (InterfaceC6144c) iInterfaceQueryLocalInterface : new C14107a(iBinder);
        }
    }

    /* JADX INFO: renamed from: h0 */
    void mo26712h0(@NonNull C5769a c5769a, @NonNull InterfaceC6142a interfaceC6142a);

    /* JADX INFO: renamed from: r */
    void mo26713r(@NonNull C5773e c5773e, @NonNull InterfaceC6143b interfaceC6143b);
}
