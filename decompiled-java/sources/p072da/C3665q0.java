package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.C5074m2;
import p128fb.C5146y2;
import p128fb.InterfaceC5062k2;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3665q0 extends AbstractC9975a {
    public static final Parcelable.Creator<C3665q0> CREATOR = new C3668r0();

    /* JADX INFO: renamed from: g */
    public static final byte[] f15726g = "WebAuthn PRF\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: f */
    public final byte[][] f15727f;

    public C3665q0(byte[][] bArr) {
        C9177s.m37496a(bArr != null);
        C9177s.m37496a(1 == ((bArr.length & 1) ^ 1));
        int i10 = 0;
        while (i10 < bArr.length) {
            C9177s.m37496a(i10 == 0 || bArr[i10] != null);
            int i11 = i10 + 1;
            C9177s.m37496a(bArr[i11] != null);
            int length = bArr[i11].length;
            C9177s.m37496a(length == 32 || length == 64);
            i10 += 2;
        }
        this.f15727f = bArr;
    }

    /* JADX INFO: renamed from: A3 */
    public static JSONObject m19183A3(byte[] bArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bArr.length == 32) {
            jSONObject.put("first", C11997c.m46531b(bArr));
            return jSONObject;
        }
        jSONObject.put("first", Base64.encodeToString(bArr, 0, 32, 11));
        jSONObject.put("second", Base64.encodeToString(bArr, 32, 32, 11));
        return jSONObject;
    }

    /* JADX INFO: renamed from: B3 */
    public static byte[] m19184B3(byte[] bArr) {
        InterfaceC5062k2 interfaceC5062k2Zza = C5074m2.m23990a().zza();
        interfaceC5062k2Zza.mo23896a(f15726g);
        interfaceC5062k2Zza.mo23896a(bArr);
        return interfaceC5062k2Zza.zzc().mo23935d();
    }

    /* JADX INFO: renamed from: C3 */
    public static byte[] m19185C3(JSONObject jSONObject) throws JSONException {
        byte[] bArrM46530a = C11997c.m46530a(jSONObject.getString("first"));
        if (bArrM46530a.length != 32) {
            throw new JSONException("hashed PRF value with wrong length");
        }
        if (!jSONObject.has("second")) {
            return bArrM46530a;
        }
        byte[] bArrM46530a2 = C11997c.m46530a(jSONObject.getString("second"));
        if (bArrM46530a2.length == 32) {
            return C5146y2.m24045a(bArrM46530a, bArrM46530a2);
        }
        throw new JSONException("hashed PRF value with wrong length");
    }

    /* JADX INFO: renamed from: D3 */
    public static byte[] m19186D3(JSONObject jSONObject) {
        byte[] bArrM19184B3 = m19184B3(C11997c.m46530a(jSONObject.getString("first")));
        return !jSONObject.has("second") ? bArrM19184B3 : C5146y2.m24045a(bArrM19184B3, m19184B3(C11997c.m46530a(jSONObject.getString("second"))));
    }

    /* JADX INFO: renamed from: a */
    public static C3665q0 m19187a(JSONObject jSONObject, boolean z10) throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject.has("eval")) {
                arrayList.add(null);
                if (z10) {
                    arrayList.add(m19185C3(jSONObject.getJSONObject("eval")));
                } else {
                    arrayList.add(m19186D3(jSONObject.getJSONObject("eval")));
                }
            }
            if (jSONObject.has("evalByCredential")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("evalByCredential");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(C11997c.m46530a(next));
                    if (z10) {
                        arrayList.add(m19185C3(jSONObject2.getJSONObject(next)));
                    } else {
                        arrayList.add(m19186D3(jSONObject2.getJSONObject(next)));
                    }
                }
            }
            return new C3665q0((byte[][]) arrayList.toArray(new byte[0][]));
        } catch (IllegalArgumentException unused) {
            throw new JSONException("invalid base64url value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3665q0) {
            return Arrays.deepEquals(this.f15727f, ((C3665q0) obj).f15727f);
        }
        return false;
    }

    public final int hashCode() {
        int iM37481c = 0;
        for (byte[] bArr : this.f15727f) {
            if (bArr != null) {
                iM37481c ^= C9171q.m37481c(bArr);
            }
        }
        return iM37481c;
    }

    public final String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i10 = 0;
            JSONObject jSONObject2 = null;
            while (true) {
                byte[][] bArr = this.f15727f;
                if (i10 >= bArr.length) {
                    return "PrfExtension{" + jSONObject.toString() + "}";
                }
                if (bArr[i10] == null) {
                    jSONObject.put("eval", m19183A3(bArr[i10 + 1]));
                } else {
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                        jSONObject.put("evalByCredential", jSONObject2);
                    }
                    jSONObject2.put(C11997c.m46531b(this.f15727f[i10]), m19183A3(this.f15727f[i10 + 1]));
                }
                i10 += 2;
            }
        } catch (JSONException e10) {
            return "PrfExtension{Exception:" + e10.getMessage() + "}";
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        byte[][] bArr = this.f15727f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39919h(parcel, 1, bArr, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
