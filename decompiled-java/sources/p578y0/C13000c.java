package p578y0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Map;
import p144g0.C5518i0;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.InterfaceC5524j2;
import p547x0.C12766z;
import p547x0.InterfaceC12721c0;
import p549x2.C12778g;
import p608z0.AbstractC13636e;
import p608z0.AbstractC13638g;
import p608z0.C13635d;

/* JADX INFO: renamed from: y0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13000c extends C12766z {

    /* JADX INFO: renamed from: n */
    public int f47637n = -1;

    /* JADX INFO: renamed from: o */
    public int f47638o = -1;

    /* JADX INFO: renamed from: p */
    public final C5518i0 f47639p;

    /* JADX INFO: renamed from: q */
    public final C5518i0 f47640q;

    public C13000c(C5518i0 c5518i0, C5518i0 c5518i1) {
        this.f47639p = c5518i0;
        this.f47640q = c5518i1;
    }

    /* JADX INFO: renamed from: u */
    public static float[] m49623u(Size size, Size size2, C5518i0 c5518i0) {
        float[] fArrM51882l = C13635d.m51882l();
        float[] fArrM51882l2 = C13635d.m51882l();
        float[] fArrM51882l3 = C13635d.m51882l();
        Matrix.scaleM(fArrM51882l, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (c5518i0.m25221c().f46429a.floatValue() != 0.0f || c5518i0.m25221c().f46430b.floatValue() != 0.0f) {
            Matrix.translateM(fArrM51882l2, 0, c5518i0.m25220b().f46429a.floatValue() / c5518i0.m25221c().f46429a.floatValue(), c5518i0.m25220b().f46430b.floatValue() / c5518i0.m25221c().f46430b.floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArrM51882l3, 0, fArrM51882l, 0, fArrM51882l2, 0);
        return fArrM51882l3;
    }

    @Override // p547x0.C12766z
    /* JADX INFO: renamed from: h */
    public AbstractC13636e mo48542h(C5526k0 c5526k0, Map<C13635d.e, InterfaceC12721c0> map) throws Throwable {
        AbstractC13636e abstractC13636eMo48542h = super.mo48542h(c5526k0, map);
        this.f47637n = C13635d.m51886p();
        this.f47638o = C13635d.m51886p();
        return abstractC13636eMo48542h;
    }

    @Override // p547x0.C12766z
    /* JADX INFO: renamed from: k */
    public void mo48545k() {
        super.mo48545k();
        this.f47637n = -1;
        this.f47638o = -1;
    }

    /* JADX INFO: renamed from: t */
    public int m49624t(boolean z10) {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        return z10 ? this.f47637n : this.f47638o;
    }

    /* JADX INFO: renamed from: v */
    public void m49625v(long j10, Surface surface, InterfaceC5524j2 interfaceC5524j2, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        AbstractC13638g abstractC13638gM48540f = m48540f(surface);
        if (abstractC13638gM48540f == C13635d.f49769l) {
            abstractC13638gM48540f = m48537c(surface);
            if (abstractC13638gM48540f == null) {
                return;
            } else {
                this.f46413b.put(surface, abstractC13638gM48540f);
            }
        }
        AbstractC13638g abstractC13638g = abstractC13638gM48540f;
        if (surface != this.f46420i) {
            m48543i(abstractC13638g.mo51868a());
            this.f46420i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        m49626w(abstractC13638g, interfaceC5524j2, surfaceTexture, this.f47639p, this.f47637n, true);
        m49626w(abstractC13638g, interfaceC5524j2, surfaceTexture2, this.f47640q, this.f47638o, false);
        EGLExt.eglPresentationTimeANDROID(this.f46415d, abstractC13638g.mo51868a(), j10);
        if (EGL14.eglSwapBuffers(this.f46415d, abstractC13638g.mo51868a())) {
            return;
        }
        C5555r1.m25300l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m48547m(surface, false);
    }

    /* JADX INFO: renamed from: w */
    public final void m49626w(AbstractC13638g abstractC13638g, InterfaceC5524j2 interfaceC5524j2, SurfaceTexture surfaceTexture, C5518i0 c5518i0, int i10, boolean z10) {
        m48553s(i10);
        GLES20.glViewport(0, 0, abstractC13638g.mo51870c(), abstractC13638g.mo51869b());
        GLES20.glScissor(0, 0, abstractC13638g.mo51870c(), abstractC13638g.mo51869b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        interfaceC5524j2.mo25232W(fArr2, fArr, z10);
        C13635d.f fVar = (C13635d.f) C12778g.m48587g(this.f46422k);
        if (fVar instanceof C13635d.g) {
            ((C13635d.g) fVar).m51906h(fArr2);
        }
        fVar.m51902e(m49623u(new Size((int) (abstractC13638g.mo51870c() * c5518i0.m25221c().f46429a.floatValue()), (int) (abstractC13638g.mo51869b() * c5518i0.m25221c().f46430b.floatValue())), new Size(abstractC13638g.mo51870c(), abstractC13638g.mo51869b()), c5518i0));
        fVar.m51901d(c5518i0.m25219a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        C13635d.m51877g("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
