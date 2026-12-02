package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.f */
/* JADX INFO: loaded from: classes2.dex */
public class C2658f implements C2653a.c {
    public static final Parcelable.Creator<C2658f> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f10124a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.f$a */
    public class a implements Parcelable.Creator<C2658f> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2658f createFromParcel(@NonNull Parcel parcel) {
            return new C2658f(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2658f[] newArray(int i10) {
            return new C2658f[i10];
        }
    }

    public /* synthetic */ C2658f(long j10, a aVar) {
        this(j10);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C2658f m12974a(long j10) {
        return new C2658f(j10);
    }

    @Override // com.google.android.material.datepicker.C2653a.c
    /* JADX INFO: renamed from: X0 */
    public boolean mo12950X0(long j10) {
        return j10 >= this.f10124a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2658f) && this.f10124a == ((C2658f) obj).f10124a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f10124a)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeLong(this.f10124a);
    }

    public C2658f(long j10) {
        this.f10124a = j10;
    }
}
