package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzp extends AbstractC9975a {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();
    private final String zza;

    public zzp() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, str, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzp(String str) {
        this.zza = str;
    }
}
