package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;

/* JADX INFO: renamed from: da.c */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3619c implements Parcelable {
    NONE(PayloadNotificationChannel.SOUND_NONE),
    INDIRECT("indirect"),
    DIRECT("direct");


    @NonNull
    public static final Parcelable.Creator<EnumC3619c> CREATOR = new Parcelable.Creator() { // from class: da.e1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return EnumC3619c.m19113a(parcel.readString());
            } catch (EnumC3619c.a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new EnumC3619c[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f15616a;

    /* JADX INFO: renamed from: da.c$a */
    public static class a extends Exception {
        public a(@NonNull String str) {
            super(String.format("Attestation conveyance preference %s not supported", str));
        }
    }

    EnumC3619c(String str) {
        this.f15616a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC3619c m19113a(@NonNull String str) throws a {
        for (EnumC3619c enumC3619c : values()) {
            if (str.equals(enumC3619c.f15616a)) {
                return enumC3619c;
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
        return this.f15616a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15616a);
    }
}
