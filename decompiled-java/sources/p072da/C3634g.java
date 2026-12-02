package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.AbstractC5075m3;
import p128fb.AbstractC5122u2;
import p128fb.C5054j0;
import p128fb.C5060k0;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.g */
/* JADX INFO: loaded from: classes.dex */
public class C3634g extends AbstractC3643j {

    @NonNull
    public static final Parcelable.Creator<C3634g> CREATOR = new C3669r1();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final AbstractC5075m3 f15657f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AbstractC5075m3 f15658g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final AbstractC5075m3 f15659h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final AbstractC5075m3 f15660i;

    /* JADX INFO: renamed from: j */
    public final AbstractC5075m3 f15661j;

    public C3634g(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull byte[] bArr4, byte[] bArr5) {
        byte[] bArr6 = (byte[]) C9177s.m37507l(bArr);
        AbstractC5075m3 abstractC5075m3 = AbstractC5075m3.f20299b;
        AbstractC5075m3 abstractC5075m3M23992m = AbstractC5075m3.m23992m(bArr6, 0, bArr6.length);
        byte[] bArr7 = (byte[]) C9177s.m37507l(bArr2);
        AbstractC5075m3 abstractC5075m3M23992m2 = AbstractC5075m3.m23992m(bArr7, 0, bArr7.length);
        byte[] bArr8 = (byte[]) C9177s.m37507l(bArr3);
        AbstractC5075m3 abstractC5075m3M23992m3 = AbstractC5075m3.m23992m(bArr8, 0, bArr8.length);
        byte[] bArr9 = (byte[]) C9177s.m37507l(bArr4);
        AbstractC5075m3 abstractC5075m3M23992m4 = AbstractC5075m3.m23992m(bArr9, 0, bArr9.length);
        AbstractC5075m3 abstractC5075m3M23992m5 = bArr5 == null ? null : AbstractC5075m3.m23992m(bArr5, 0, bArr5.length);
        this.f15657f = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m);
        this.f15658g = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m2);
        this.f15659h = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m3);
        this.f15660i = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m4);
        this.f15661j = abstractC5075m3M23992m5;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public byte[] m19140A3() {
        return this.f15659h.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public byte[] m19141B3() {
        return this.f15658g.m23994n();
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: C3 */
    public byte[] m19142C3() {
        return this.f15657f.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public byte[] m19143D3() {
        return this.f15660i.m23994n();
    }

    /* JADX INFO: renamed from: E3 */
    public byte[] m19144E3() {
        AbstractC5075m3 abstractC5075m3 = this.f15661j;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: F3 */
    public final JSONObject m19145F3() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", C11997c.m46531b(m19141B3()));
            jSONObject.put("authenticatorData", C11997c.m46531b(m19140A3()));
            jSONObject.put("signature", C11997c.m46531b(m19143D3()));
            if (this.f15661j == null) {
                return jSONObject;
            }
            jSONObject.put("userHandle", C11997c.m46531b(m19144E3()));
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticatorAssertionResponse to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3634g)) {
            return false;
        }
        C3634g c3634g = (C3634g) obj;
        return C9171q.m37480b(this.f15657f, c3634g.f15657f) && C9171q.m37480b(this.f15658g, c3634g.f15658g) && C9171q.m37480b(this.f15659h, c3634g.f15659h) && C9171q.m37480b(this.f15660i, c3634g.f15660i) && C9171q.m37480b(this.f15661j, c3634g.f15661j);
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(C9171q.m37481c(this.f15657f)), Integer.valueOf(C9171q.m37481c(this.f15658g)), Integer.valueOf(C9171q.m37481c(this.f15659h)), Integer.valueOf(C9171q.m37481c(this.f15660i)), Integer.valueOf(C9171q.m37481c(this.f15661j)));
    }

    @NonNull
    public String toString() {
        C5054j0 c5054j0M23969a = C5060k0.m23969a(this);
        AbstractC5122u2 abstractC5122u2M24026d = AbstractC5122u2.m24026d();
        byte[] bArrM19142C3 = m19142C3();
        c5054j0M23969a.m23963b("keyHandle", abstractC5122u2M24026d.m24027e(bArrM19142C3, 0, bArrM19142C3.length));
        AbstractC5122u2 abstractC5122u2M24026d2 = AbstractC5122u2.m24026d();
        byte[] bArrM19141B3 = m19141B3();
        c5054j0M23969a.m23963b("clientDataJSON", abstractC5122u2M24026d2.m24027e(bArrM19141B3, 0, bArrM19141B3.length));
        AbstractC5122u2 abstractC5122u2M24026d3 = AbstractC5122u2.m24026d();
        byte[] bArrM19140A3 = m19140A3();
        c5054j0M23969a.m23963b("authenticatorData", abstractC5122u2M24026d3.m24027e(bArrM19140A3, 0, bArrM19140A3.length));
        AbstractC5122u2 abstractC5122u2M24026d4 = AbstractC5122u2.m24026d();
        byte[] bArrM19143D3 = m19143D3();
        c5054j0M23969a.m23963b("signature", abstractC5122u2M24026d4.m24027e(bArrM19143D3, 0, bArrM19143D3.length));
        byte[] bArrM19144E3 = m19144E3();
        if (bArrM19144E3 != null) {
            c5054j0M23969a.m23963b("userHandle", AbstractC5122u2.m24026d().m24027e(bArrM19144E3, 0, bArrM19144E3.length));
        }
        return c5054j0M23969a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 2, m19142C3(), false);
        C9977c.m39918g(parcel, 3, m19141B3(), false);
        C9977c.m39918g(parcel, 4, m19140A3(), false);
        C9977c.m39918g(parcel, 5, m19143D3(), false);
        C9977c.m39918g(parcel, 6, m19144E3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
