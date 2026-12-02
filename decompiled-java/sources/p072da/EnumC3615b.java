package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: da.b */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3615b implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");


    @NonNull
    public static final Parcelable.Creator<EnumC3615b> CREATOR = new Parcelable.Creator() { // from class: da.f0
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC3615b.m19111a(parcel.readString());
            } catch (EnumC3615b.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3615b[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f15610a;

    /* JADX INFO: renamed from: da.b$a */
    public static class a extends Exception {
        public a(@NonNull String str) {
            super(String.format("Attachment %s not supported", str));
        }
    }

    EnumC3615b(String str) {
        this.f15610a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC3615b m19111a(@NonNull String str) throws a {
        for (EnumC3615b enumC3615b : values()) {
            if (str.equals(enumC3615b.f15610a)) {
                return enumC3615b;
            }
        }
        throw new a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.f15610a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15610a);
    }
}
