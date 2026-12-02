package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.C9977c;

/* JADX INFO: renamed from: ea.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4143l extends AbstractC6164p {

    @NonNull
    public static final Parcelable.Creator<C4143l> CREATOR = new C4128b0();

    /* JADX INFO: renamed from: f */
    public final int f17137f;

    /* JADX INFO: renamed from: g */
    public final long f17138g;

    /* JADX INFO: renamed from: h */
    public final long f17139h;

    public C4143l(int i10, long j10, long j11) {
        C9177s.m37512q(j10 >= 0, "Min XP must be positive!");
        C9177s.m37512q(j11 > j10, "Max XP must be more than min XP!");
        this.f17137f = i10;
        this.f17138g = j10;
        this.f17139h = j11;
    }

    /* JADX INFO: renamed from: A3 */
    public int m20521A3() {
        return this.f17137f;
    }

    /* JADX INFO: renamed from: B3 */
    public long m20522B3() {
        return this.f17139h;
    }

    /* JADX INFO: renamed from: C3 */
    public long m20523C3() {
        return this.f17138g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4143l)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4143l c4143l = (C4143l) obj;
        return C9171q.m37480b(Integer.valueOf(c4143l.m20521A3()), Integer.valueOf(m20521A3())) && C9171q.m37480b(Long.valueOf(c4143l.m20523C3()), Long.valueOf(m20523C3())) && C9171q.m37480b(Long.valueOf(c4143l.m20522B3()), Long.valueOf(m20522B3()));
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f17137f), Long.valueOf(this.f17138g), Long.valueOf(this.f17139h));
    }

    @NonNull
    public String toString() {
        return C9171q.m37482d(this).m37483a("LevelNumber", Integer.valueOf(m20521A3())).m37483a("MinXp", Long.valueOf(m20523C3())).m37483a("MaxXp", Long.valueOf(m20522B3())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m20521A3());
        C9977c.m39929r(parcel, 2, m20523C3());
        C9977c.m39929r(parcel, 3, m20522B3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
