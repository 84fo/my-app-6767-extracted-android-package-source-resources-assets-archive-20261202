package p617z9;

import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;
import p101eb.BinderC4171n;

/* JADX INFO: renamed from: z9.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13762a extends IInterface {

    /* JADX INFO: renamed from: z9.a$a */
    public static abstract class a extends BinderC4171n implements InterfaceC13762a {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        @NonNull
        /* JADX INFO: renamed from: s2 */
        public static InterfaceC13762a m52294s2(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC13762a ? (InterfaceC13762a) iInterfaceQueryLocalInterface : new C13764c(iBinder);
        }
    }
}
