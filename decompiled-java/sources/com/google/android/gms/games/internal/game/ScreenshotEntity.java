package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p215ja.C6813d;
import p306n9.InterfaceC8655e;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class ScreenshotEntity extends AbstractC6164p implements InterfaceC8655e, Parcelable {

    @NonNull
    public static final Parcelable.Creator<ScreenshotEntity> CREATOR = new C6813d();

    /* JADX INFO: renamed from: f */
    public final Uri f8155f;

    /* JADX INFO: renamed from: g */
    public final int f8156g;

    /* JADX INFO: renamed from: h */
    public final int f8157h;

    public ScreenshotEntity(@NonNull Uri uri, int i10, int i11) {
        this.f8155f = uri;
        this.f8156g = i10;
        this.f8157h = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScreenshotEntity)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ScreenshotEntity screenshotEntity = (ScreenshotEntity) obj;
        return C9171q.m37480b(screenshotEntity.f8155f, this.f8155f) && C9171q.m37480b(Integer.valueOf(screenshotEntity.f8156g), Integer.valueOf(this.f8156g)) && C9171q.m37480b(Integer.valueOf(screenshotEntity.f8157h), Integer.valueOf(this.f8157h));
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f8155f, Integer.valueOf(this.f8156g), Integer.valueOf(this.f8157h));
    }

    @NonNull
    public final String toString() {
        return C9171q.m37482d(this).m37483a("Uri", this.f8155f).m37483a("Width", Integer.valueOf(this.f8156g)).m37483a("Height", Integer.valueOf(this.f8157h)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        Uri uri = this.f8155f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, uri, i10, false);
        C9977c.m39925n(parcel, 2, this.f8156g);
        C9977c.m39925n(parcel, 3, this.f8157h);
        C9977c.m39913b(parcel, iM39912a);
    }
}
