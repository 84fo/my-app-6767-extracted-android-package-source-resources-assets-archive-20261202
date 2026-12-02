package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p361p9.C9977c;
import qa.C10256e;
import qa.InterfaceC10252a;
import qa.InterfaceC10253b;
import qa.InterfaceC10254c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class SnapshotEntity extends AbstractC6164p implements InterfaceC10252a {

    @NonNull
    public static final Parcelable.Creator<SnapshotEntity> CREATOR = new C10256e();

    /* JADX INFO: renamed from: f */
    public final SnapshotMetadataEntity f8217f;

    /* JADX INFO: renamed from: g */
    public final SnapshotContentsEntity f8218g;

    public SnapshotEntity(@NonNull InterfaceC10254c interfaceC10254c, @NonNull SnapshotContentsEntity snapshotContentsEntity) {
        this.f8217f = new SnapshotMetadataEntity(interfaceC10254c);
        this.f8218g = snapshotContentsEntity;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC10252a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        InterfaceC10252a interfaceC10252a = (InterfaceC10252a) obj;
        return C9171q.m37480b(interfaceC10252a.getMetadata(), getMetadata()) && C9171q.m37480b(interfaceC10252a.mo9917s3(), mo9917s3());
    }

    @Override // qa.InterfaceC10252a
    @NonNull
    public InterfaceC10254c getMetadata() {
        return this.f8217f;
    }

    public int hashCode() {
        return C9171q.m37481c(getMetadata(), mo9917s3());
    }

    @Override // qa.InterfaceC10252a
    /* JADX INFO: renamed from: s3 */
    public InterfaceC10253b mo9917s3() {
        SnapshotContentsEntity snapshotContentsEntity = this.f8218g;
        if (snapshotContentsEntity.isClosed()) {
            return null;
        }
        return snapshotContentsEntity;
    }

    @NonNull
    public String toString() {
        return C9171q.m37482d(this).m37483a("Metadata", getMetadata()).m37483a("HasContents", Boolean.valueOf(mo9917s3() != null)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, getMetadata(), i10, false);
        C9977c.m39931t(parcel, 3, mo9917s3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
