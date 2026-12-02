package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p361p9.C9977c;
import p587y9.C13177a;
import qa.C10255d;
import qa.InterfaceC10253b;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class SnapshotContentsEntity extends AbstractC6164p implements InterfaceC10253b {

    /* JADX INFO: renamed from: f */
    public C13177a f8216f;

    /* JADX INFO: renamed from: g */
    public static final Object f8215g = new Object();

    @NonNull
    public static final Parcelable.Creator<SnapshotContentsEntity> CREATOR = new C10255d();

    public SnapshotContentsEntity(@NonNull C13177a c13177a) {
        this.f8216f = c13177a;
    }

    public final boolean isClosed() {
        return this.f8216f == null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f8216f, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
