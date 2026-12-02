package p144g0;

import android.graphics.Rect;
import android.util.Size;
import p297n0.InterfaceC8525p0;

/* JADX INFO: renamed from: g0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5513h extends InterfaceC5524j2.a {

    /* JADX INFO: renamed from: a */
    public final Size f21632a;

    /* JADX INFO: renamed from: b */
    public final Rect f21633b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8525p0 f21634c;

    /* JADX INFO: renamed from: d */
    public final int f21635d;

    /* JADX INFO: renamed from: e */
    public final boolean f21636e;

    public C5513h(Size size, Rect rect, InterfaceC8525p0 interfaceC8525p0, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f21632a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f21633b = rect;
        this.f21634c = interfaceC8525p0;
        this.f21635d = i10;
        this.f21636e = z10;
    }

    @Override // p144g0.InterfaceC5524j2.a
    /* JADX INFO: renamed from: a */
    public InterfaceC8525p0 mo25209a() {
        return this.f21634c;
    }

    @Override // p144g0.InterfaceC5524j2.a
    /* JADX INFO: renamed from: b */
    public Rect mo25210b() {
        return this.f21633b;
    }

    @Override // p144g0.InterfaceC5524j2.a
    /* JADX INFO: renamed from: c */
    public Size mo25211c() {
        return this.f21632a;
    }

    @Override // p144g0.InterfaceC5524j2.a
    /* JADX INFO: renamed from: d */
    public boolean mo25212d() {
        return this.f21636e;
    }

    @Override // p144g0.InterfaceC5524j2.a
    /* JADX INFO: renamed from: e */
    public int mo25213e() {
        return this.f21635d;
    }

    public boolean equals(Object obj) {
        InterfaceC8525p0 interfaceC8525p0;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC5524j2.a) {
            InterfaceC5524j2.a aVar = (InterfaceC5524j2.a) obj;
            if (this.f21632a.equals(aVar.mo25211c()) && this.f21633b.equals(aVar.mo25210b()) && ((interfaceC8525p0 = this.f21634c) != null ? interfaceC8525p0.equals(aVar.mo25209a()) : aVar.mo25209a() == null) && this.f21635d == aVar.mo25213e() && this.f21636e == aVar.mo25212d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f21632a.hashCode() ^ 1000003) * 1000003) ^ this.f21633b.hashCode()) * 1000003;
        InterfaceC8525p0 interfaceC8525p0 = this.f21634c;
        return ((((iHashCode ^ (interfaceC8525p0 == null ? 0 : interfaceC8525p0.hashCode())) * 1000003) ^ this.f21635d) * 1000003) ^ (this.f21636e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f21632a + ", inputCropRect=" + this.f21633b + ", cameraInternal=" + this.f21634c + ", rotationDegrees=" + this.f21635d + ", mirroring=" + this.f21636e + "}";
    }
}
