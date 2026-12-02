package p329o9;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import p101eb.C4158a;
import p101eb.C4172o;

/* JADX INFO: renamed from: o9.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9188v1 extends C4158a implements InterfaceC9156l {
    public C9188v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // p329o9.InterfaceC9156l
    public final Account zzb() {
        Parcel parcelM20542r2 = m20542r2(2, m20543s2());
        Account account = (Account) C4172o.m20564b(parcelM20542r2, Account.CREATOR);
        parcelM20542r2.recycle();
        return account;
    }
}
