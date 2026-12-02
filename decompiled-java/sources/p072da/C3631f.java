package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.f */
/* JADX INFO: loaded from: classes.dex */
public class C3631f extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3631f> CREATOR = new C3654m1();

    /* JADX INFO: renamed from: f */
    public final boolean f15656f;

    public C3631f(boolean z10) {
        this.f15656f = z10;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m19138A3() {
        return this.f15656f;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public final JSONObject m19139B3() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rk", this.f15656f);
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3631f) && this.f15656f == ((C3631f) obj).f15656f;
    }

    public int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f15656f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, m19138A3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
