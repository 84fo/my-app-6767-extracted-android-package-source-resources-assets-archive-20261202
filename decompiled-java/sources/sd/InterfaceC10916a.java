package sd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import p216jb.BinderC6815b;
import p216jb.C6814a;
import p216jb.C6816c;

/* JADX INFO: renamed from: sd.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC10916a extends IInterface {

    /* JADX INFO: renamed from: sd.a$a */
    public static abstract class a extends BinderC6815b implements InterfaceC10916a {

        /* JADX INFO: renamed from: sd.a$a$a, reason: collision with other inner class name */
        public static class C14215a extends C6814a implements InterfaceC10916a {
            public C14215a(IBinder iBinder) {
                super(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
            }

            @Override // sd.InterfaceC10916a
            /* JADX INFO: renamed from: R1 */
            public void mo43081R1(@NonNull String str, @NonNull Bundle bundle, @NonNull InterfaceC10917b interfaceC10917b) {
                Parcel parcelM28759r2 = m28759r2();
                parcelM28759r2.writeString(str);
                C6816c.m28764c(parcelM28759r2, bundle);
                if (interfaceC10917b == null) {
                    parcelM28759r2.writeStrongBinder(null);
                } else {
                    parcelM28759r2.writeStrongBinder(interfaceC10917b.asBinder());
                }
                m28760s2(1, parcelM28759r2);
            }
        }

        @NonNull
        /* JADX INFO: renamed from: s2 */
        public static InterfaceC10916a m43082s2(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC10916a ? (InterfaceC10916a) iInterfaceQueryLocalInterface : new C14215a(iBinder);
        }
    }

    /* JADX INFO: renamed from: R1 */
    void mo43081R1(@NonNull String str, @NonNull Bundle bundle, @NonNull InterfaceC10917b interfaceC10917b);
}
