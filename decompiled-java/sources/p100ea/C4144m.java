package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.C9977c;

/* JADX INFO: renamed from: ea.m */
/* JADX INFO: loaded from: classes.dex */
public final class C4144m extends AbstractC6164p {

    @NonNull
    public static final Parcelable.Creator<C4144m> CREATOR = new C4130c0();

    /* JADX INFO: renamed from: f */
    public final long f17140f;

    /* JADX INFO: renamed from: g */
    public final long f17141g;

    /* JADX INFO: renamed from: h */
    public final C4143l f17142h;

    /* JADX INFO: renamed from: i */
    public final C4143l f17143i;

    public C4144m(long j10, long j11, @NonNull C4143l c4143l, @NonNull C4143l c4143l2) {
        C9177s.m37511p(j10 != -1);
        C9177s.m37507l(c4143l);
        C9177s.m37507l(c4143l2);
        this.f17140f = j10;
        this.f17141g = j11;
        this.f17142h = c4143l;
        this.f17143i = c4143l2;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public C4143l m20524A3() {
        return this.f17142h;
    }

    /* JADX INFO: renamed from: B3 */
    public long m20525B3() {
        return this.f17140f;
    }

    /* JADX INFO: renamed from: C3 */
    public long m20526C3() {
        return this.f17141g;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public C4143l m20527D3() {
        return this.f17143i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4144m)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C4144m c4144m = (C4144m) obj;
        return C9171q.m37480b(Long.valueOf(this.f17140f), Long.valueOf(c4144m.f17140f)) && C9171q.m37480b(Long.valueOf(this.f17141g), Long.valueOf(c4144m.f17141g)) && C9171q.m37480b(this.f17142h, c4144m.f17142h) && C9171q.m37480b(this.f17143i, c4144m.f17143i);
    }

    public int hashCode() {
        return C9171q.m37481c(Long.valueOf(this.f17140f), Long.valueOf(this.f17141g), this.f17142h, this.f17143i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, m20525B3());
        C9977c.m39929r(parcel, 2, m20526C3());
        C9977c.m39931t(parcel, 3, m20524A3(), i10, false);
        C9977c.m39931t(parcel, 4, m20527D3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
