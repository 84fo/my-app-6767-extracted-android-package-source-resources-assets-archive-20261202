package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.e */
/* JADX INFO: loaded from: classes.dex */
public class C9135e extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9135e> CREATOR = new C9124a0();

    /* JADX INFO: renamed from: f */
    public final int f34826f;

    /* JADX INFO: renamed from: g */
    public final String f34827g;

    public C9135e(int i10, String str) {
        this.f34826f = i10;
        this.f34827g = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9135e)) {
            return false;
        }
        C9135e c9135e = (C9135e) obj;
        return c9135e.f34826f == this.f34826f && C9171q.m37480b(c9135e.f34827g, this.f34827g);
    }

    public final int hashCode() {
        return this.f34826f;
    }

    @NonNull
    public final String toString() {
        return this.f34826f + ":" + this.f34827g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f34826f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39933v(parcel, 2, this.f34827g, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
