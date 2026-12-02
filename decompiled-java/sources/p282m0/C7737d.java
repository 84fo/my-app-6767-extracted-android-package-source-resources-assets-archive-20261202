package p282m0;

import androidx.camera.core.InterfaceC0298d;
import p547x0.AbstractC12719b0;

/* JADX INFO: renamed from: m0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7737d extends C7732b0.a {

    /* JADX INFO: renamed from: a */
    public final AbstractC12719b0<InterfaceC0298d> f29396a;

    /* JADX INFO: renamed from: b */
    public final int f29397b;

    public C7737d(AbstractC12719b0<InterfaceC0298d> abstractC12719b0, int i10) {
        if (abstractC12719b0 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f29396a = abstractC12719b0;
        this.f29397b = i10;
    }

    @Override // p282m0.C7732b0.a
    /* JADX INFO: renamed from: a */
    public int mo31920a() {
        return this.f29397b;
    }

    @Override // p282m0.C7732b0.a
    /* JADX INFO: renamed from: b */
    public AbstractC12719b0<InterfaceC0298d> mo31921b() {
        return this.f29396a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7732b0.a) {
            C7732b0.a aVar = (C7732b0.a) obj;
            if (this.f29396a.equals(aVar.mo31921b()) && this.f29397b == aVar.mo31920a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29396a.hashCode() ^ 1000003) * 1000003) ^ this.f29397b;
    }

    public String toString() {
        return "In{packet=" + this.f29396a + ", jpegQuality=" + this.f29397b + "}";
    }
}
