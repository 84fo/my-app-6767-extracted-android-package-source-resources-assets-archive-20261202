package p282m0;

import android.util.Size;

/* JADX INFO: renamed from: m0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7743f extends AbstractC7759k0 {

    /* JADX INFO: renamed from: a */
    public final Size f29410a;

    /* JADX INFO: renamed from: b */
    public final int f29411b;

    public C7743f(Size size, int i10) {
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        this.f29410a = size;
        this.f29411b = i10;
    }

    @Override // p282m0.AbstractC7759k0
    /* JADX INFO: renamed from: b */
    public int mo31950b() {
        return this.f29411b;
    }

    @Override // p282m0.AbstractC7759k0
    /* JADX INFO: renamed from: c */
    public Size mo31951c() {
        return this.f29410a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7759k0) {
            AbstractC7759k0 abstractC7759k0 = (AbstractC7759k0) obj;
            if (this.f29410a.equals(abstractC7759k0.mo31951c()) && this.f29411b == abstractC7759k0.mo31950b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29410a.hashCode() ^ 1000003) * 1000003) ^ this.f29411b;
    }

    public String toString() {
        return "PostviewSettings{resolution=" + this.f29410a + ", inputFormat=" + this.f29411b + "}";
    }
}
