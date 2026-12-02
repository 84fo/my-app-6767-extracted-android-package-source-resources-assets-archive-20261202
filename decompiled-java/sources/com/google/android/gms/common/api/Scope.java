package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p268l9.C7504y;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new C7504y();

    /* JADX INFO: renamed from: f */
    public final int f7972f;

    /* JADX INFO: renamed from: g */
    public final String f7973g;

    public Scope(int i10, String str) {
        C9177s.m37502g(str, "scopeUri must not be null or empty");
        this.f7972f = i10;
        this.f7973g = str;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public String m9743A3() {
        return this.f7973g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f7973g.equals(((Scope) obj).f7973g);
        }
        return false;
    }

    public int hashCode() {
        return this.f7973g.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f7973g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f7972f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39933v(parcel, 2, m9743A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public Scope(@NonNull String str) {
        this(1, str);
    }
}
