package p547x0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import p297n0.InterfaceC8464e0;
import p353p0.C9825g;

/* JADX INFO: renamed from: x0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12718b<T> extends AbstractC12719b0<T> {

    /* JADX INFO: renamed from: a */
    public final T f46274a;

    /* JADX INFO: renamed from: b */
    public final C9825g f46275b;

    /* JADX INFO: renamed from: c */
    public final int f46276c;

    /* JADX INFO: renamed from: d */
    public final Size f46277d;

    /* JADX INFO: renamed from: e */
    public final Rect f46278e;

    /* JADX INFO: renamed from: f */
    public final int f46279f;

    /* JADX INFO: renamed from: g */
    public final Matrix f46280g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8464e0 f46281h;

    public C12718b(T t8, C9825g c9825g, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC8464e0 interfaceC8464e0) {
        if (t8 == null) {
            throw new NullPointerException("Null data");
        }
        this.f46274a = t8;
        this.f46275b = c9825g;
        this.f46276c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f46277d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f46278e = rect;
        this.f46279f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f46280g = matrix;
        if (interfaceC8464e0 == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f46281h = interfaceC8464e0;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: a */
    public InterfaceC8464e0 mo48439a() {
        return this.f46281h;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: b */
    public Rect mo48440b() {
        return this.f46278e;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: c */
    public T mo48441c() {
        return this.f46274a;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: d */
    public C9825g mo48442d() {
        return this.f46275b;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: e */
    public int mo48443e() {
        return this.f46276c;
    }

    public boolean equals(Object obj) {
        C9825g c9825g;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12719b0) {
            AbstractC12719b0 abstractC12719b0 = (AbstractC12719b0) obj;
            if (this.f46274a.equals(abstractC12719b0.mo48441c()) && ((c9825g = this.f46275b) != null ? c9825g.equals(abstractC12719b0.mo48442d()) : abstractC12719b0.mo48442d() == null) && this.f46276c == abstractC12719b0.mo48443e() && this.f46277d.equals(abstractC12719b0.mo48446h()) && this.f46278e.equals(abstractC12719b0.mo48440b()) && this.f46279f == abstractC12719b0.mo48444f() && this.f46280g.equals(abstractC12719b0.mo48445g()) && this.f46281h.equals(abstractC12719b0.mo48439a())) {
                return true;
            }
        }
        return false;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: f */
    public int mo48444f() {
        return this.f46279f;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: g */
    public Matrix mo48445g() {
        return this.f46280g;
    }

    @Override // p547x0.AbstractC12719b0
    /* JADX INFO: renamed from: h */
    public Size mo48446h() {
        return this.f46277d;
    }

    public int hashCode() {
        int iHashCode = (this.f46274a.hashCode() ^ 1000003) * 1000003;
        C9825g c9825g = this.f46275b;
        return ((((((((((((iHashCode ^ (c9825g == null ? 0 : c9825g.hashCode())) * 1000003) ^ this.f46276c) * 1000003) ^ this.f46277d.hashCode()) * 1000003) ^ this.f46278e.hashCode()) * 1000003) ^ this.f46279f) * 1000003) ^ this.f46280g.hashCode()) * 1000003) ^ this.f46281h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f46274a + ", exif=" + this.f46275b + ", format=" + this.f46276c + ", size=" + this.f46277d + ", cropRect=" + this.f46278e + ", rotationDegrees=" + this.f46279f + ", sensorToBufferTransform=" + this.f46280g + ", cameraCaptureResult=" + this.f46281h + "}";
    }
}
