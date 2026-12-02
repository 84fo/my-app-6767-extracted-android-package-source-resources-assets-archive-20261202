package p151g7;

import java.util.Arrays;

/* JADX INFO: renamed from: g7.p0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5747p0<V> {

    /* JADX INFO: renamed from: a */
    public final V f22747a;

    /* JADX INFO: renamed from: b */
    public final Throwable f22748b;

    public C5747p0(V v8) {
        this.f22747a = v8;
        this.f22748b = null;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m25892a() {
        return this.f22748b;
    }

    /* JADX INFO: renamed from: b */
    public V m25893b() {
        return this.f22747a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5747p0)) {
            return false;
        }
        C5747p0 c5747p0 = (C5747p0) obj;
        if (m25893b() != null && m25893b().equals(c5747p0.m25893b())) {
            return true;
        }
        if (m25892a() == null || c5747p0.m25892a() == null) {
            return false;
        }
        return m25892a().toString().equals(m25892a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m25893b(), m25892a()});
    }

    public C5747p0(Throwable th2) {
        this.f22748b = th2;
        this.f22747a = null;
    }
}
