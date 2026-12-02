package p502vd;

import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: renamed from: vd.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12074q extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a */
    public final String f44113a;

    /* JADX INFO: renamed from: b */
    public final Long f44114b;

    /* JADX INFO: renamed from: c */
    public final Object f44115c = null;

    public /* synthetic */ C12074q(String str, Long l10, Object obj, C12071p c12071p) {
        this.f44113a = str;
        this.f44114b = l10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m46642c() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    /* JADX INFO: renamed from: a */
    public final Long mo13708a() {
        return this.f44114b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    /* JADX INFO: renamed from: b */
    public final String mo13709b() {
        return this.f44113a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z10;
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f44113a.equals(integrityTokenRequest.mo13709b()) || ((l10 = this.f44114b) != null ? !l10.equals(integrityTokenRequest.mo13708a()) : integrityTokenRequest.mo13708a() != null)) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if ((obj instanceof C12074q) && m46642c()) {
            return z10;
        }
        return z10;
    }

    public final int hashCode() {
        int iHashCode = this.f44113a.hashCode() ^ 1000003;
        Long l10 = this.f44114b;
        int iHashCode2 = (iHashCode * 1000003) ^ (l10 == null ? 0 : l10.hashCode());
        return m46642c() ? iHashCode2 * 1000003 : iHashCode2;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f44113a + ", cloudProjectNumber=" + this.f44114b;
        if (m46642c()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
