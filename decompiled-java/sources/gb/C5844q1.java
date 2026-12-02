package gb;

import p268l9.C7480a;
import p329o9.C9171q;

/* JADX INFO: renamed from: gb.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5844q1 implements C7480a.d {

    /* JADX INFO: renamed from: a */
    public final int f22915a;

    /* JADX INFO: renamed from: b */
    public final String f22916b;

    public /* synthetic */ C5844q1(int i10, String str, byte[] bArr) {
        this.f22915a = i10;
        this.f22916b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5827l1 m26050a() {
        return new C5827l1(null);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5844q1)) {
            return false;
        }
        C5844q1 c5844q1 = (C5844q1) obj;
        return this.f22915a == c5844q1.f22915a && C9171q.m37480b(this.f22916b, c5844q1.f22916b);
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f22915a), this.f22916b);
    }
}
