package p282m0;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;
import p144g0.C5507f1;
import p297n0.AbstractC8549u;

/* JADX INFO: renamed from: m0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7755j extends AbstractC7763l1 {

    /* JADX INFO: renamed from: c */
    public final Executor f29436c;

    /* JADX INFO: renamed from: d */
    public final C5507f1.f f29437d;

    /* JADX INFO: renamed from: e */
    public final C5507f1.g f29438e;

    /* JADX INFO: renamed from: f */
    public final C5507f1.h f29439f;

    /* JADX INFO: renamed from: g */
    public final C5507f1.h f29440g;

    /* JADX INFO: renamed from: h */
    public final Rect f29441h;

    /* JADX INFO: renamed from: i */
    public final Matrix f29442i;

    /* JADX INFO: renamed from: j */
    public final int f29443j;

    /* JADX INFO: renamed from: k */
    public final int f29444k;

    /* JADX INFO: renamed from: l */
    public final int f29445l;

    /* JADX INFO: renamed from: m */
    public final boolean f29446m;

    /* JADX INFO: renamed from: n */
    public final List<AbstractC8549u> f29447n;

    public C7755j(Executor executor, C5507f1.f fVar, C5507f1.g gVar, C5507f1.h hVar, C5507f1.h hVar2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List<AbstractC8549u> list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f29436c = executor;
        this.f29437d = fVar;
        this.f29438e = gVar;
        this.f29439f = hVar;
        this.f29440g = hVar2;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f29441h = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f29442i = matrix;
        this.f29443j = i10;
        this.f29444k = i11;
        this.f29445l = i12;
        this.f29446m = z10;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.f29447n = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7763l1) {
            AbstractC7763l1 abstractC7763l1 = (AbstractC7763l1) obj;
            if (this.f29436c.equals(abstractC7763l1.mo31971g())) {
                abstractC7763l1.mo31974j();
                C5507f1.g gVar = this.f29438e;
                if (gVar != null ? gVar.equals(abstractC7763l1.mo31976l()) : abstractC7763l1.mo31976l() == null) {
                    C5507f1.h hVar = this.f29439f;
                    if (hVar != null ? hVar.equals(abstractC7763l1.mo31977m()) : abstractC7763l1.mo31977m() == null) {
                        C5507f1.h hVar2 = this.f29440g;
                        if (hVar2 != null ? hVar2.equals(abstractC7763l1.mo31979o()) : abstractC7763l1.mo31979o() == null) {
                            if (this.f29441h.equals(abstractC7763l1.mo31973i()) && this.f29442i.equals(abstractC7763l1.mo31980p()) && this.f29443j == abstractC7763l1.mo31978n() && this.f29444k == abstractC7763l1.mo31975k() && this.f29445l == abstractC7763l1.mo31972h() && this.f29446m == abstractC7763l1.mo31982t() && this.f29447n.equals(abstractC7763l1.mo31981q())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: g */
    public Executor mo31971g() {
        return this.f29436c;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: h */
    public int mo31972h() {
        return this.f29445l;
    }

    public int hashCode() {
        int iHashCode = (((this.f29436c.hashCode() ^ 1000003) * 1000003) ^ 0) * 1000003;
        C5507f1.g gVar = this.f29438e;
        int iHashCode2 = (iHashCode ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003;
        C5507f1.h hVar = this.f29439f;
        int iHashCode3 = (iHashCode2 ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003;
        C5507f1.h hVar2 = this.f29440g;
        return ((((((((((((((iHashCode3 ^ (hVar2 != null ? hVar2.hashCode() : 0)) * 1000003) ^ this.f29441h.hashCode()) * 1000003) ^ this.f29442i.hashCode()) * 1000003) ^ this.f29443j) * 1000003) ^ this.f29444k) * 1000003) ^ this.f29445l) * 1000003) ^ (this.f29446m ? 1231 : 1237)) * 1000003) ^ this.f29447n.hashCode();
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: i */
    public Rect mo31973i() {
        return this.f29441h;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: j */
    public C5507f1.f mo31974j() {
        return this.f29437d;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: k */
    public int mo31975k() {
        return this.f29444k;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: l */
    public C5507f1.g mo31976l() {
        return this.f29438e;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: m */
    public C5507f1.h mo31977m() {
        return this.f29439f;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: n */
    public int mo31978n() {
        return this.f29443j;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: o */
    public C5507f1.h mo31979o() {
        return this.f29440g;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: p */
    public Matrix mo31980p() {
        return this.f29442i;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: q */
    public List<AbstractC8549u> mo31981q() {
        return this.f29447n;
    }

    @Override // p282m0.AbstractC7763l1
    /* JADX INFO: renamed from: t */
    public boolean mo31982t() {
        return this.f29446m;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f29436c + ", inMemoryCallback=" + this.f29437d + ", onDiskCallback=" + this.f29438e + ", outputFileOptions=" + this.f29439f + ", secondaryOutputFileOptions=" + this.f29440g + ", cropRect=" + this.f29441h + ", sensorToBufferTransform=" + this.f29442i + ", rotationDegrees=" + this.f29443j + ", jpegQuality=" + this.f29444k + ", captureMode=" + this.f29445l + ", simultaneousCapture=" + this.f29446m + ", sessionConfigCameraCaptureCallbacks=" + this.f29447n + "}";
    }
}
