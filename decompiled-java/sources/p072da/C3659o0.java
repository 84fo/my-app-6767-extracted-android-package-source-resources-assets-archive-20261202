package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p128fb.AbstractC5028e4;
import p128fb.AbstractC5075m3;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3659o0 extends AbstractC9975a {
    public static final Parcelable.Creator<C3659o0> CREATOR = new C3662p0();

    /* JADX INFO: renamed from: j */
    public static final AbstractC5028e4 f15706j = AbstractC5028e4.m23899h(1);

    /* JADX INFO: renamed from: k */
    public static final AbstractC5028e4 f15707k = AbstractC5028e4.m23899h(2);

    /* JADX INFO: renamed from: l */
    public static final AbstractC5028e4 f15708l = AbstractC5028e4.m23899h(3);

    /* JADX INFO: renamed from: m */
    public static final AbstractC5028e4 f15709m = AbstractC5028e4.m23899h(4);

    /* JADX INFO: renamed from: f */
    public final AbstractC5075m3 f15710f;

    /* JADX INFO: renamed from: g */
    public final AbstractC5075m3 f15711g;

    /* JADX INFO: renamed from: h */
    public final AbstractC5075m3 f15712h;

    /* JADX INFO: renamed from: i */
    public final int f15713i;

    public C3659o0(AbstractC5075m3 abstractC5075m3, AbstractC5075m3 abstractC5075m4, AbstractC5075m3 abstractC5075m5, int i10) {
        this.f15710f = abstractC5075m3;
        this.f15711g = abstractC5075m4;
        this.f15712h = abstractC5075m5;
        this.f15713i = i10;
    }

    /* JADX INFO: renamed from: A3 */
    public final byte[] m19168A3() {
        AbstractC5075m3 abstractC5075m3 = this.f15710f;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    /* JADX INFO: renamed from: B3 */
    public final byte[] m19169B3() {
        AbstractC5075m3 abstractC5075m3 = this.f15712h;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    /* JADX INFO: renamed from: C3 */
    public final byte[] m19170C3() {
        AbstractC5075m3 abstractC5075m3 = this.f15711g;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3659o0)) {
            return false;
        }
        C3659o0 c3659o0 = (C3659o0) obj;
        return C9171q.m37480b(this.f15710f, c3659o0.f15710f) && C9171q.m37480b(this.f15711g, c3659o0.f15711g) && C9171q.m37480b(this.f15712h, c3659o0.f15712h) && this.f15713i == c3659o0.f15713i;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f15710f, this.f15711g, this.f15712h, Integer.valueOf(this.f15713i));
    }

    public final String toString() {
        return "HmacSecretExtension{coseKeyAgreement=" + C11997c.m46531b(m19168A3()) + ", saltEnc=" + C11997c.m46531b(m19170C3()) + ", saltAuth=" + C11997c.m46531b(m19169B3()) + ", getPinUvAuthProtocol=" + this.f15713i + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 1, m19168A3(), false);
        C9977c.m39918g(parcel, 2, m19170C3(), false);
        C9977c.m39918g(parcel, 3, m19169B3(), false);
        C9977c.m39925n(parcel, 4, this.f15713i);
        C9977c.m39913b(parcel, iM39912a);
    }
}
