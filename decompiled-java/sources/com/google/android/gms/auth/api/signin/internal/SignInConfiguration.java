package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p099e9.C4101b;
import p099e9.C4122w;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new C4122w();

    /* JADX INFO: renamed from: f */
    public final String f7962f;

    /* JADX INFO: renamed from: g */
    public final GoogleSignInOptions f7963g;

    public SignInConfiguration(@NonNull String str, @NonNull GoogleSignInOptions googleSignInOptions) {
        this.f7962f = C9177s.m37501f(str);
        this.f7963g = googleSignInOptions;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public final GoogleSignInOptions m9735A3() {
        return this.f7963g;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f7962f.equals(signInConfiguration.f7962f)) {
            GoogleSignInOptions googleSignInOptions = this.f7963g;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f7963g;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new C4101b().m20466a(this.f7962f).m20466a(this.f7963g).m20467b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f7962f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, str, false);
        C9977c.m39931t(parcel, 5, this.f7963g, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
