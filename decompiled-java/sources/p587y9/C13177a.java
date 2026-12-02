package p587y9;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.drive.DriveId;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: y9.a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C13177a extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C13177a> CREATOR = new C13178b();

    /* JADX INFO: renamed from: f */
    public final ParcelFileDescriptor f48336f;

    /* JADX INFO: renamed from: g */
    public final int f48337g;

    /* JADX INFO: renamed from: h */
    public final int f48338h;

    /* JADX INFO: renamed from: i */
    public final DriveId f48339i;

    /* JADX INFO: renamed from: j */
    public final boolean f48340j;

    /* JADX INFO: renamed from: k */
    public final String f48341k;

    public C13177a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @NonNull DriveId driveId, boolean z10, String str) {
        this.f48336f = parcelFileDescriptor;
        this.f48337g = i10;
        this.f48338h = i11;
        this.f48339i = driveId;
        this.f48340j = z10;
        this.f48341k = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        ParcelFileDescriptor parcelFileDescriptor = this.f48336f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 2, parcelFileDescriptor, i10, false);
        C9977c.m39925n(parcel, 3, this.f48337g);
        C9977c.m39925n(parcel, 4, this.f48338h);
        C9977c.m39931t(parcel, 5, this.f48339i, i10, false);
        C9977c.m39914c(parcel, 7, this.f48340j);
        C9977c.m39933v(parcel, 8, this.f48341k, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
