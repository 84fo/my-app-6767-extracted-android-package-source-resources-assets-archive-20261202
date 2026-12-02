package ua;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import p170hb.BinderC6174b;
import p170hb.C6173a;
import p170hb.C6175c;
import p268l9.C7482c;
import p456ta.C11248k;
import p456ta.C11257o0;

/* JADX INFO: renamed from: ua.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC11677b extends IInterface {

    /* JADX INFO: renamed from: ua.b$a */
    public static abstract class a extends BinderC6174b implements InterfaceC11677b {

        /* JADX INFO: renamed from: ua.b$a$a, reason: collision with other inner class name */
        public static class C14236a extends C6173a implements InterfaceC11677b {
            public C14236a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
            }

            @Override // ua.InterfaceC11677b
            /* JADX INFO: renamed from: I */
            public void mo45277I(@NonNull InterfaceC11676a interfaceC11676a, @NonNull C11257o0 c11257o0, @NonNull C7482c c7482c) {
                Parcel parcelM26784r2 = m26784r2();
                C6175c.m26791c(parcelM26784r2, interfaceC11676a);
                C6175c.m26790b(parcelM26784r2, c11257o0);
                C6175c.m26790b(parcelM26784r2, c7482c);
                m26785s2(10, parcelM26784r2);
            }

            @Override // ua.InterfaceC11677b
            /* JADX INFO: renamed from: q1 */
            public void mo45278q1(@NonNull InterfaceC11676a interfaceC11676a, @NonNull C11248k c11248k, @NonNull C7482c c7482c) {
                Parcel parcelM26784r2 = m26784r2();
                C6175c.m26791c(parcelM26784r2, interfaceC11676a);
                C6175c.m26790b(parcelM26784r2, c11248k);
                C6175c.m26790b(parcelM26784r2, c7482c);
                m26785s2(6, parcelM26784r2);
            }

            @Override // ua.InterfaceC11677b
            /* JADX INFO: renamed from: v0 */
            public void mo45279v0(@NonNull InterfaceC11676a interfaceC11676a, @NonNull GetCredentialRequest getCredentialRequest, @NonNull C7482c c7482c) {
                Parcel parcelM26784r2 = m26784r2();
                C6175c.m26791c(parcelM26784r2, interfaceC11676a);
                C6175c.m26790b(parcelM26784r2, getCredentialRequest);
                C6175c.m26790b(parcelM26784r2, c7482c);
                m26785s2(1, parcelM26784r2);
            }
        }

        @NonNull
        /* JADX INFO: renamed from: u2 */
        public static InterfaceC11677b m45280u2(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC11677b ? (InterfaceC11677b) iInterfaceQueryLocalInterface : new C14236a(iBinder);
        }
    }

    /* JADX INFO: renamed from: I */
    void mo45277I(@NonNull InterfaceC11676a interfaceC11676a, @NonNull C11257o0 c11257o0, @NonNull C7482c c7482c);

    /* JADX INFO: renamed from: q1 */
    void mo45278q1(@NonNull InterfaceC11676a interfaceC11676a, @NonNull C11248k c11248k, @NonNull C7482c c7482c);

    /* JADX INFO: renamed from: v0 */
    void mo45279v0(@NonNull InterfaceC11676a interfaceC11676a, @NonNull GetCredentialRequest getCredentialRequest, @NonNull C7482c c7482c);
}
