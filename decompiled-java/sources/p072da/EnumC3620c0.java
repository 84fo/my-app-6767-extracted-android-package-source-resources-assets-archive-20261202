package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: da.c0 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3620c0 implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");


    @NonNull
    public static final Parcelable.Creator<EnumC3620c0> CREATOR = new Parcelable.Creator() { // from class: da.g1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC3620c0.m19114a(parcel.readString());
            } catch (C3639h1 e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3620c0[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f15621a;

    EnumC3620c0(String str) {
        this.f15621a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC3620c0 m19114a(@NonNull String str) throws C3639h1 {
        for (EnumC3620c0 enumC3620c0 : values()) {
            if (str.equals(enumC3620c0.f15621a)) {
                return enumC3620c0;
            }
        }
        throw new C3639h1(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public final String toString() {
        return this.f15621a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15621a);
    }
}
