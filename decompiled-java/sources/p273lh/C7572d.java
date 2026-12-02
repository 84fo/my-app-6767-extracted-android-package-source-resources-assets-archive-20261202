package p273lh;

import android.os.Parcel;
import android.os.Parcelable;
import bh.C1250b1;

/* JADX INFO: renamed from: lh.d */
/* JADX INFO: loaded from: classes2.dex */
public class C7572d implements InterfaceC7569a {
    public static final Parcelable.Creator<C7572d> CREATOR = new a();

    /* JADX INFO: renamed from: lh.d$a */
    public class a implements Parcelable.Creator<C7572d> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7572d createFromParcel(Parcel parcel) {
            return new C7572d();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7572d[] newArray(int i10) {
            return new C7572d[i10];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p273lh.InterfaceC7569a
    public String getUrl() {
        return C1250b1.m6808q();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }
}
