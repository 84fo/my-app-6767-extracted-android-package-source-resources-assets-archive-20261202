package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p292mb.C8013w;
import p292mb.C8015y;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsRequest extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new C8015y();

    /* JADX INFO: renamed from: f */
    public final List<LocationRequest> f9629f;

    /* JADX INFO: renamed from: g */
    public final boolean f9630g;

    /* JADX INFO: renamed from: h */
    public final boolean f9631h;

    /* JADX INFO: renamed from: i */
    public C8013w f9632i;

    /* JADX INFO: renamed from: com.google.android.gms.location.LocationSettingsRequest$a */
    public static final class C2592a {

        /* JADX INFO: renamed from: a */
        public final ArrayList<LocationRequest> f9633a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public boolean f9634b = false;

        /* JADX INFO: renamed from: c */
        public boolean f9635c = false;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C2592a m12246a(@NonNull LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.f9633a.add(locationRequest);
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public LocationSettingsRequest m12247b() {
            return new LocationSettingsRequest(this.f9633a, this.f9634b, this.f9635c, null);
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public C2592a m12248c(boolean z10) {
            this.f9634b = z10;
            return this;
        }
    }

    public LocationSettingsRequest(List<LocationRequest> list, boolean z10, boolean z11, C8013w c8013w) {
        this.f9629f = list;
        this.f9630g = z10;
        this.f9631h = z11;
        this.f9632i = c8013w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, Collections.unmodifiableList(this.f9629f), false);
        C9977c.m39914c(parcel, 2, this.f9630g);
        C9977c.m39914c(parcel, 3, this.f9631h);
        C9977c.m39931t(parcel, 5, this.f9632i, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
