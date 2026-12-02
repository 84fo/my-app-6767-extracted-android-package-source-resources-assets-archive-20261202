package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.data.BitmapTeleporter;
import p169ha.AbstractC6164p;
import p329o9.C9177s;
import p361p9.C9977c;
import qa.C10257f;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class SnapshotMetadataChangeEntity extends AbstractC6164p {

    @NonNull
    public static final Parcelable.Creator<SnapshotMetadataChangeEntity> CREATOR = new C10257f();

    /* JADX INFO: renamed from: f */
    public final String f8219f;

    /* JADX INFO: renamed from: g */
    public final Long f8220g;

    /* JADX INFO: renamed from: h */
    public final Uri f8221h;

    /* JADX INFO: renamed from: i */
    public BitmapTeleporter f8222i;

    /* JADX INFO: renamed from: j */
    public final Long f8223j;

    public SnapshotMetadataChangeEntity() {
        this(null, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f8219f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39930s(parcel, 2, this.f8220g, false);
        C9977c.m39931t(parcel, 4, this.f8221h, i10, false);
        C9977c.m39931t(parcel, 5, this.f8222i, i10, false);
        C9977c.m39930s(parcel, 6, this.f8223j, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public SnapshotMetadataChangeEntity(String str, Long l10, BitmapTeleporter bitmapTeleporter, Uri uri, Long l11) {
        this.f8219f = str;
        this.f8220g = l10;
        this.f8222i = bitmapTeleporter;
        this.f8221h = uri;
        this.f8223j = l11;
        boolean z10 = true;
        if (bitmapTeleporter != null && uri != null) {
            z10 = false;
        }
        C9177s.m37512q(z10, "Cannot set both a URI and an image");
    }
}
