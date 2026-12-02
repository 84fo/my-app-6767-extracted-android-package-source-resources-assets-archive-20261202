package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: da.v */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3679v implements Parcelable {
    PUBLIC_KEY("public-key");


    @NonNull
    public static final Parcelable.Creator<EnumC3679v> CREATOR = new Parcelable.Creator() { // from class: da.x0
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC3679v.m19219a(parcel.readString());
            } catch (EnumC3679v.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3679v[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f15763a = "public-key";

    /* JADX INFO: renamed from: da.v$a */
    public static class a extends Exception {
        public a(@NonNull String str) {
            super(str);
        }
    }

    EnumC3679v(String str) {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC3679v m19219a(@NonNull String str) throws a {
        for (EnumC3679v enumC3679v : values()) {
            if (str.equals(enumC3679v.f15763a)) {
                return enumC3679v;
            }
        }
        throw new a(String.format("PublicKeyCredentialType %s not supported", str));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.f15763a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15763a);
    }
}
