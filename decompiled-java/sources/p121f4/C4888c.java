package p121f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: f4.c */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class C4888c implements Parcelable {
    public static final Parcelable.Creator<C4888c> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final List<String> f19672a;

    /* JADX INFO: renamed from: b */
    public final List<C4885b> f19673b;

    /* JADX INFO: renamed from: f4.c$a */
    public class a implements Parcelable.Creator<C4888c> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4888c createFromParcel(Parcel parcel) {
            return new C4888c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4888c[] newArray(int i10) {
            return new C4888c[i10];
        }
    }

    public C4888c(@NonNull Parcel parcel) {
        this.f19672a = parcel.createStringArrayList();
        this.f19673b = parcel.createTypedArrayList(C4885b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeStringList(this.f19672a);
        parcel.writeTypedList(this.f19673b);
    }
}
