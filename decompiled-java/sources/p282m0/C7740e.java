package p282m0;

import p144g0.C5507f1;
import p547x0.AbstractC12719b0;

/* JADX INFO: renamed from: m0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7740e extends C7744f0.a {

    /* JADX INFO: renamed from: a */
    public final AbstractC12719b0<byte[]> f29407a;

    /* JADX INFO: renamed from: b */
    public final C5507f1.h f29408b;

    public C7740e(AbstractC12719b0<byte[]> abstractC12719b0, C5507f1.h hVar) {
        if (abstractC12719b0 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f29407a = abstractC12719b0;
        if (hVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f29408b = hVar;
    }

    @Override // p282m0.C7744f0.a
    /* JADX INFO: renamed from: a */
    public C5507f1.h mo31946a() {
        return this.f29408b;
    }

    @Override // p282m0.C7744f0.a
    /* JADX INFO: renamed from: b */
    public AbstractC12719b0<byte[]> mo31947b() {
        return this.f29407a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7744f0.a) {
            C7744f0.a aVar = (C7744f0.a) obj;
            if (this.f29407a.equals(aVar.mo31947b()) && this.f29408b.equals(aVar.mo31946a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29407a.hashCode() ^ 1000003) * 1000003) ^ this.f29408b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f29407a + ", outputFileOptions=" + this.f29408b + "}";
    }
}
