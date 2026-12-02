package p282m0;

import android.graphics.Bitmap;
import p547x0.AbstractC12719b0;

/* JADX INFO: renamed from: m0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7728a extends C7758k.b {

    /* JADX INFO: renamed from: a */
    public final AbstractC12719b0<Bitmap> f29381a;

    /* JADX INFO: renamed from: b */
    public final int f29382b;

    public C7728a(AbstractC12719b0<Bitmap> abstractC12719b0, int i10) {
        if (abstractC12719b0 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f29381a = abstractC12719b0;
        this.f29382b = i10;
    }

    @Override // p282m0.C7758k.b
    /* JADX INFO: renamed from: a */
    public int mo31895a() {
        return this.f29382b;
    }

    @Override // p282m0.C7758k.b
    /* JADX INFO: renamed from: b */
    public AbstractC12719b0<Bitmap> mo31896b() {
        return this.f29381a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7758k.b) {
            C7758k.b bVar = (C7758k.b) obj;
            if (this.f29381a.equals(bVar.mo31896b()) && this.f29382b == bVar.mo31895a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29381a.hashCode() ^ 1000003) * 1000003) ^ this.f29382b;
    }

    public String toString() {
        return "In{packet=" + this.f29381a + ", jpegQuality=" + this.f29382b + "}";
    }
}
