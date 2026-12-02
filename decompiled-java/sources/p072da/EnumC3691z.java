package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: da.z */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3691z implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");


    @NonNull
    public static final Parcelable.Creator<EnumC3691z> CREATOR = new Parcelable.Creator() { // from class: da.z0
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            if (string == null) {
                string = BuildConfig.FLAVOR;
            }
            try {
                return EnumC3691z.m19223a(string);
            } catch (EnumC3691z.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3691z[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f15787a;

    /* JADX INFO: renamed from: da.z$a */
    public static class a extends Exception {
        public a(@NonNull String str) {
            super(String.format("Resident key requirement %s not supported", str));
        }
    }

    EnumC3691z(String str) {
        this.f15787a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC3691z m19223a(@NonNull String str) throws a {
        for (EnumC3691z enumC3691z : values()) {
            if (str.equals(enumC3691z.f15787a)) {
                return enumC3691z;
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
        return this.f15787a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15787a);
    }
}
