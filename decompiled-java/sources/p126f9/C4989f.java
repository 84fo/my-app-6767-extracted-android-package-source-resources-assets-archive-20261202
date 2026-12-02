package p126f9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: f9.f */
/* JADX INFO: loaded from: classes.dex */
public class C4989f extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C4989f> CREATOR = new C4994k();

    /* JADX INFO: renamed from: f */
    public final byte[] f20218f;

    /* JADX INFO: renamed from: g */
    public final boolean f20219g;

    /* JADX INFO: renamed from: h */
    public final String f20220h;

    /* JADX INFO: renamed from: f9.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public byte[] f20221a;

        /* JADX INFO: renamed from: b */
        public boolean f20222b;

        /* JADX INFO: renamed from: c */
        public String f20223c = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";

        @NonNull
        /* JADX INFO: renamed from: a */
        public C4989f m23859a() {
            return new C4989f(this.f20221a, this.f20222b, this.f20223c);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m23860b(@NonNull byte[] bArr) {
            this.f20221a = bArr;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m23861c(@NonNull String str) {
            C9177s.m37502g(str, "key cannot be null or empty");
            this.f20223c = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m23862d(boolean z10) {
            this.f20222b = z10;
            return this;
        }
    }

    public C4989f(byte[] bArr, boolean z10, String str) {
        this.f20218f = bArr;
        this.f20219g = z10;
        this.f20220h = str;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public byte[] m23856A3() {
        return this.f20218f;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public String m23857B3() {
        return this.f20220h;
    }

    /* JADX INFO: renamed from: C3 */
    public boolean m23858C3() {
        return this.f20219g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 1, m23856A3(), false);
        C9977c.m39914c(parcel, 2, m23858C3());
        C9977c.m39933v(parcel, 3, m23857B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
