package p527wa;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p525w8.InterfaceC12510a;

/* JADX INFO: renamed from: wa.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12532f0 extends AbstractC9975a implements InterfaceC12510a {
    public static final Parcelable.Creator<C12532f0> CREATOR = new C12534g0();

    /* JADX INFO: renamed from: f */
    public final String f45869f;

    /* JADX INFO: renamed from: g */
    public final String f45870g;

    /* JADX INFO: renamed from: h */
    public final String f45871h;

    /* JADX INFO: renamed from: i */
    public final String f45872i;

    /* JADX INFO: renamed from: j */
    public final String f45873j;

    /* JADX INFO: renamed from: k */
    public final Bundle f45874k;

    public C12532f0(String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        this.f45869f = str;
        this.f45870g = str2;
        this.f45871h = str3;
        this.f45872i = str4;
        this.f45873j = str5;
        if (bundle != null) {
            this.f45874k = bundle;
        } else {
            this.f45874k = Bundle.EMPTY;
        }
        ClassLoader classLoader = C12532f0.class.getClassLoader();
        C12561u.m48115a(classLoader);
        this.f45874k.setClassLoader(classLoader);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ActionImpl { { actionType: '");
        sb2.append(this.f45869f);
        sb2.append("' } { objectName: '");
        sb2.append(this.f45870g);
        sb2.append("' } { objectUrl: '");
        sb2.append(this.f45871h);
        sb2.append("' } ");
        if (this.f45872i != null) {
            sb2.append("{ objectSameAs: '");
            sb2.append(this.f45872i);
            sb2.append("' } ");
        }
        if (this.f45873j != null) {
            sb2.append("{ actionStatus: '");
            sb2.append(this.f45873j);
            sb2.append("' } ");
        }
        if (!this.f45874k.isEmpty()) {
            sb2.append("{ ");
            sb2.append(this.f45874k);
            sb2.append(" } ");
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, this.f45869f, false);
        C9977c.m39933v(parcel, 2, this.f45870g, false);
        C9977c.m39933v(parcel, 3, this.f45871h, false);
        C9977c.m39933v(parcel, 4, this.f45872i, false);
        C9977c.m39933v(parcel, 6, this.f45873j, false);
        C9977c.m39917f(parcel, 7, this.f45874k, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
