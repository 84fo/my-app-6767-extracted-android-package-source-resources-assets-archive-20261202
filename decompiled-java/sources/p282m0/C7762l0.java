package p282m0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.InterfaceC0298d;
import java.io.IOException;
import p144g0.C5515h1;
import p297n0.InterfaceC8464e0;
import p353p0.C9819a0;
import p353p0.C9825g;
import p433s0.C10855c;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;
import p549x2.C12778g;

/* JADX INFO: renamed from: m0.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7762l0 implements InterfaceC12717a0<C7781u0.b, AbstractC12719b0<InterfaceC0298d>> {
    /* JADX INFO: renamed from: b */
    public static AbstractC12719b0<InterfaceC0298d> m31993b(C7783v0 c7783v0, C9825g c9825g, InterfaceC0298d interfaceC0298d) {
        return AbstractC12719b0.m48448k(interfaceC0298d, c9825g, c7783v0.m32040b(), c7783v0.m32044f(), c7783v0.m32046h(), m31995d(interfaceC0298d));
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC12719b0<InterfaceC0298d> m31994c(C7783v0 c7783v0, C9825g c9825g, InterfaceC0298d interfaceC0298d) {
        Size size = new Size(interfaceC0298d.getWidth(), interfaceC0298d.getHeight());
        int iM32044f = c7783v0.m32044f() - c9825g.m39301s();
        Size sizeM31996e = m31996e(iM32044f, size);
        Matrix matrixM39241d = C9819a0.m39241d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeM31996e.getWidth(), sizeM31996e.getHeight()), iM32044f);
        return AbstractC12719b0.m48449l(interfaceC0298d, c9825g, sizeM31996e, m31997f(c7783v0.m32040b(), matrixM39241d), c9825g.m39301s(), m31998g(c7783v0.m32046h(), matrixM39241d), m31995d(interfaceC0298d));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC8464e0 m31995d(InterfaceC0298d interfaceC0298d) {
        return interfaceC0298d.mo1438L2() instanceof C10855c ? ((C10855c) interfaceC0298d.mo1438L2()).m42778f() : InterfaceC8464e0.a.m34788k();
    }

    /* JADX INFO: renamed from: e */
    public static Size m31996e(int i10, Size size) {
        return C9819a0.m39246i(C9819a0.m39260w(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* JADX INFO: renamed from: f */
    public static Rect m31997f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: renamed from: g */
    public static Matrix m31998g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<InterfaceC0298d> apply(C7781u0.b bVar) throws C5515h1 {
        C9825g c9825gM39288j;
        InterfaceC0298d interfaceC0298dMo31968a = bVar.mo31968a();
        C7783v0 c7783v0Mo31969b = bVar.mo31969b();
        if (C12391b.m47841j(interfaceC0298dMo31968a.getFormat())) {
            try {
                c9825gM39288j = C9825g.m39288j(interfaceC0298dMo31968a);
                interfaceC0298dMo31968a.mo1432H1()[0].mo1434l().rewind();
            } catch (IOException e10) {
                throw new C5515h1(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            c9825gM39288j = null;
        }
        if (!C7738d0.f29399g.m46357b(interfaceC0298dMo31968a)) {
            return m31993b(c7783v0Mo31969b, c9825gM39288j, interfaceC0298dMo31968a);
        }
        C12778g.m48588h(c9825gM39288j, "JPEG image must have exif.");
        return m31994c(c7783v0Mo31969b, c9825gM39288j, interfaceC0298dMo31968a);
    }
}
