package p547x0;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import com.github.luben.zstd.BuildConfig;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p549x2.C12774c;
import p549x2.C12778g;
import p608z0.AbstractC13636e;
import p608z0.AbstractC13638g;
import p608z0.C13635d;

/* JADX INFO: renamed from: x0.z */
/* JADX INFO: loaded from: classes.dex */
public class C12766z {

    /* JADX INFO: renamed from: c */
    public Thread f46414c;

    /* JADX INFO: renamed from: g */
    public EGLConfig f46418g;

    /* JADX INFO: renamed from: i */
    public Surface f46420i;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f46412a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final Map<Surface, AbstractC13638g> f46413b = new HashMap();

    /* JADX INFO: renamed from: d */
    public EGLDisplay f46415d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e */
    public EGLContext f46416e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f */
    public int[] f46417f = C13635d.f49758a;

    /* JADX INFO: renamed from: h */
    public EGLSurface f46419h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j */
    public Map<C13635d.e, C13635d.f> f46421j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k */
    public C13635d.f f46422k = null;

    /* JADX INFO: renamed from: l */
    public C13635d.e f46423l = C13635d.e.UNKNOWN;

    /* JADX INFO: renamed from: m */
    public int f46424m = -1;

    /* JADX INFO: renamed from: a */
    public final void m48535a(int i10) {
        GLES20.glActiveTexture(33984);
        C13635d.m51877g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        C13635d.m51877g("glBindTexture");
    }

    /* JADX INFO: renamed from: b */
    public final void m48536b(C5526k0 c5526k0, AbstractC13636e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f46415d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f46415d, iArr, 0, iArr, 1)) {
            this.f46415d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.mo51857c(iArr[0] + "." + iArr[1]);
        }
        int i10 = c5526k0.m25246d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f46415d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, c5526k0.m25246d() ? 2 : 8, 12325, 0, 12326, 0, 12352, c5526k0.m25246d() ? 64 : 4, 12610, c5526k0.m25246d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f46415d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, c5526k0.m25246d() ? 3 : 2, 12344}, 0);
        C13635d.m51876f("eglCreateContext");
        this.f46418g = eGLConfig;
        this.f46416e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f46415d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC13638g m48537c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f46415d;
            EGLConfig eGLConfig = this.f46418g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceM51887q = C13635d.m51887q(eGLDisplay, eGLConfig, surface, this.f46417f);
            Size sizeM51894x = C13635d.m51894x(this.f46415d, eGLSurfaceM51887q);
            return AbstractC13638g.m51911d(eGLSurfaceM51887q, sizeM51894x.getWidth(), sizeM51894x.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            C5555r1.m25301m("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48538d() {
        EGLDisplay eGLDisplay = this.f46415d;
        EGLConfig eGLConfig = this.f46418g;
        Objects.requireNonNull(eGLConfig);
        this.f46419h = C13635d.m51884n(eGLDisplay, eGLConfig, 1, 1);
    }

    /* JADX INFO: renamed from: e */
    public final C12774c<String, String> m48539e(C5526k0 c5526k0) {
        C13635d.m51879i(this.f46412a, false);
        try {
            m48536b(c5526k0, null);
            m48538d();
            m48543i(this.f46419h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f46415d, 12373);
            if (strGlGetString == null) {
                strGlGetString = BuildConfig.FLAVOR;
            }
            if (strEglQueryString == null) {
                strEglQueryString = BuildConfig.FLAVOR;
            }
            return new C12774c<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            C5555r1.m25301m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new C12774c<>(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
        } finally {
            m48546l();
        }
    }

    /* JADX INFO: renamed from: f */
    public AbstractC13638g m48540f(Surface surface) {
        C12778g.m48590j(this.f46413b.containsKey(surface), "The surface is not registered.");
        AbstractC13638g abstractC13638g = this.f46413b.get(surface);
        Objects.requireNonNull(abstractC13638g);
        return abstractC13638g;
    }

    /* JADX INFO: renamed from: g */
    public int m48541g() {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        return this.f46424m;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC13636e mo48542h(C5526k0 c5526k0, Map<C13635d.e, InterfaceC12721c0> map) throws Throwable {
        C13635d.m51879i(this.f46412a, false);
        AbstractC13636e.a aVarM51907a = AbstractC13636e.m51907a();
        try {
            if (c5526k0.m25246d()) {
                C12774c<String, String> c12774cM48539e = m48539e(c5526k0);
                String str = (String) C12778g.m48587g(c12774cM48539e.f46429a);
                String str2 = (String) C12778g.m48587g(c12774cM48539e.f46430b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    C5555r1.m25300l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    c5526k0 = C5526k0.f21669d;
                }
                this.f46417f = C13635d.m51881k(str2, c5526k0);
                aVarM51907a.mo51858d(str);
                aVarM51907a.mo51856b(str2);
            }
            m48536b(c5526k0, aVarM51907a);
            m48538d();
            m48543i(this.f46419h);
            aVarM51907a.mo51859e(C13635d.m51893w());
            this.f46421j = C13635d.m51885o(c5526k0, map);
            int iM51886p = C13635d.m51886p();
            this.f46424m = iM51886p;
            m48553s(iM51886p);
            this.f46414c = Thread.currentThread();
            this.f46412a.set(true);
            return aVarM51907a.mo51855a();
        } catch (IllegalArgumentException e10) {
            e = e10;
            m48546l();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            m48546l();
            throw e;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m48543i(EGLSurface eGLSurface) {
        C12778g.m48587g(this.f46415d);
        C12778g.m48587g(this.f46416e);
        if (!EGL14.eglMakeCurrent(this.f46415d, eGLSurface, eGLSurface, this.f46416e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m48544j(Surface surface) {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        if (this.f46413b.containsKey(surface)) {
            return;
        }
        this.f46413b.put(surface, C13635d.f49769l);
    }

    /* JADX INFO: renamed from: k */
    public void mo48545k() {
        if (this.f46412a.getAndSet(false)) {
            C13635d.m51878h(this.f46414c);
            m48546l();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m48546l() {
        Iterator<C13635d.f> it = this.f46421j.values().iterator();
        while (it.hasNext()) {
            it.next().m51900b();
        }
        this.f46421j = Collections.EMPTY_MAP;
        this.f46422k = null;
        if (!Objects.equals(this.f46415d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f46415d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (AbstractC13638g abstractC13638g : this.f46413b.values()) {
                if (!Objects.equals(abstractC13638g.mo51868a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f46415d, abstractC13638g.mo51868a())) {
                    C13635d.m51875e("eglDestroySurface");
                }
            }
            this.f46413b.clear();
            if (!Objects.equals(this.f46419h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f46415d, this.f46419h);
                this.f46419h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f46416e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f46415d, this.f46416e);
                this.f46416e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f46415d);
            this.f46415d = EGL14.EGL_NO_DISPLAY;
        }
        this.f46418g = null;
        this.f46424m = -1;
        this.f46423l = C13635d.e.UNKNOWN;
        this.f46420i = null;
        this.f46414c = null;
    }

    /* JADX INFO: renamed from: m */
    public void m48547m(Surface surface, boolean z10) {
        if (this.f46420i == surface) {
            this.f46420i = null;
            m48543i(this.f46419h);
        }
        AbstractC13638g abstractC13638gRemove = z10 ? this.f46413b.remove(surface) : this.f46413b.put(surface, C13635d.f49769l);
        if (abstractC13638gRemove == null || abstractC13638gRemove == C13635d.f49769l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f46415d, abstractC13638gRemove.mo51868a());
        } catch (RuntimeException e10) {
            C5555r1.m25301m("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m48548n(long j10, float[] fArr, Surface surface) {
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
        if (surface != this.f46420i) {
            m48543i(abstractC13638gM48540f.mo51868a());
            this.f46420i = surface;
            GLES20.glViewport(0, 0, abstractC13638gM48540f.mo51870c(), abstractC13638gM48540f.mo51869b());
            GLES20.glScissor(0, 0, abstractC13638gM48540f.mo51870c(), abstractC13638gM48540f.mo51869b());
        }
        C13635d.f fVar = (C13635d.f) C12778g.m48587g(this.f46422k);
        if (fVar instanceof C13635d.g) {
            ((C13635d.g) fVar).m51906h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        C13635d.m51877g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f46415d, abstractC13638gM48540f.mo51868a(), j10);
        if (EGL14.eglSwapBuffers(this.f46415d, abstractC13638gM48540f.mo51868a())) {
            return;
        }
        C5555r1.m25300l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m48547m(surface, false);
    }

    /* JADX INFO: renamed from: o */
    public void m48549o(C13635d.e eVar) {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        if (this.f46423l != eVar) {
            this.f46423l = eVar;
            m48553s(this.f46424m);
        }
    }

    /* JADX INFO: renamed from: p */
    public Bitmap m48550p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        m48551q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.m1424j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: q */
    public final void m48551q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        C12778g.m48582b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        C12778g.m48582b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iM51891u = C13635d.m51891u();
        GLES20.glActiveTexture(33985);
        C13635d.m51877g("glActiveTexture");
        GLES20.glBindTexture(3553, iM51891u);
        C13635d.m51877g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        C13635d.m51877g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iM51890t = C13635d.m51890t();
        GLES20.glBindFramebuffer(36160, iM51890t);
        C13635d.m51877g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iM51891u, 0);
        C13635d.m51877g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        C13635d.m51877g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f46424m);
        C13635d.m51877g("glBindTexture");
        this.f46420i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        C13635d.f fVar = (C13635d.f) C12778g.m48587g(this.f46422k);
        if (fVar instanceof C13635d.g) {
            ((C13635d.g) fVar).m51906h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        C13635d.m51877g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        C13635d.m51877g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        C13635d.m51889s(iM51891u);
        C13635d.m51888r(iM51890t);
        m48535a(this.f46424m);
    }

    /* JADX INFO: renamed from: r */
    public void m48552r(Surface surface) {
        C13635d.m51879i(this.f46412a, true);
        C13635d.m51878h(this.f46414c);
        m48547m(surface, true);
    }

    /* JADX INFO: renamed from: s */
    public void m48553s(int i10) {
        C13635d.f fVar = this.f46421j.get(this.f46423l);
        if (fVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f46423l);
        }
        if (this.f46422k != fVar) {
            this.f46422k = fVar;
            fVar.mo51903f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f46423l + ": " + this.f46422k);
        }
        m48535a(i10);
    }
}
