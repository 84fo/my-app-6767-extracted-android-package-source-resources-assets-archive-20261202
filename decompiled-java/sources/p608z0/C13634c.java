package p608z0;

import android.opengl.EGLSurface;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13634c extends AbstractC13638g {

    /* JADX INFO: renamed from: a */
    public final EGLSurface f49755a;

    /* JADX INFO: renamed from: b */
    public final int f49756b;

    /* JADX INFO: renamed from: c */
    public final int f49757c;

    public C13634c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f49755a = eGLSurface;
        this.f49756b = i10;
        this.f49757c = i11;
    }

    @Override // p608z0.AbstractC13638g
    /* JADX INFO: renamed from: a */
    public EGLSurface mo51868a() {
        return this.f49755a;
    }

    @Override // p608z0.AbstractC13638g
    /* JADX INFO: renamed from: b */
    public int mo51869b() {
        return this.f49757c;
    }

    @Override // p608z0.AbstractC13638g
    /* JADX INFO: renamed from: c */
    public int mo51870c() {
        return this.f49756b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13638g) {
            AbstractC13638g abstractC13638g = (AbstractC13638g) obj;
            if (this.f49755a.equals(abstractC13638g.mo51868a()) && this.f49756b == abstractC13638g.mo51870c() && this.f49757c == abstractC13638g.mo51869b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f49755a.hashCode() ^ 1000003) * 1000003) ^ this.f49756b) * 1000003) ^ this.f49757c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f49755a + ", width=" + this.f49756b + ", height=" + this.f49757c + "}";
    }
}
