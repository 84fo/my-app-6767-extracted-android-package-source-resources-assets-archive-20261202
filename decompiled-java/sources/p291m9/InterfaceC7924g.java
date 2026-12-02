package p291m9;

import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p046cb.BinderC1522b;
import p046cb.C1523c;

/* JADX INFO: renamed from: m9.g */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7924g extends IInterface {

    /* JADX INFO: renamed from: m9.g$a */
    public static abstract class a extends BinderC1522b implements InterfaceC7924g {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // p046cb.BinderC1522b
        /* JADX INFO: renamed from: r2 */
        public final boolean mo8242r2(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i11) {
            if (i10 != 1) {
                return false;
            }
            Status status = (Status) C1523c.m8243a(parcel, Status.CREATOR);
            C1523c.m8244b(parcel);
            mo32481j1(status);
            return true;
        }
    }

    /* JADX INFO: renamed from: j1 */
    void mo32481j1(@NonNull Status status);
}
