package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p587y9.C13179c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DriveId extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<DriveId> CREATOR = new C13179c();

    /* JADX INFO: renamed from: f */
    public final String f8025f;

    /* JADX INFO: renamed from: g */
    public final long f8026g;

    /* JADX INFO: renamed from: h */
    public final long f8027h;

    /* JADX INFO: renamed from: i */
    public final int f8028i;

    /* JADX INFO: renamed from: j */
    public volatile String f8029j = null;

    public DriveId(String str, long j10, long j11, int i10) {
        this.f8025f = str;
        boolean z10 = true;
        C9177s.m37496a(!BuildConfig.FLAVOR.equals(str));
        if (str == null && j10 == -1) {
            z10 = false;
            j10 = -1;
        }
        C9177s.m37496a(z10);
        this.f8026g = j10;
        this.f8027h = j11;
        this.f8028i = i10;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj != null && obj.getClass() == DriveId.class) {
            DriveId driveId = (DriveId) obj;
            if (driveId.f8027h != this.f8027h) {
                return false;
            }
            long j10 = driveId.f8026g;
            if (j10 == -1) {
                if (this.f8026g == -1) {
                    return ((String) C9177s.m37507l(driveId.f8025f)).equals(this.f8025f);
                }
                j10 = -1;
            }
            String str2 = this.f8025f;
            if (str2 != null && (str = driveId.f8025f) != null) {
                return j10 == this.f8026g && str.equals(str2);
            }
            if (j10 == this.f8026g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f8026g;
        if (j10 == -1) {
            String str = this.f8025f;
            C9177s.m37507l(str);
            return str.hashCode();
        }
        long j11 = this.f8027h;
        String strValueOf = String.valueOf(j10);
        StringBuilder sb2 = new StringBuilder(String.valueOf(j11).length() + String.valueOf(strValueOf).length());
        sb2.append(j11);
        sb2.append(strValueOf);
        return sb2.toString().hashCode();
    }

    @NonNull
    public final String toString() {
        return super.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f8025f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, str, false);
        C9977c.m39929r(parcel, 3, this.f8026g);
        C9977c.m39929r(parcel, 4, this.f8027h);
        C9977c.m39925n(parcel, 5, this.f8028i);
        C9977c.m39913b(parcel, iM39912a);
    }
}
