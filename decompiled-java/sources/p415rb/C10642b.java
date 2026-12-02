package p415rb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p268l9.InterfaceC7495p;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: rb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10642b extends AbstractC9975a implements InterfaceC7495p {
    public static final Parcelable.Creator<C10642b> CREATOR = new C10643c();

    /* JADX INFO: renamed from: f */
    public final int f39646f;

    /* JADX INFO: renamed from: g */
    public int f39647g;

    /* JADX INFO: renamed from: h */
    public Intent f39648h;

    public C10642b() {
        this(2, 0, null);
    }

    @Override // p268l9.InterfaceC7495p
    /* JADX INFO: renamed from: n */
    public final Status mo9750n() {
        return this.f39647g == 0 ? Status.f7975k : Status.f7979o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f39646f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39925n(parcel, 2, this.f39647g);
        C9977c.m39931t(parcel, 3, this.f39648h, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C10642b(int i10, int i11, Intent intent) {
        this.f39646f = i10;
        this.f39647g = i11;
        this.f39648h = intent;
    }
}
