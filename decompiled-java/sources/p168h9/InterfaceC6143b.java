package p168h9;

import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import bb.BinderC1164d;
import bb.C1165e;
import com.google.android.gms.common.api.Status;
import p153g9.C5775g;

/* JADX INFO: renamed from: h9.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6143b extends IInterface {

    /* JADX INFO: renamed from: h9.b$a */
    public static abstract class a extends BinderC1164d implements InterfaceC6143b {
        public a() {
            super("com.google.android.gms.auth.blockstore.restorecredential.internal.IGetRestoreCredentialCallback");
        }

        @Override // bb.BinderC1164d
        /* JADX INFO: renamed from: r2 */
        public boolean mo6455r2(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i11) {
            if (i10 != 1) {
                return false;
            }
            Status status = (Status) C1165e.m6458a(parcel, Status.CREATOR);
            C5775g c5775g = (C5775g) C1165e.m6458a(parcel, C5775g.CREATOR);
            m6456s2(parcel);
            mo26711y0(status, c5775g);
            return true;
        }
    }

    /* JADX INFO: renamed from: y0 */
    void mo26711y0(@NonNull Status status, @NonNull C5775g c5775g);
}
