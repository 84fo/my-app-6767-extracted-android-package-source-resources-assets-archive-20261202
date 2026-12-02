package p282m0;

import androidx.camera.core.InterfaceC0298d;

/* JADX INFO: renamed from: m0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7749h extends C7781u0.b {

    /* JADX INFO: renamed from: a */
    public final C7783v0 f29426a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0298d f29427b;

    public C7749h(C7783v0 c7783v0, InterfaceC0298d interfaceC0298d) {
        if (c7783v0 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f29426a = c7783v0;
        if (interfaceC0298d == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f29427b = interfaceC0298d;
    }

    @Override // p282m0.C7781u0.b
    /* JADX INFO: renamed from: a */
    public InterfaceC0298d mo31968a() {
        return this.f29427b;
    }

    @Override // p282m0.C7781u0.b
    /* JADX INFO: renamed from: b */
    public C7783v0 mo31969b() {
        return this.f29426a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7781u0.b) {
            C7781u0.b bVar = (C7781u0.b) obj;
            if (this.f29426a.equals(bVar.mo31969b()) && this.f29427b.equals(bVar.mo31968a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29426a.hashCode() ^ 1000003) * 1000003) ^ this.f29427b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f29426a + ", imageProxy=" + this.f29427b + "}";
    }
}
