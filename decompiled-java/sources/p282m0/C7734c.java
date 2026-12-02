package p282m0;

import androidx.camera.core.InterfaceC0298d;
import p144g0.C5507f1;

/* JADX INFO: renamed from: m0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7734c extends C7788y.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0298d f29392a;

    /* JADX INFO: renamed from: b */
    public final int f29393b;

    /* JADX INFO: renamed from: c */
    public final C5507f1.h f29394c;

    public C7734c(InterfaceC0298d interfaceC0298d, int i10, C5507f1.h hVar) {
        if (interfaceC0298d == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f29392a = interfaceC0298d;
        this.f29393b = i10;
        if (hVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f29394c = hVar;
    }

    @Override // p282m0.C7788y.a
    /* JADX INFO: renamed from: a */
    public InterfaceC0298d mo31930a() {
        return this.f29392a;
    }

    @Override // p282m0.C7788y.a
    /* JADX INFO: renamed from: b */
    public C5507f1.h mo31931b() {
        return this.f29394c;
    }

    @Override // p282m0.C7788y.a
    /* JADX INFO: renamed from: c */
    public int mo31932c() {
        return this.f29393b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7788y.a) {
            C7788y.a aVar = (C7788y.a) obj;
            if (this.f29392a.equals(aVar.mo31930a()) && this.f29393b == aVar.mo31932c() && this.f29394c.equals(aVar.mo31931b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f29392a.hashCode() ^ 1000003) * 1000003) ^ this.f29393b) * 1000003) ^ this.f29394c.hashCode();
    }

    public String toString() {
        return "In{imageProxy=" + this.f29392a + ", rotationDegrees=" + this.f29393b + ", outputFileOptions=" + this.f29394c + "}";
    }
}
