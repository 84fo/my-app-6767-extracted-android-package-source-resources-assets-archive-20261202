package p361p9;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p329o9.C9177s;

/* JADX INFO: renamed from: p9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9978d {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static <T extends SafeParcelable> T m39938a(@NonNull byte[] bArr, @NonNull Parcelable.Creator<T> creator) {
        C9177s.m37507l(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }

    /* JADX INFO: renamed from: b */
    public static <T extends SafeParcelable> T m39939b(@NonNull Intent intent, @NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return (T) m39938a(byteArrayExtra, creator);
    }
}
