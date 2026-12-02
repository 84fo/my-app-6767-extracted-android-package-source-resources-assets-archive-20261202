package gb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: gb.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5824k2 extends AbstractC9975a {
    public static final Parcelable.Creator<C5824k2> CREATOR = new C5828l2();

    /* JADX INFO: renamed from: f */
    public final Intent f22888f;

    public C5824k2(Intent intent) {
        this.f22888f = intent;
    }

    /* JADX INFO: renamed from: a */
    public static C5824k2 m26034a(Intent intent) {
        return new C5824k2(intent);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5824k2) {
            return C9171q.m37480b(this.f22888f, ((C5824k2) obj).f22888f);
        }
        return false;
    }

    public final int hashCode() {
        Intent intent = this.f22888f;
        if (intent != null) {
            return intent.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return C9171q.m37482d(this).m37483a("resultData", this.f22888f).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Intent intent = this.f22888f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, intent, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
