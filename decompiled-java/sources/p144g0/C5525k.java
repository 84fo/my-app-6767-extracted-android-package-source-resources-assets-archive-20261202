package p144g0;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: g0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5525k extends C5572v2.h {

    /* JADX INFO: renamed from: a */
    public final Rect f21662a;

    /* JADX INFO: renamed from: b */
    public final int f21663b;

    /* JADX INFO: renamed from: c */
    public final int f21664c;

    /* JADX INFO: renamed from: d */
    public final boolean f21665d;

    /* JADX INFO: renamed from: e */
    public final Matrix f21666e;

    /* JADX INFO: renamed from: f */
    public final boolean f21667f;

    public C5525k(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f21662a = rect;
        this.f21663b = i10;
        this.f21664c = i11;
        this.f21665d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f21666e = matrix;
        this.f21667f = z11;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: a */
    public Rect mo25237a() {
        return this.f21662a;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: b */
    public int mo25238b() {
        return this.f21663b;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: c */
    public Matrix mo25239c() {
        return this.f21666e;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: d */
    public int mo25240d() {
        return this.f21664c;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: e */
    public boolean mo25241e() {
        return this.f21665d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5572v2.h) {
            C5572v2.h hVar = (C5572v2.h) obj;
            if (this.f21662a.equals(hVar.mo25237a()) && this.f21663b == hVar.mo25238b() && this.f21664c == hVar.mo25240d() && this.f21665d == hVar.mo25241e() && this.f21666e.equals(hVar.mo25239c()) && this.f21667f == hVar.mo25242f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p144g0.C5572v2.h
    /* JADX INFO: renamed from: f */
    public boolean mo25242f() {
        return this.f21667f;
    }

    public int hashCode() {
        return ((((((((((this.f21662a.hashCode() ^ 1000003) * 1000003) ^ this.f21663b) * 1000003) ^ this.f21664c) * 1000003) ^ (this.f21665d ? 1231 : 1237)) * 1000003) ^ this.f21666e.hashCode()) * 1000003) ^ (this.f21667f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f21662a + ", getRotationDegrees=" + this.f21663b + ", getTargetRotation=" + this.f21664c + ", hasCameraTransform=" + this.f21665d + ", getSensorToBufferTransform=" + this.f21666e + ", isMirroring=" + this.f21667f + "}";
    }
}
