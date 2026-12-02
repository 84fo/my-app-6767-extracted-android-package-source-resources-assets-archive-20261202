package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.e */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C0117e extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0117e> CREATOR = new C0129q();

    /* JADX INFO: renamed from: f */
    public final String f442f;

    /* JADX INFO: renamed from: g */
    public final String f443g;

    /* JADX INFO: renamed from: h */
    public final String f444h;

    /* JADX INFO: renamed from: i */
    public final String f445i;

    /* JADX INFO: renamed from: j */
    public final boolean f446j;

    /* JADX INFO: renamed from: k */
    public final int f447k;

    /* JADX INFO: renamed from: a9.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f448a;

        /* JADX INFO: renamed from: b */
        public String f449b;

        /* JADX INFO: renamed from: c */
        public String f450c;

        /* JADX INFO: renamed from: d */
        public String f451d;

        /* JADX INFO: renamed from: e */
        public boolean f452e;

        /* JADX INFO: renamed from: f */
        public int f453f;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C0117e m395a() {
            return new C0117e(this.f448a, this.f449b, this.f450c, this.f451d, this.f452e, this.f453f);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m396b(String str) {
            this.f449b = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m397c(String str) {
            this.f451d = str;
            return this;
        }

        @NonNull
        @Deprecated
        /* JADX INFO: renamed from: d */
        public a m398d(boolean z10) {
            this.f452e = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public a m399e(@NonNull String str) {
            C9177s.m37507l(str);
            this.f448a = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public final a m400f(String str) {
            this.f450c = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public final a m401g(int i10) {
            this.f453f = i10;
            return this;
        }
    }

    public C0117e(String str, String str2, String str3, String str4, boolean z10, int i10) {
        C9177s.m37507l(str);
        this.f442f = str;
        this.f443g = str2;
        this.f444h = str3;
        this.f445i = str4;
        this.f446j = z10;
        this.f447k = i10;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static a m389A3() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: F3 */
    public static a m390F3(@NonNull C0117e c0117e) {
        C9177s.m37507l(c0117e);
        a aVarM389A3 = m389A3();
        aVarM389A3.m399e(c0117e.m393D3());
        aVarM389A3.m397c(c0117e.m392C3());
        aVarM389A3.m396b(c0117e.m391B3());
        aVarM389A3.m398d(c0117e.f446j);
        aVarM389A3.m401g(c0117e.f447k);
        String str = c0117e.f444h;
        if (str != null) {
            aVarM389A3.m400f(str);
        }
        return aVarM389A3;
    }

    /* JADX INFO: renamed from: B3 */
    public String m391B3() {
        return this.f443g;
    }

    /* JADX INFO: renamed from: C3 */
    public String m392C3() {
        return this.f445i;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public String m393D3() {
        return this.f442f;
    }

    @Deprecated
    /* JADX INFO: renamed from: E3 */
    public boolean m394E3() {
        return this.f446j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0117e)) {
            return false;
        }
        C0117e c0117e = (C0117e) obj;
        return C9171q.m37480b(this.f442f, c0117e.f442f) && C9171q.m37480b(this.f445i, c0117e.f445i) && C9171q.m37480b(this.f443g, c0117e.f443g) && C9171q.m37480b(Boolean.valueOf(this.f446j), Boolean.valueOf(c0117e.f446j)) && this.f447k == c0117e.f447k;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f442f, this.f443g, this.f445i, Boolean.valueOf(this.f446j), Integer.valueOf(this.f447k));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, m393D3(), false);
        C9977c.m39933v(parcel, 2, m391B3(), false);
        C9977c.m39933v(parcel, 3, this.f444h, false);
        C9977c.m39933v(parcel, 4, m392C3(), false);
        C9977c.m39914c(parcel, 5, m394E3());
        C9977c.m39925n(parcel, 6, this.f447k);
        C9977c.m39913b(parcel, iM39912a);
    }
}
