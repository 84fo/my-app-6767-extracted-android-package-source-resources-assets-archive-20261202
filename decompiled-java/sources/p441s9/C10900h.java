package p441s9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: s9.h */
/* JADX INFO: loaded from: classes.dex */
public class C10900h extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C10900h> CREATOR = new C10905m();

    /* JADX INFO: renamed from: f */
    public final int f40388f;

    /* JADX INFO: renamed from: g */
    public final int f40389g;

    /* JADX INFO: renamed from: h */
    public final Long f40390h;

    /* JADX INFO: renamed from: i */
    public final Long f40391i;

    /* JADX INFO: renamed from: j */
    public final int f40392j;

    /* JADX INFO: renamed from: k */
    public final a f40393k;

    /* JADX INFO: renamed from: s9.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long f40394a;

        /* JADX INFO: renamed from: b */
        public final long f40395b;

        public a(long j10, long j11) {
            C9177s.m37510o(j11);
            this.f40394a = j10;
            this.f40395b = j11;
        }
    }

    public C10900h(int i10, int i11, Long l10, Long l11, int i12) {
        this.f40388f = i10;
        this.f40389g = i11;
        this.f40390h = l10;
        this.f40391i = l11;
        this.f40392j = i12;
        this.f40393k = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new a(l10.longValue(), l11.longValue());
    }

    /* JADX INFO: renamed from: A3 */
    public int m43060A3() {
        return this.f40392j;
    }

    /* JADX INFO: renamed from: B3 */
    public int m43061B3() {
        return this.f40389g;
    }

    /* JADX INFO: renamed from: C3 */
    public int m43062C3() {
        return this.f40388f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m43062C3());
        C9977c.m39925n(parcel, 2, m43061B3());
        C9977c.m39930s(parcel, 3, this.f40390h, false);
        C9977c.m39930s(parcel, 4, this.f40391i, false);
        C9977c.m39925n(parcel, 5, m43060A3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
