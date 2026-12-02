package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.C5054j0;
import p128fb.C5060k0;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.i */
/* JADX INFO: loaded from: classes.dex */
public class C3640i extends AbstractC3643j {

    @NonNull
    public static final Parcelable.Creator<C3640i> CREATOR = new C3675t1();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final EnumC3655n f15667f;

    /* JADX INFO: renamed from: g */
    public final String f15668g;

    /* JADX INFO: renamed from: h */
    public final int f15669h;

    public C3640i(int i10, String str, int i11) {
        try {
            this.f15667f = EnumC3655n.m19165k(i10);
            this.f15668g = str;
            this.f15669h = i11;
        } catch (EnumC3655n.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public EnumC3655n m19151A3() {
        return this.f15667f;
    }

    /* JADX INFO: renamed from: B3 */
    public int m19152B3() {
        return this.f15667f.m19166a();
    }

    /* JADX INFO: renamed from: C3 */
    public String m19153C3() {
        return this.f15668g;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public final JSONObject m19154D3() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", this.f15667f.m19166a());
            String str = this.f15668g;
            if (str == null) {
                return jSONObject;
            }
            jSONObject.put("message", str);
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3640i)) {
            return false;
        }
        C3640i c3640i = (C3640i) obj;
        return C9171q.m37480b(this.f15667f, c3640i.f15667f) && C9171q.m37480b(this.f15668g, c3640i.f15668g) && C9171q.m37480b(Integer.valueOf(this.f15669h), Integer.valueOf(c3640i.f15669h));
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15667f, this.f15668g, Integer.valueOf(this.f15669h));
    }

    @NonNull
    public String toString() {
        C5054j0 c5054j0M23969a = C5060k0.m23969a(this);
        c5054j0M23969a.m23962a("errorCode", this.f15667f.m19166a());
        String str = this.f15668g;
        if (str != null) {
            c5054j0M23969a.m23963b("errorMessage", str);
        }
        return c5054j0M23969a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 2, m19152B3());
        C9977c.m39933v(parcel, 3, m19153C3(), false);
        C9977c.m39925n(parcel, 4, this.f15669h);
        C9977c.m39913b(parcel, iM39912a);
    }
}
