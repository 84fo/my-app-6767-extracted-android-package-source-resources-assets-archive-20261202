package p126f9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: f9.e */
/* JADX INFO: loaded from: classes.dex */
public class C4988e extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C4988e> CREATOR = new C4993j();

    /* JADX INFO: renamed from: f */
    @Deprecated
    public final Bundle f20213f;

    /* JADX INFO: renamed from: g */
    public final List f20214g;

    /* JADX INFO: renamed from: h */
    public final Map f20215h;

    /* JADX INFO: renamed from: f9.e$a */
    public static class a extends AbstractC9975a {

        @NonNull
        public static final Parcelable.Creator<a> CREATOR = new C4990g();

        /* JADX INFO: renamed from: f */
        public final byte[] f20216f;

        /* JADX INFO: renamed from: g */
        public final String f20217g;

        public a(byte[] bArr, String str) {
            this.f20216f = bArr;
            this.f20217g = str;
        }

        @NonNull
        /* JADX INFO: renamed from: A3 */
        public byte[] m23855A3() {
            return this.f20216f;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return Arrays.equals(this.f20216f, ((a) obj).f20216f);
        }

        public int hashCode() {
            return C9171q.m37481c(Integer.valueOf(Arrays.hashCode(this.f20216f)));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iM39912a = C9977c.m39912a(parcel);
            C9977c.m39918g(parcel, 1, m23855A3(), false);
            C9977c.m39933v(parcel, 2, this.f20217g, false);
            C9977c.m39913b(parcel, iM39912a);
        }

        @NonNull
        public final String zza() {
            return this.f20217g;
        }
    }

    public C4988e(Bundle bundle, List list) {
        this.f20213f = bundle;
        this.f20214g = list;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            map.put(aVar.zza(), aVar);
        }
        this.f20215h = map;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public Map<String, a> m23854A3() {
        return Collections.unmodifiableMap(this.f20215h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        Bundle bundle = this.f20213f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, bundle, false);
        C9977c.m39937z(parcel, 2, this.f20214g, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
