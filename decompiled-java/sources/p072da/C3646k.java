package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.k */
/* JADX INFO: loaded from: classes.dex */
public class C3646k extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3646k> CREATOR = new C3678u1();

    /* JADX INFO: renamed from: f */
    public final EnumC3615b f15671f;

    /* JADX INFO: renamed from: g */
    public final Boolean f15672g;

    /* JADX INFO: renamed from: h */
    public final EnumC3620c0 f15673h;

    /* JADX INFO: renamed from: i */
    public final EnumC3691z f15674i;

    /* JADX INFO: renamed from: da.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public EnumC3615b f15675a;

        /* JADX INFO: renamed from: b */
        public Boolean f15676b;

        /* JADX INFO: renamed from: c */
        public EnumC3691z f15677c;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C3646k m19159a() {
            EnumC3615b enumC3615b = this.f15675a;
            String string = enumC3615b == null ? null : enumC3615b.toString();
            Boolean bool = this.f15676b;
            EnumC3691z enumC3691z = this.f15677c;
            return new C3646k(string, bool, null, enumC3691z == null ? null : enumC3691z.toString());
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m19160b(EnumC3615b enumC3615b) {
            this.f15675a = enumC3615b;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m19161c(Boolean bool) {
            this.f15676b = bool;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m19162d(EnumC3691z enumC3691z) {
            this.f15677c = enumC3691z;
            return this;
        }
    }

    public C3646k(String str, Boolean bool, String str2, String str3) {
        EnumC3615b enumC3615bM19111a;
        EnumC3691z enumC3691zM19223a = null;
        if (str == null) {
            enumC3615bM19111a = null;
        } else {
            try {
                enumC3615bM19111a = EnumC3615b.m19111a(str);
            } catch (EnumC3615b.a | C3639h1 | EnumC3691z.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f15671f = enumC3615bM19111a;
        this.f15672g = bool;
        this.f15673h = str2 == null ? null : EnumC3620c0.m19114a(str2);
        if (str3 != null) {
            enumC3691zM19223a = EnumC3691z.m19223a(str3);
        }
        this.f15674i = enumC3691zM19223a;
    }

    /* JADX INFO: renamed from: A3 */
    public String m19155A3() {
        EnumC3615b enumC3615b = this.f15671f;
        if (enumC3615b == null) {
            return null;
        }
        return enumC3615b.toString();
    }

    /* JADX INFO: renamed from: B3 */
    public Boolean m19156B3() {
        return this.f15672g;
    }

    /* JADX INFO: renamed from: C3 */
    public EnumC3691z m19157C3() {
        EnumC3691z enumC3691z = this.f15674i;
        if (enumC3691z != null) {
            return enumC3691z;
        }
        Boolean bool = this.f15672g;
        if (bool == null || !bool.booleanValue()) {
            return null;
        }
        return EnumC3691z.RESIDENT_KEY_REQUIRED;
    }

    /* JADX INFO: renamed from: D3 */
    public String m19158D3() {
        EnumC3691z enumC3691zM19157C3 = m19157C3();
        if (enumC3691zM19157C3 == null) {
            return null;
        }
        return enumC3691zM19157C3.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3646k)) {
            return false;
        }
        C3646k c3646k = (C3646k) obj;
        return C9171q.m37480b(this.f15671f, c3646k.f15671f) && C9171q.m37480b(this.f15672g, c3646k.f15672g) && C9171q.m37480b(this.f15673h, c3646k.f15673h) && C9171q.m37480b(m19157C3(), c3646k.m19157C3());
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15671f, this.f15672g, this.f15673h, m19157C3());
    }

    @NonNull
    public final String toString() {
        EnumC3691z enumC3691z = this.f15674i;
        EnumC3620c0 enumC3620c0 = this.f15673h;
        return "AuthenticatorSelectionCriteria{\n attachment=" + String.valueOf(this.f15671f) + ", \n requireResidentKey=" + this.f15672g + ", \n requireUserVerification=" + String.valueOf(enumC3620c0) + ", \n residentKeyRequirement=" + String.valueOf(enumC3691z) + "\n }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19155A3(), false);
        C9977c.m39916e(parcel, 3, m19156B3(), false);
        EnumC3620c0 enumC3620c0 = this.f15673h;
        C9977c.m39933v(parcel, 4, enumC3620c0 == null ? null : enumC3620c0.toString(), false);
        C9977c.m39933v(parcel, 5, m19158D3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
