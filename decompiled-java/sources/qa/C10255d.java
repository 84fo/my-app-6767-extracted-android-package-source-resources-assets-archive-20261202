package qa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.snapshot.SnapshotContentsEntity;
import p361p9.C9976b;
import p587y9.C13177a;

/* JADX INFO: renamed from: qa.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10255d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C13177a c13177a = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c13177a = (C13177a) C9976b.m39888g(parcel, iM39902u, C13177a.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new SnapshotContentsEntity(c13177a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SnapshotContentsEntity[i10];
    }
}
