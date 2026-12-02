package p329o9;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import p242k9.C7042d;
import p361p9.AbstractC9975a;

/* JADX INFO: renamed from: o9.h */
/* JADX INFO: loaded from: classes.dex */
public class C9144h extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9144h> CREATOR = new C9167o1();

    /* JADX INFO: renamed from: t */
    public static final Scope[] f34861t = new Scope[0];

    /* JADX INFO: renamed from: u */
    public static final C7042d[] f34862u = new C7042d[0];

    /* JADX INFO: renamed from: f */
    public final int f34863f;

    /* JADX INFO: renamed from: g */
    public final int f34864g;

    /* JADX INFO: renamed from: h */
    public final int f34865h;

    /* JADX INFO: renamed from: i */
    public String f34866i;

    /* JADX INFO: renamed from: j */
    public IBinder f34867j;

    /* JADX INFO: renamed from: k */
    public Scope[] f34868k;

    /* JADX INFO: renamed from: l */
    public Bundle f34869l;

    /* JADX INFO: renamed from: m */
    public Account f34870m;

    /* JADX INFO: renamed from: n */
    public C7042d[] f34871n;

    /* JADX INFO: renamed from: o */
    public C7042d[] f34872o;

    /* JADX INFO: renamed from: p */
    public final boolean f34873p;

    /* JADX INFO: renamed from: q */
    public final int f34874q;

    /* JADX INFO: renamed from: r */
    public boolean f34875r;

    /* JADX INFO: renamed from: s */
    public final String f34876s;

    public C9144h(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C7042d[] c7042dArr, C7042d[] c7042dArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f34861t : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c7042dArr = c7042dArr == null ? f34862u : c7042dArr;
        c7042dArr2 = c7042dArr2 == null ? f34862u : c7042dArr2;
        this.f34863f = i10;
        this.f34864g = i11;
        this.f34865h = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f34866i = "com.google.android.gms";
        } else {
            this.f34866i = str;
        }
        if (i10 < 2) {
            this.f34870m = iBinder != null ? BinderC9123a.m37395t2(InterfaceC9156l.a.m37467s2(iBinder)) : null;
        } else {
            this.f34867j = iBinder;
            this.f34870m = account;
        }
        this.f34868k = scopeArr;
        this.f34869l = bundle;
        this.f34871n = c7042dArr;
        this.f34872o = c7042dArr2;
        this.f34873p = z10;
        this.f34874q = i13;
        this.f34875r = z11;
        this.f34876s = str2;
    }

    /* JADX INFO: renamed from: A3 */
    public String m37444A3() {
        return this.f34876s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        C9167o1.m37474a(this, parcel, i10);
    }
}
