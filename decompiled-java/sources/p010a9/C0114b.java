package p010a9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.b */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0114b extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0114b> CREATOR = new C0125m();

    /* JADX INFO: renamed from: f */
    public final PendingIntent f440f;

    public C0114b(@NonNull PendingIntent pendingIntent) {
        this.f440f = (PendingIntent) C9177s.m37507l(pendingIntent);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public PendingIntent m385A3() {
        return this.f440f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m385A3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
