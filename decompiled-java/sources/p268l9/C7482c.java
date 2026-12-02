package p268l9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: l9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7482c extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C7482c> CREATOR = C7501v.m31236a();

    /* JADX INFO: renamed from: i */
    public static final C7482c f28685i = m31190B3().m31193a();

    /* JADX INFO: renamed from: j */
    @NonNull
    public static final C7482c f28686j;

    /* JADX INFO: renamed from: f */
    public final C7485f f28687f;

    /* JADX INFO: renamed from: g */
    public final boolean f28688g;

    /* JADX INFO: renamed from: h */
    public boolean f28689h;

    /* JADX INFO: renamed from: l9.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C7485f f28690a;

        /* JADX INFO: renamed from: b */
        public boolean f28691b = false;

        /* JADX INFO: renamed from: c */
        public boolean f28692c;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C7482c m31193a() {
            C7482c c7482c = new C7482c(this.f28690a, this.f28691b);
            c7482c.m31192C3(this.f28692c);
            return c7482c;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m31194b(C7485f c7485f) {
            this.f28690a = c7485f;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ a m31195c(boolean z10) {
            this.f28692c = z10;
            return this;
        }
    }

    static {
        a aVarM31190B3 = m31190B3();
        aVarM31190B3.m31195c(true);
        f28686j = aVarM31190B3.m31193a();
    }

    public C7482c(C7485f c7485f, boolean z10) {
        this.f28687f = c7485f;
        this.f28688g = z10;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static final C7482c m31189A3() {
        return f28685i;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public static a m31190B3() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static final C7482c m31191a(@NonNull C7485f c7485f) {
        a aVarM31190B3 = m31190B3();
        aVarM31190B3.m31194b(c7485f);
        return aVarM31190B3.m31193a();
    }

    /* JADX INFO: renamed from: C3 */
    public final /* synthetic */ void m31192C3(boolean z10) {
        this.f28689h = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7482c)) {
            return false;
        }
        C7482c c7482c = (C7482c) obj;
        return C9171q.m37480b(this.f28687f, c7482c.f28687f) && this.f28689h == c7482c.f28689h && this.f28688g == c7482c.f28688g;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f28687f, Boolean.valueOf(this.f28689h), Boolean.valueOf(this.f28688g));
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.f28687f);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31);
        sb2.append("ApiMetadata(complianceOptions=");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (this.f28689h) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f28687f, i10, false);
        C9977c.m39914c(parcel, 2, this.f28688g);
        C9977c.m39913b(parcel, iM39912a);
    }
}
