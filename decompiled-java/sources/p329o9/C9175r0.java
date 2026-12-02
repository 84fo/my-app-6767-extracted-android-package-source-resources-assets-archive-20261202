package p329o9;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9175r0 extends AbstractC9975a {
    public static final Parcelable.Creator<C9175r0> CREATOR = new C9178s0();

    /* JADX INFO: renamed from: f */
    public final int f34934f;

    /* JADX INFO: renamed from: g */
    public final Account f34935g;

    /* JADX INFO: renamed from: h */
    public final int f34936h;

    /* JADX INFO: renamed from: i */
    public final GoogleSignInAccount f34937i;

    public C9175r0(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f34934f = i10;
        this.f34935g = account;
        this.f34936h = i11;
        this.f34937i = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f34934f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39931t(parcel, 2, this.f34935g, i10, false);
        C9977c.m39925n(parcel, 3, this.f34936h);
        C9977c.m39931t(parcel, 4, this.f34937i, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C9175r0(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }
}
