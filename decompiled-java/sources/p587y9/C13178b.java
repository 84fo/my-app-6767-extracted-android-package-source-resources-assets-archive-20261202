package p587y9;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;
import p361p9.C9976b;

/* JADX INFO: renamed from: y9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13178b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        DriveId driveId = null;
        String strM39889h = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        boolean zM39896o = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) C9976b.m39888g(parcel, iM39902u, ParcelFileDescriptor.CREATOR);
            } else if (iM39895n == 3) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 4) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 5) {
                driveId = (DriveId) C9976b.m39888g(parcel, iM39902u, DriveId.CREATOR);
            } else if (iM39895n == 7) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 8) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C13177a(parcelFileDescriptor, iM39904w, iM39904w2, driveId, zM39896o, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C13177a[i10];
    }
}
