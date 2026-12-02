package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.p */
/* JADX INFO: loaded from: classes.dex */
public class C9168p extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9168p> CREATOR = new C9160m0();

    /* JADX INFO: renamed from: f */
    public final int f34910f;

    /* JADX INFO: renamed from: g */
    public final int f34911g;

    /* JADX INFO: renamed from: h */
    public final int f34912h;

    /* JADX INFO: renamed from: i */
    public final long f34913i;

    /* JADX INFO: renamed from: j */
    public final long f34914j;

    /* JADX INFO: renamed from: k */
    public final String f34915k;

    /* JADX INFO: renamed from: l */
    public final String f34916l;

    /* JADX INFO: renamed from: m */
    public final int f34917m;

    /* JADX INFO: renamed from: n */
    public final int f34918n;

    @Deprecated
    public C9168p(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13) {
        this(i10, i11, i12, j10, j11, str, str2, i13, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f34910f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39925n(parcel, 2, this.f34911g);
        C9977c.m39925n(parcel, 3, this.f34912h);
        C9977c.m39929r(parcel, 4, this.f34913i);
        C9977c.m39929r(parcel, 5, this.f34914j);
        C9977c.m39933v(parcel, 6, this.f34915k, false);
        C9977c.m39933v(parcel, 7, this.f34916l, false);
        C9977c.m39925n(parcel, 8, this.f34917m);
        C9977c.m39925n(parcel, 9, this.f34918n);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C9168p(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f34910f = i10;
        this.f34911g = i11;
        this.f34912h = i12;
        this.f34913i = j10;
        this.f34914j = j11;
        this.f34915k = str;
        this.f34916l = str2;
        this.f34917m = i13;
        this.f34918n = i14;
    }
}
