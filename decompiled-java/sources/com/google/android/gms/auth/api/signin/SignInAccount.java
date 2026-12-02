package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p071d9.C3610k;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new C3610k();

    /* JADX INFO: renamed from: f */
    @Deprecated
    public final String f7959f;

    /* JADX INFO: renamed from: g */
    public final GoogleSignInAccount f7960g;

    /* JADX INFO: renamed from: h */
    @Deprecated
    public final String f7961h;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f7960g = googleSignInAccount;
        this.f7959f = C9177s.m37502g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f7961h = C9177s.m37502g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    /* JADX INFO: renamed from: A3 */
    public final GoogleSignInAccount m9733A3() {
        return this.f7960g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f7959f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 4, str, false);
        C9977c.m39931t(parcel, 7, this.f7960g, i10, false);
        C9977c.m39933v(parcel, 8, this.f7961h, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
