package p268l9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: l9.v */
/* JADX INFO: loaded from: classes.dex */
public final class C7501v implements Parcelable.Creator {

    /* JADX INFO: renamed from: b */
    public static final C7501v f28721b = new C7501v(new C7502w());

    /* JADX INFO: renamed from: a */
    public final Parcelable.Creator f28722a;

    public C7501v(Parcelable.Creator creator) {
        this.f28722a = creator;
    }

    /* JADX INFO: renamed from: a */
    public static C7501v m31236a() {
        return f28721b;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return C7502w.m31237a(parcel);
        }
        parcel.setDataPosition(iDataPosition - 4);
        return C7482c.m31189A3();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new C7482c[i10];
    }
}
