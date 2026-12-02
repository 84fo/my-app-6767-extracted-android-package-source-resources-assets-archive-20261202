package p010a9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.h */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C0120h extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0120h> CREATOR = new C0135w();

    /* JADX INFO: renamed from: f */
    public final PendingIntent f460f;

    public C0120h(@NonNull PendingIntent pendingIntent) {
        this.f460f = (PendingIntent) C9177s.m37507l(pendingIntent);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public PendingIntent m411A3() {
        return this.f460f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0120h) {
            return C9171q.m37480b(this.f460f, ((C0120h) obj).f460f);
        }
        return false;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f460f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m411A3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
