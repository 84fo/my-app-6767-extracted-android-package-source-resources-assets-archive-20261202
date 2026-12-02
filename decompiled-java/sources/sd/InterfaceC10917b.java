package sd;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import p216jb.BinderC6815b;
import p216jb.C6816c;

/* JADX INFO: renamed from: sd.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC10917b extends IInterface {

    /* JADX INFO: renamed from: sd.b$a */
    public static abstract class a extends BinderC6815b implements InterfaceC10917b {
        public a() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        }

        @Override // p216jb.BinderC6815b
        /* JADX INFO: renamed from: r2 */
        public boolean mo28761r2(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i11) {
            if (i10 == 1) {
                Bundle bundle = (Bundle) C6816c.m28762a(parcel, Bundle.CREATOR);
                C6816c.m28763b(parcel);
                mo42083P(bundle);
            } else {
                if (i10 != 3) {
                    return false;
                }
                Bundle bundle2 = (Bundle) C6816c.m28762a(parcel, Bundle.CREATOR);
                C6816c.m28763b(parcel);
                mo42082L0(bundle2);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: L0 */
    void mo42082L0(@NonNull Bundle bundle);

    /* JADX INFO: renamed from: P */
    void mo42083P(@NonNull Bundle bundle);
}
