package p297n0;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: n0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C8519o extends AbstractC8461d3 {

    /* JADX INFO: renamed from: a */
    public final Surface f32543a;

    /* JADX INFO: renamed from: b */
    public final Size f32544b;

    /* JADX INFO: renamed from: c */
    public final int f32545c;

    public C8519o(Surface surface, Size size, int i10) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f32543a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f32544b = size;
        this.f32545c = i10;
    }

    @Override // p297n0.AbstractC8461d3
    /* JADX INFO: renamed from: b */
    public int mo34775b() {
        return this.f32545c;
    }

    @Override // p297n0.AbstractC8461d3
    /* JADX INFO: renamed from: c */
    public Size mo34776c() {
        return this.f32544b;
    }

    @Override // p297n0.AbstractC8461d3
    /* JADX INFO: renamed from: d */
    public Surface mo34777d() {
        return this.f32543a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8461d3) {
            AbstractC8461d3 abstractC8461d3 = (AbstractC8461d3) obj;
            if (this.f32543a.equals(abstractC8461d3.mo34777d()) && this.f32544b.equals(abstractC8461d3.mo34776c()) && this.f32545c == abstractC8461d3.mo34775b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f32543a.hashCode() ^ 1000003) * 1000003) ^ this.f32544b.hashCode()) * 1000003) ^ this.f32545c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f32543a + ", size=" + this.f32544b + ", imageFormat=" + this.f32545c + "}";
    }
}
