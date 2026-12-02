package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes2.dex */
public class VisionImageMetadataParcel extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new zzg();
    public final int height;
    public final int rotation;
    public final long timestampMillis;
    public final int width;
    public final int zza;

    public VisionImageMetadataParcel(int i10, int i11, int i12, long j10, int i13) {
        this.width = i10;
        this.height = i11;
        this.zza = i12;
        this.timestampMillis = j10;
        this.rotation = i13;
    }

    public Matrix getUprightRotationMatrix() {
        return ImageUtils.getInstance().getUprightRotationMatrix(this.width, this.height, this.rotation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.width);
        C9977c.m39925n(parcel, 2, this.height);
        C9977c.m39925n(parcel, 3, this.zza);
        C9977c.m39929r(parcel, 4, this.timestampMillis);
        C9977c.m39925n(parcel, 5, this.rotation);
        C9977c.m39913b(parcel, iM39912a);
    }
}
