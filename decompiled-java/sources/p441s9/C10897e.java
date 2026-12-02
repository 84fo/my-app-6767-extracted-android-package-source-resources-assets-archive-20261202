package p441s9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: s9.e */
/* JADX INFO: loaded from: classes.dex */
public class C10897e extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C10897e> CREATOR = new C10902j();

    /* JADX INFO: renamed from: f */
    public final PendingIntent f40379f;

    public C10897e(PendingIntent pendingIntent) {
        this.f40379f = pendingIntent;
    }

    /* JADX INFO: renamed from: A3 */
    public PendingIntent m43051A3() {
        return this.f40379f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m43051A3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
