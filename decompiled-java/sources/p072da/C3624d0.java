package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C3624d0 extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3624d0> CREATOR = new C3642i1();

    /* JADX INFO: renamed from: f */
    public final List f15646f;

    public C3624d0(List list) {
        this.f15646f = list;
    }

    /* JADX INFO: renamed from: A3 */
    public List<C3628e0> m19130A3() {
        return this.f15646f;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public final JSONArray m19131B3() {
        try {
            JSONArray jSONArray = new JSONArray();
            if (this.f15646f != null) {
                for (int i10 = 0; i10 < this.f15646f.size(); i10++) {
                    C3628e0 c3628e0 = (C3628e0) this.f15646f.get(i10);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) c3628e0.m19136B3());
                    jSONArray2.put((int) c3628e0.m19135A3());
                    jSONArray2.put((int) c3628e0.m19136B3());
                    jSONArray.put(i10, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding UvmEntries to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof C3624d0)) {
            return false;
        }
        C3624d0 c3624d0 = (C3624d0) obj;
        List list2 = this.f15646f;
        if (list2 == null && c3624d0.f15646f == null) {
            return true;
        }
        return list2 != null && (list = c3624d0.f15646f) != null && list2.containsAll(list) && c3624d0.f15646f.containsAll(this.f15646f);
    }

    public int hashCode() {
        List list = this.f15646f;
        return C9171q.m37481c(list == null ? null : new HashSet(list));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, m19130A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
