package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: renamed from: da.n */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3655n implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);


    @NonNull
    public static final Parcelable.Creator<EnumC3655n> CREATOR = new Parcelable.Creator() { // from class: da.c2
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC3655n.m19165k(parcel.readInt());
            } catch (EnumC3655n.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3655n[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f15702a;

    /* JADX INFO: renamed from: da.n$a */
    public static class a extends Exception {
        public a(int i10) {
            super(String.format(Locale.US, "Error code %d is not supported", Integer.valueOf(i10)));
        }
    }

    EnumC3655n(int i10) {
        this.f15702a = i10;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static EnumC3655n m19165k(int i10) throws a {
        for (EnumC3655n enumC3655n : values()) {
            if (i10 == enumC3655n.f15702a) {
                return enumC3655n;
            }
        }
        throw new a(i10);
    }

    /* JADX INFO: renamed from: a */
    public int m19166a() {
        return this.f15702a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f15702a);
    }
}
