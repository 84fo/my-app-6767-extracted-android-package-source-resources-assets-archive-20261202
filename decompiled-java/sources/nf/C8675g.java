package nf;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p527wa.C12532f0;

/* JADX INFO: renamed from: nf.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8675g extends AbstractC9975a {
    public static final Parcelable.Creator<C8675g> CREATOR = new C8676h();

    /* JADX INFO: renamed from: f */
    public final int f33112f;

    /* JADX INFO: renamed from: g */
    public final Thing[] f33113g;

    /* JADX INFO: renamed from: h */
    public final String[] f33114h;

    /* JADX INFO: renamed from: i */
    public final String[] f33115i;

    /* JADX INFO: renamed from: j */
    public final C12532f0 f33116j;

    /* JADX INFO: renamed from: k */
    public final String f33117k;

    /* JADX INFO: renamed from: l */
    public final String f33118l;

    public C8675g(int i10, Thing[] thingArr, String[] strArr, String[] strArr2, C12532f0 c12532f0, String str, String str2) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 6 && i10 != 7) {
            i10 = 0;
        }
        this.f33112f = i10;
        this.f33113g = thingArr;
        this.f33114h = strArr;
        this.f33115i = strArr2;
        this.f33116j = c12532f0;
        this.f33117k = str;
        this.f33118l = str2;
    }

    /* JADX INFO: renamed from: A3 */
    public static C8675g m35610A3() {
        return new C8675g(4, null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: B3 */
    public static C8675g m35611B3(Thing... thingArr) {
        return new C8675g(1, thingArr, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C8675g m35612a(String... strArr) {
        return new C8675g(3, null, strArr, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f33112f);
        C9977c.m39936y(parcel, 2, this.f33113g, i10, false);
        C9977c.m39934w(parcel, 3, this.f33114h, false);
        C9977c.m39934w(parcel, 5, this.f33115i, false);
        C9977c.m39931t(parcel, 6, this.f33116j, i10, false);
        C9977c.m39933v(parcel, 7, this.f33117k, false);
        C9977c.m39933v(parcel, 8, this.f33118l, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
