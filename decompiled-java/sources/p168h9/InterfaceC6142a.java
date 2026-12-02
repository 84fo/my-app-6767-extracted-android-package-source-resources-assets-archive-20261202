package p168h9;

import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import bb.BinderC1164d;
import bb.C1165e;
import com.google.android.gms.common.api.Status;
import p153g9.C5771c;

/* JADX INFO: renamed from: h9.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6142a extends IInterface {

    /* JADX INFO: renamed from: h9.a$a */
    public static abstract class a extends BinderC1164d implements InterfaceC6142a {
        public a() {
            super("com.google.android.gms.auth.blockstore.restorecredential.internal.ICreateRestoreCredentialCallback");
        }

        @Override // bb.BinderC1164d
        /* JADX INFO: renamed from: r2 */
        public boolean mo6455r2(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i11) {
            if (i10 != 1) {
                return false;
            }
            Status status = (Status) C1165e.m6458a(parcel, Status.CREATOR);
            C5771c c5771c = (C5771c) C1165e.m6458a(parcel, C5771c.CREATOR);
            m6456s2(parcel);
            mo26710N0(status, c5771c);
            return true;
        }
    }

    /* JADX INFO: renamed from: N0 */
    void mo26710N0(@NonNull Status status, @NonNull C5771c c5771c);
}
