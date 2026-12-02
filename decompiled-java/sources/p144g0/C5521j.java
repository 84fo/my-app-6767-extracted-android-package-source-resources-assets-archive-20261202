package p144g0;

import android.view.Surface;

/* JADX INFO: renamed from: g0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5521j extends C5572v2.g {

    /* JADX INFO: renamed from: a */
    public final int f21654a;

    /* JADX INFO: renamed from: b */
    public final Surface f21655b;

    public C5521j(int i10, Surface surface) {
        this.f21654a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f21655b = surface;
    }

    @Override // p144g0.C5572v2.g
    /* JADX INFO: renamed from: a */
    public int mo25227a() {
        return this.f21654a;
    }

    @Override // p144g0.C5572v2.g
    /* JADX INFO: renamed from: b */
    public Surface mo25228b() {
        return this.f21655b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5572v2.g) {
            C5572v2.g gVar = (C5572v2.g) obj;
            if (this.f21654a == gVar.mo25227a() && this.f21655b.equals(gVar.mo25228b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f21654a ^ 1000003) * 1000003) ^ this.f21655b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f21654a + ", surface=" + this.f21655b + "}";
    }
}
