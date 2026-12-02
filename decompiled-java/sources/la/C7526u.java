package la;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import gb.C5781a;
import gb.C5826l0;
import java.util.List;

/* JADX INFO: renamed from: la.u */
/* JADX INFO: loaded from: classes.dex */
public final class C7526u extends C5781a implements IInterface {
    public C7526u(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m31250t2(InterfaceC7528w interfaceC7528w, C7522q c7522q, List list, List list2) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC7528w);
        C5826l0.m26038c(parcelM25974r2, c7522q);
        parcelM25974r2.writeTypedList(list);
        parcelM25974r2.writeTypedList(list2);
        m25975s2(3, parcelM25974r2);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m31251u2(InterfaceC7528w interfaceC7528w, C7522q c7522q, C7513h c7513h) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC7528w);
        C5826l0.m26038c(parcelM25974r2, c7522q);
        C5826l0.m26038c(parcelM25974r2, c7513h);
        m25975s2(4, parcelM25974r2);
    }
}
