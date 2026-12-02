package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.e */
/* JADX INFO: loaded from: classes.dex */
public class C3627e extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3627e> CREATOR = new C3648k1();

    /* JADX INFO: renamed from: f */
    public final C3624d0 f15647f;

    /* JADX INFO: renamed from: g */
    public final C3657n1 f15648g;

    /* JADX INFO: renamed from: h */
    public final C3631f f15649h;

    /* JADX INFO: renamed from: i */
    public final C3663p1 f15650i;

    /* JADX INFO: renamed from: j */
    public final String f15651j;

    public C3627e(C3624d0 c3624d0, C3657n1 c3657n1, C3631f c3631f, C3663p1 c3663p1, String str) {
        this.f15647f = c3624d0;
        this.f15648g = c3657n1;
        this.f15649h = c3631f;
        this.f15650i = c3663p1;
        this.f15651j = str;
    }

    /* JADX INFO: renamed from: A3 */
    public C3631f m19132A3() {
        return this.f15649h;
    }

    /* JADX INFO: renamed from: B3 */
    public C3624d0 m19133B3() {
        return this.f15647f;
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public final JSONObject m19134C3() {
        try {
            JSONObject jSONObject = new JSONObject();
            C3631f c3631f = this.f15649h;
            if (c3631f != null) {
                jSONObject.put("credProps", c3631f.m19139B3());
            }
            C3624d0 c3624d0 = this.f15647f;
            if (c3624d0 != null) {
                jSONObject.put("uvm", c3624d0.m19131B3());
            }
            C3663p1 c3663p1 = this.f15650i;
            if (c3663p1 != null) {
                jSONObject.put("prf", c3663p1.m19172A3());
            }
            String str = this.f15651j;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3627e)) {
            return false;
        }
        C3627e c3627e = (C3627e) obj;
        return C9171q.m37480b(this.f15647f, c3627e.f15647f) && C9171q.m37480b(this.f15648g, c3627e.f15648g) && C9171q.m37480b(this.f15649h, c3627e.f15649h) && C9171q.m37480b(this.f15650i, c3627e.f15650i) && C9171q.m37480b(this.f15651j, c3627e.f15651j);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15647f, this.f15648g, this.f15649h, this.f15650i, this.f15651j);
    }

    @NonNull
    public final String toString() {
        return "AuthenticationExtensionsClientOutputs{" + m19134C3().toString() + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m19133B3(), i10, false);
        C9977c.m39931t(parcel, 2, this.f15648g, i10, false);
        C9977c.m39931t(parcel, 3, m19132A3(), i10, false);
        C9977c.m39931t(parcel, 4, this.f15650i, i10, false);
        C9977c.m39933v(parcel, 5, this.f15651j, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
