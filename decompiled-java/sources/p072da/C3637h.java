package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.common.Transport;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.AbstractC5028e4;
import p128fb.AbstractC5075m3;
import p128fb.AbstractC5122u2;
import p128fb.C5010b4;
import p128fb.C5022d4;
import p128fb.C5054j0;
import p128fb.C5060k0;
import p128fb.C5146y2;
import p128fb.C5147y3;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.h */
/* JADX INFO: loaded from: classes.dex */
public class C3637h extends AbstractC3643j {

    @NonNull
    public static final Parcelable.Creator<C3637h> CREATOR = new C3672s1();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final AbstractC5075m3 f15662f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AbstractC5075m3 f15663g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final AbstractC5075m3 f15664h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final String[] f15665i;

    public C3637h(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull String[] strArr) {
        byte[] bArr4 = (byte[]) C9177s.m37507l(bArr);
        AbstractC5075m3 abstractC5075m3 = AbstractC5075m3.f20299b;
        AbstractC5075m3 abstractC5075m3M23992m = AbstractC5075m3.m23992m(bArr4, 0, bArr4.length);
        byte[] bArr5 = (byte[]) C9177s.m37507l(bArr2);
        AbstractC5075m3 abstractC5075m3M23992m2 = AbstractC5075m3.m23992m(bArr5, 0, bArr5.length);
        byte[] bArr6 = (byte[]) C9177s.m37507l(bArr3);
        AbstractC5075m3 abstractC5075m3M23992m3 = AbstractC5075m3.m23992m(bArr6, 0, bArr6.length);
        this.f15662f = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m);
        this.f15663g = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m2);
        this.f15664h = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3M23992m3);
        this.f15665i = (String[]) C9177s.m37507l(strArr);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public byte[] m19146A3() {
        return this.f15664h.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public byte[] m19147B3() {
        return this.f15663g.m23994n();
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: C3 */
    public byte[] m19148C3() {
        return this.f15662f.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public String[] m19149D3() {
        return this.f15665i;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125 A[Catch: JSONException -> 0x0019, d4 -> 0x018e, TRY_LEAVE, TryCatch #3 {d4 -> 0x018e, blocks: (B:33:0x00f4, B:39:0x0113, B:41:0x0125, B:46:0x0139, B:49:0x015b, B:51:0x0171, B:53:0x0177, B:56:0x0191, B:57:0x0196, B:58:0x0197, B:59:0x019c, B:64:0x01a7, B:66:0x01b7, B:68:0x01c5, B:69:0x01d8, B:70:0x01dd, B:71:0x01de, B:72:0x01e3, B:77:0x0202, B:78:0x0207), top: B:107:0x00f4, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x0202 A[Catch: JSONException -> 0x0019, d4 -> 0x018e, TRY_ENTER, TryCatch #3 {d4 -> 0x018e, blocks: (B:33:0x00f4, B:39:0x0113, B:41:0x0125, B:46:0x0139, B:49:0x015b, B:51:0x0171, B:53:0x0177, B:56:0x0191, B:57:0x0196, B:58:0x0197, B:59:0x019c, B:64:0x01a7, B:66:0x01b7, B:68:0x01c5, B:69:0x01d8, B:70:0x01dd, B:71:0x01de, B:72:0x01e3, B:77:0x0202, B:78:0x0207), top: B:107:0x00f4, outer: #5 }] */
    @NonNull
    /* JADX INFO: renamed from: E3 */
    public final JSONObject m19150E3() {
        AbstractC5028e4 abstractC5028e4;
        byte[] bArrM24045a;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f15663g != null) {
                jSONObject.put("clientDataJSON", C11997c.m46531b(m19147B3()));
            }
            if (this.f15664h != null) {
                jSONObject.put("attestationObject", C11997c.m46531b(m19146A3()));
            }
            JSONArray jSONArray = new JSONArray();
            int i10 = 0;
            while (true) {
                String[] strArr = this.f15665i;
                if (i10 >= strArr.length) {
                    break;
                }
                if (strArr[i10].equals(Transport.HYBRID.toString())) {
                    jSONArray.put(i10, "hybrid");
                } else {
                    jSONArray.put(i10, this.f15665i[i10]);
                }
                i10++;
            }
            jSONObject.put("transports", jSONArray);
            try {
                try {
                    AbstractC5028e4 abstractC5028e5 = (AbstractC5028e4) AbstractC5028e4.m23901o(m19146A3()).m23906k().m23877q().get(AbstractC5028e4.m23900m("authData"));
                    if (abstractC5028e5 == null) {
                        throw new IllegalArgumentException("attestation object missing authData");
                    }
                    AbstractC5075m3 abstractC5075m3M24037q = abstractC5028e5.m23904d().m24037q();
                    ByteBuffer byteBufferMo23967i = abstractC5075m3M24037q.mo23967i();
                    try {
                        byteBufferMo23967i.position(byteBufferMo23967i.position() + 32);
                        if ((byteBufferMo23967i.get() & 64) == 0) {
                            throw new IllegalArgumentException("authData does not include credential data");
                        }
                        byteBufferMo23967i.position(byteBufferMo23967i.position() + 4);
                        byteBufferMo23967i.position(byteBufferMo23967i.position() + 16);
                        byteBufferMo23967i.position(byteBufferMo23967i.position() + byteBufferMo23967i.getShort());
                        try {
                            C5010b4 c5010b4M23906k = AbstractC5028e4.m23902p(abstractC5075m3M24037q.mo23965g(byteBufferMo23967i.position(), abstractC5075m3M24037q.mo23919d()).mo23966h()).m23906k();
                            AbstractC5028e4 abstractC5028e6 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(3L));
                            AbstractC5028e4 abstractC5028e7 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(1L));
                            if (abstractC5028e6 == null || abstractC5028e7 == null) {
                                throw new IllegalArgumentException("COSE key missing required fields");
                            }
                            try {
                                long jM24046q = abstractC5028e6.m23905e().m24046q();
                                long jM24046q2 = abstractC5028e7.m23905e().m24046q();
                                if (jM24046q2 == 1) {
                                    abstractC5028e4 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(-1L));
                                    if (abstractC5028e4 != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jM24046q3 = abstractC5028e4.m23905e().m24046q();
                                    if (jM24046q2 != 2 && jM24046q3 == 1) {
                                        AbstractC5028e4 abstractC5028e8 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(-2L));
                                        AbstractC5028e4 abstractC5028e9 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(-3L));
                                        if (abstractC5028e8 == null || abstractC5028e9 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        AbstractC5075m3 abstractC5075m3M24037q2 = abstractC5028e8.m23904d().m24037q();
                                        AbstractC5075m3 abstractC5075m3M24037q3 = abstractC5028e9.m23904d().m24037q();
                                        if (abstractC5075m3M24037q2.mo23919d() != 32 || abstractC5075m3M24037q3.mo23919d() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrM24045a = C5146y2.m24045a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), abstractC5075m3M24037q2.m23994n(), abstractC5075m3M24037q3.m23994n());
                                    } else if (jM24046q2 == 1 || jM24046q3 != 6) {
                                        bArrM24045a = null;
                                    } else {
                                        AbstractC5028e4 abstractC5028e10 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(-2L));
                                        if (abstractC5028e10 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        AbstractC5075m3 abstractC5075m3M24037q4 = abstractC5028e10.m23904d().m24037q();
                                        if (abstractC5075m3M24037q4.mo23919d() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrM24045a = C5146y2.m24045a(Base64.decode("MCowBQYDK2VwAyEA", 0), abstractC5075m3M24037q4.m23994n());
                                    }
                                } else if (jM24046q2 == 2) {
                                    jM24046q2 = 2;
                                    abstractC5028e4 = (AbstractC5028e4) c5010b4M23906k.m23877q().get(AbstractC5028e4.m23899h(-1L));
                                    if (abstractC5028e4 != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jM24046q4 = abstractC5028e4.m23905e().m24046q();
                                    if (jM24046q2 != 2) {
                                        if (jM24046q2 == 1) {
                                            bArrM24045a = null;
                                        } else {
                                            bArrM24045a = null;
                                        }
                                    } else if (jM24046q2 == 1) {
                                        bArrM24045a = null;
                                    } else {
                                        bArrM24045a = null;
                                    }
                                } else {
                                    bArrM24045a = null;
                                }
                                jSONObject.put("authenticatorData", C11997c.m46531b(abstractC5075m3M24037q.m23994n()));
                                jSONObject.put("publicKeyAlgorithm", jM24046q);
                                if (bArrM24045a != null) {
                                    jSONObject.put("publicKey", C11997c.m46531b(bArrM24045a));
                                }
                                return jSONObject;
                            } catch (C5022d4 e10) {
                                throw new IllegalArgumentException("COSE key ill-formed", e10);
                            }
                        } catch (C5022d4 e11) {
                            e = e11;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        } catch (C5147y3 e12) {
                            e = e12;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        }
                    } catch (IllegalArgumentException e13) {
                        throw new IllegalArgumentException("ill-formed authenticator data", e13);
                    }
                } catch (C5022d4 e14) {
                    throw new IllegalArgumentException("authData value has wrong type", e14);
                }
            } catch (C5022d4 e15) {
                e = e15;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            } catch (C5147y3 e16) {
                e = e16;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            }
        } catch (JSONException e17) {
            throw new RuntimeException("Error encoding AuthenticatorAttestationResponse to JSON object", e17);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3637h)) {
            return false;
        }
        C3637h c3637h = (C3637h) obj;
        return C9171q.m37480b(this.f15662f, c3637h.f15662f) && C9171q.m37480b(this.f15663g, c3637h.f15663g) && C9171q.m37480b(this.f15664h, c3637h.f15664h);
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(C9171q.m37481c(this.f15662f)), Integer.valueOf(C9171q.m37481c(this.f15663g)), Integer.valueOf(C9171q.m37481c(this.f15664h)));
    }

    @NonNull
    public String toString() {
        C5054j0 c5054j0M23969a = C5060k0.m23969a(this);
        AbstractC5122u2 abstractC5122u2M24026d = AbstractC5122u2.m24026d();
        byte[] bArrM19148C3 = m19148C3();
        c5054j0M23969a.m23963b("keyHandle", abstractC5122u2M24026d.m24027e(bArrM19148C3, 0, bArrM19148C3.length));
        AbstractC5122u2 abstractC5122u2M24026d2 = AbstractC5122u2.m24026d();
        byte[] bArrM19147B3 = m19147B3();
        c5054j0M23969a.m23963b("clientDataJSON", abstractC5122u2M24026d2.m24027e(bArrM19147B3, 0, bArrM19147B3.length));
        AbstractC5122u2 abstractC5122u2M24026d3 = AbstractC5122u2.m24026d();
        byte[] bArrM19146A3 = m19146A3();
        c5054j0M23969a.m23963b("attestationObject", abstractC5122u2M24026d3.m24027e(bArrM19146A3, 0, bArrM19146A3.length));
        c5054j0M23969a.m23963b("transports", Arrays.toString(this.f15665i));
        return c5054j0M23969a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 2, m19148C3(), false);
        C9977c.m39918g(parcel, 3, m19147B3(), false);
        C9977c.m39918g(parcel, 4, m19146A3(), false);
        C9977c.m39934w(parcel, 5, m19149D3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
