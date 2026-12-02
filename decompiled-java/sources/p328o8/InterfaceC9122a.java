package p328o8;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p585y7.BinderC13167b;
import p585y7.C13166a;
import p585y7.C13168c;

/* JADX INFO: renamed from: o8.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9122a extends IInterface {

    /* JADX INFO: renamed from: o8.a$a */
    public static abstract class a extends BinderC13167b implements InterfaceC9122a {

        /* JADX INFO: renamed from: o8.a$a$a, reason: collision with other inner class name */
        public static class C14200a extends C13166a implements InterfaceC9122a {
            public C14200a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // p328o8.InterfaceC9122a
            /* JADX INFO: renamed from: b */
            public final Bundle mo37393b(Bundle bundle) {
                Parcel parcelM50374r2 = m50374r2();
                C13168c.m50377b(parcelM50374r2, bundle);
                Parcel parcelM50375s2 = m50375s2(parcelM50374r2);
                Bundle bundle2 = (Bundle) C13168c.m50376a(parcelM50375s2, Bundle.CREATOR);
                parcelM50375s2.recycle();
                return bundle2;
            }
        }

        /* JADX INFO: renamed from: r2 */
        public static InterfaceC9122a m37394r2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC9122a ? (InterfaceC9122a) iInterfaceQueryLocalInterface : new C14200a(iBinder);
        }
    }

    /* JADX INFO: renamed from: b */
    Bundle mo37393b(Bundle bundle);
}
