package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.g */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C0119g extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0119g> CREATOR = new C0134v();

    /* JADX INFO: renamed from: f */
    public final C0123k f454f;

    /* JADX INFO: renamed from: g */
    public final String f455g;

    /* JADX INFO: renamed from: h */
    public final int f456h;

    /* JADX INFO: renamed from: a9.g$a */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C0123k f457a;

        /* JADX INFO: renamed from: b */
        public String f458b;

        /* JADX INFO: renamed from: c */
        public int f459c;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C0119g m407a() {
            return new C0119g(this.f457a, this.f458b, this.f459c);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m408b(@NonNull C0123k c0123k) {
            this.f457a = c0123k;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public final a m409c(@NonNull String str) {
            this.f458b = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public final a m410d(int i10) {
            this.f459c = i10;
            return this;
        }
    }

    public C0119g(C0123k c0123k, String str, int i10) {
        this.f454f = (C0123k) C9177s.m37507l(c0123k);
        this.f455g = str;
        this.f456h = i10;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static a m404A3() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public static a m405C3(@NonNull C0119g c0119g) {
        C9177s.m37507l(c0119g);
        a aVarM404A3 = m404A3();
        aVarM404A3.m408b(c0119g.m406B3());
        aVarM404A3.m410d(c0119g.f456h);
        String str = c0119g.f455g;
        if (str != null) {
            aVarM404A3.m409c(str);
        }
        return aVarM404A3;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public C0123k m406B3() {
        return this.f454f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0119g)) {
            return false;
        }
        C0119g c0119g = (C0119g) obj;
        return C9171q.m37480b(this.f454f, c0119g.f454f) && C9171q.m37480b(this.f455g, c0119g.f455g) && this.f456h == c0119g.f456h;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f454f, this.f455g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m406B3(), i10, false);
        C9977c.m39933v(parcel, 2, this.f455g, false);
        C9977c.m39925n(parcel, 3, this.f456h);
        C9977c.m39913b(parcel, iM39912a);
    }
}
