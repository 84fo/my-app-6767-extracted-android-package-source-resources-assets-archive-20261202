package la;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: la.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7513h extends AbstractC9975a {
    public static final Parcelable.Creator<C7513h> CREATOR = new C7514i();

    /* JADX INFO: renamed from: f */
    public final String f28732f;

    /* JADX INFO: renamed from: g */
    public final PersistableBundle f28733g;

    /* JADX INFO: renamed from: h */
    public final Boolean f28734h;

    /* JADX INFO: renamed from: i */
    public final Boolean f28735i;

    public C7513h(String str, PersistableBundle persistableBundle, Boolean bool, Boolean bool2) {
        this.f28732f = str;
        this.f28733g = persistableBundle;
        this.f28734h = bool;
        this.f28735i = bool2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28732f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39931t(parcel, 2, this.f28733g, i10, false);
        C9977c.m39916e(parcel, 3, this.f28734h, false);
        C9977c.m39916e(parcel, 4, this.f28735i, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final String zza() {
        return this.f28732f;
    }
}
