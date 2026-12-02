package p330oa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.multiplayer.ParticipantEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: oa.b */
/* JADX INFO: loaded from: classes.dex */
public class C9202b implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public ParticipantEntity mo37549a(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            C9976b.m39895n(iM39902u);
            C9976b.m39878C(parcel, iM39902u);
        }
        C9976b.m39894m(parcel, iM39879D);
        return new ParticipantEntity();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ParticipantEntity[i10];
    }
}
