package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.AbstractC5075m3;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3663p1 extends AbstractC9975a {
    public static final Parcelable.Creator<C3663p1> CREATOR = new C3666q1();

    /* JADX INFO: renamed from: f */
    public final boolean f15715f;

    /* JADX INFO: renamed from: g */
    public final AbstractC5075m3 f15716g;

    public C3663p1(boolean z10, AbstractC5075m3 abstractC5075m3) {
        this.f15715f = z10;
        this.f15716g = abstractC5075m3;
    }

    /* JADX INFO: renamed from: A3 */
    public final JSONObject m19172A3() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f15715f) {
                jSONObject.put("enabled", true);
            }
            byte[] bArrM19173B3 = m19173B3();
            if (bArrM19173B3 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(bArrM19173B3, 32), 11));
                if (bArrM19173B3.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(bArrM19173B3, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e10);
        }
    }

    /* JADX INFO: renamed from: B3 */
    public final byte[] m19173B3() {
        AbstractC5075m3 abstractC5075m3 = this.f15716g;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3663p1)) {
            return false;
        }
        C3663p1 c3663p1 = (C3663p1) obj;
        return this.f15715f == c3663p1.f15715f && C9171q.m37480b(this.f15716g, c3663p1.f15716g);
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f15715f), this.f15716g);
    }

    public final String toString() {
        return "AuthenticationExtensionsPrfOutputs{" + m19172A3().toString() + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        boolean z10 = this.f15715f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, z10);
        C9977c.m39918g(parcel, 2, m19173B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
