package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p128fb.AbstractC5075m3;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3684w1 extends AbstractC9975a {
    public static final Parcelable.Creator<C3684w1> CREATOR = new C3687x1();

    /* JADX INFO: renamed from: f */
    public final long f15768f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AbstractC5075m3 f15769g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final AbstractC5075m3 f15770h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final AbstractC5075m3 f15771i;

    public C3684w1(long j10, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3) {
        byte[] bArr4 = (byte[]) C9177s.m37507l(bArr);
        AbstractC5075m3 abstractC5075m3 = AbstractC5075m3.f20299b;
        AbstractC5075m3 abstractC5075m3M23992m = AbstractC5075m3.m23992m(bArr4, 0, bArr4.length);
        byte[] bArr5 = (byte[]) C9177s.m37507l(bArr2);
        AbstractC5075m3 abstractC5075m3M23992m2 = AbstractC5075m3.m23992m(bArr5, 0, bArr5.length);
        byte[] bArr6 = (byte[]) C9177s.m37507l(bArr3);
        AbstractC5075m3 abstractC5075m3M23992m3 = AbstractC5075m3.m23992m(bArr6, 0, bArr6.length);
        this.f15768f = j10;
        this.f15769g = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m);
        this.f15770h = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m2);
        this.f15771i = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3684w1)) {
            return false;
        }
        C3684w1 c3684w1 = (C3684w1) obj;
        return this.f15768f == c3684w1.f15768f && C9171q.m37480b(this.f15769g, c3684w1.f15769g) && C9171q.m37480b(this.f15770h, c3684w1.f15770h) && C9171q.m37480b(this.f15771i, c3684w1.f15771i);
    }

    public final int hashCode() {
        return C9171q.m37481c(Long.valueOf(this.f15768f), this.f15769g, this.f15770h, this.f15771i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f15768f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, j10);
        C9977c.m39918g(parcel, 2, this.f15769g.m23994n(), false);
        C9977c.m39918g(parcel, 3, this.f15770h.m23994n(), false);
        C9977c.m39918g(parcel, 4, this.f15771i.m23994n(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
