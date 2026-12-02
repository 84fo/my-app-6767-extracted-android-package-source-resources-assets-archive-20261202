package p608z0;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p547x0.InterfaceC12721c0;
import p549x2.C12778g;

/* JADX INFO: renamed from: z0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13635d {

    /* JADX INFO: renamed from: a */
    public static final int[] f49758a = {12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f49759b = {12445, 13632, 12344};

    /* JADX INFO: renamed from: c */
    public static final String f49760c;

    /* JADX INFO: renamed from: d */
    public static final String f49761d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC12721c0 f49762e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC12721c0 f49763f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC12721c0 f49764g;

    /* JADX INFO: renamed from: h */
    public static final float[] f49765h;

    /* JADX INFO: renamed from: i */
    public static final FloatBuffer f49766i;

    /* JADX INFO: renamed from: j */
    public static final float[] f49767j;

    /* JADX INFO: renamed from: k */
    public static final FloatBuffer f49768k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC13638g f49769l;

    /* JADX INFO: renamed from: z0.d$a */
    public class a implements InterfaceC12721c0 {
        @Override // p547x0.InterfaceC12721c0
        /* JADX INFO: renamed from: a */
        public String mo48454a(String str, String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* JADX INFO: renamed from: z0.d$b */
    public class b implements InterfaceC12721c0 {
        @Override // p547x0.InterfaceC12721c0
        /* JADX INFO: renamed from: a */
        public String mo48454a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: renamed from: z0.d$c */
    public class c implements InterfaceC12721c0 {
        @Override // p547x0.InterfaceC12721c0
        /* JADX INFO: renamed from: a */
        public String mo48454a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: renamed from: z0.d$d */
    public static class d extends f {
        public d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* JADX INFO: renamed from: z0.d$e */
    public enum e {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* JADX INFO: renamed from: z0.d$f */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public int f49774a;

        /* JADX INFO: renamed from: b */
        public int f49775b = -1;

        /* JADX INFO: renamed from: c */
        public int f49776c = -1;

        /* JADX INFO: renamed from: d */
        public int f49777d = -1;

        /* JADX WARN: Code duplicated, block: B:32:0x0078  */
        /* JADX WARN: Code duplicated, block: B:34:0x007d  */
        /* JADX WARN: Code duplicated, block: B:36:0x0082  */
        public f(String str, String str2) throws Throwable {
            int iM51895y;
            int iM51895y2;
            int iGlCreateProgram;
            try {
                iM51895y = C13635d.m51895y(35633, str);
                try {
                    iM51895y2 = C13635d.m51895y(35632, str2);
                    try {
                        iGlCreateProgram = GLES20.glCreateProgram();
                        try {
                            C13635d.m51877g("glCreateProgram");
                            GLES20.glAttachShader(iGlCreateProgram, iM51895y);
                            C13635d.m51877g("glAttachShader");
                            GLES20.glAttachShader(iGlCreateProgram, iM51895y2);
                            C13635d.m51877g("glAttachShader");
                            GLES20.glLinkProgram(iGlCreateProgram);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                            if (iArr[0] == 1) {
                                this.f49774a = iGlCreateProgram;
                                m51899c();
                            } else {
                                throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            if (iM51895y != -1) {
                                GLES20.glDeleteShader(iM51895y);
                            }
                            if (iM51895y2 != -1) {
                                GLES20.glDeleteShader(iM51895y2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        } catch (IllegalStateException e11) {
                            e = e11;
                            if (iM51895y != -1) {
                                GLES20.glDeleteShader(iM51895y);
                            }
                            if (iM51895y2 != -1) {
                                GLES20.glDeleteShader(iM51895y2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        }
                    } catch (IllegalArgumentException | IllegalStateException e12) {
                        e = e12;
                        iGlCreateProgram = -1;
                    }
                } catch (IllegalArgumentException | IllegalStateException e13) {
                    e = e13;
                    iM51895y2 = -1;
                    iGlCreateProgram = iM51895y2;
                    if (iM51895y != -1) {
                        GLES20.glDeleteShader(iM51895y);
                    }
                    if (iM51895y2 != -1) {
                        GLES20.glDeleteShader(iM51895y2);
                    }
                    if (iGlCreateProgram != -1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                    }
                    throw e;
                }
            } catch (IllegalArgumentException | IllegalStateException e14) {
                e = e14;
                iM51895y = -1;
                iM51895y2 = -1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m51899c() {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f49774a, "aPosition");
            this.f49777d = iGlGetAttribLocation;
            C13635d.m51880j(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f49774a, "uTransMatrix");
            this.f49775b = iGlGetUniformLocation;
            C13635d.m51880j(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f49774a, "uAlphaScale");
            this.f49776c = iGlGetUniformLocation2;
            C13635d.m51880j(iGlGetUniformLocation2, "uAlphaScale");
        }

        /* JADX INFO: renamed from: b */
        public void m51900b() {
            GLES20.glDeleteProgram(this.f49774a);
        }

        /* JADX INFO: renamed from: d */
        public void m51901d(float f10) {
            GLES20.glUniform1f(this.f49776c, f10);
            C13635d.m51877g("glUniform1f");
        }

        /* JADX INFO: renamed from: e */
        public void m51902e(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f49775b, 1, false, fArr, 0);
            C13635d.m51877g("glUniformMatrix4fv");
        }

        /* JADX INFO: renamed from: f */
        public void mo51903f() {
            GLES20.glUseProgram(this.f49774a);
            C13635d.m51877g("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f49777d);
            C13635d.m51877g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f49777d, 2, 5126, false, 0, (Buffer) C13635d.f49766i);
            C13635d.m51877g("glVertexAttribPointer");
            m51902e(C13635d.m51882l());
            m51901d(1.0f);
        }
    }

    /* JADX INFO: renamed from: z0.d$g */
    public static class g extends f {

        /* JADX INFO: renamed from: e */
        public int f49778e;

        /* JADX INFO: renamed from: f */
        public int f49779f;

        /* JADX INFO: renamed from: g */
        public int f49780g;

        public g(C5526k0 c5526k0, e eVar) {
            this(c5526k0, m51904g(c5526k0, eVar));
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC12721c0 m51904g(C5526k0 c5526k0, e eVar) {
            if (!c5526k0.m25246d()) {
                return C13635d.f49762e;
            }
            C12778g.m48582b(eVar != e.UNKNOWN, "No default sampler shader available for" + eVar);
            return eVar == e.YUV ? C13635d.f49764g : C13635d.f49763f;
        }

        /* JADX INFO: renamed from: c */
        public final void m51905c() {
            m51899c();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f49774a, "sTexture");
            this.f49778e = iGlGetUniformLocation;
            C13635d.m51880j(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f49774a, "aTextureCoord");
            this.f49780g = iGlGetAttribLocation;
            C13635d.m51880j(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f49774a, "uTexMatrix");
            this.f49779f = iGlGetUniformLocation2;
            C13635d.m51880j(iGlGetUniformLocation2, "uTexMatrix");
        }

        @Override // p608z0.C13635d.f
        /* JADX INFO: renamed from: f */
        public void mo51903f() {
            super.mo51903f();
            GLES20.glUniform1i(this.f49778e, 0);
            GLES20.glEnableVertexAttribArray(this.f49780g);
            C13635d.m51877g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f49780g, 2, 5126, false, 0, (Buffer) C13635d.f49768k);
            C13635d.m51877g("glVertexAttribPointer");
        }

        /* JADX INFO: renamed from: h */
        public void m51906h(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f49779f, 1, false, fArr, 0);
            C13635d.m51877g("glUniformMatrix4fv");
        }

        public g(C5526k0 c5526k0, InterfaceC12721c0 interfaceC12721c0) {
            super(c5526k0.m25246d() ? C13635d.f49761d : C13635d.f49760c, C13635d.m51892v(interfaceC12721c0));
            this.f49778e = -1;
            this.f49779f = -1;
            this.f49780g = -1;
            m51905c();
        }
    }

    static {
        Locale locale = Locale.US;
        f49760c = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f49761d = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f49762e = new a();
        f49763f = new b();
        f49764g = new c();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f49765h = fArr;
        f49766i = m51883m(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f49767j = fArr2;
        f49768k = m51883m(fArr2);
        f49769l = AbstractC13638g.m51911d(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    /* JADX INFO: renamed from: e */
    public static void m51875e(String str) {
        try {
            m51876f(str);
        } catch (IllegalStateException e10) {
            C5555r1.m25292d("GLUtils", e10.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m51876f(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    /* JADX INFO: renamed from: g */
    public static void m51877g(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(iGlGetError));
    }

    /* JADX INFO: renamed from: h */
    public static void m51878h(Thread thread) {
        C12778g.m48590j(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    /* JADX INFO: renamed from: i */
    public static void m51879i(AtomicBoolean atomicBoolean, boolean z10) {
        C12778g.m48590j(z10 == atomicBoolean.get(), z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    /* JADX INFO: renamed from: j */
    public static void m51880j(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalStateException("Unable to locate '" + str + "' in program");
    }

    /* JADX INFO: renamed from: k */
    public static int[] m51881k(String str, C5526k0 c5526k0) {
        int[] iArr = f49758a;
        if (c5526k0.m25245b() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f49759b;
            }
            C5555r1.m25300l("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public static float[] m51882l() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    /* JADX INFO: renamed from: m */
    public static FloatBuffer m51883m(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    /* JADX INFO: renamed from: n */
    public static EGLSurface m51884n(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        m51876f("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* JADX INFO: renamed from: o */
    public static Map<e, f> m51885o(C5526k0 c5526k0, Map<e, InterfaceC12721c0> map) {
        Object gVar;
        e eVar;
        HashMap map2 = new HashMap();
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            e eVar2 = eVarArrValues[i10];
            InterfaceC12721c0 interfaceC12721c0 = map.get(eVar2);
            if (interfaceC12721c0 != null) {
                gVar = new g(c5526k0, interfaceC12721c0);
            } else if (eVar2 == e.YUV || eVar2 == (eVar = e.DEFAULT)) {
                gVar = new g(c5526k0, eVar2);
            } else {
                C12778g.m48590j(eVar2 == e.UNKNOWN, "Unhandled input format: " + eVar2);
                if (c5526k0.m25246d()) {
                    gVar = new d();
                } else {
                    InterfaceC12721c0 interfaceC12721c1 = map.get(eVar);
                    gVar = interfaceC12721c1 != null ? new g(c5526k0, interfaceC12721c1) : new g(c5526k0, eVar);
                }
            }
            Log.d("GLUtils", "Shader program for input format " + eVar2 + " created: " + gVar);
            map2.put(eVar2, gVar);
        }
        return map2;
    }

    /* JADX INFO: renamed from: p */
    public static int m51886p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m51877g("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        m51877g("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m51877g("glTexParameter");
        return i10;
    }

    /* JADX INFO: renamed from: q */
    public static EGLSurface m51887q(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        m51876f("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* JADX INFO: renamed from: r */
    public static void m51888r(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        m51877g("glDeleteFramebuffers");
    }

    /* JADX INFO: renamed from: s */
    public static void m51889s(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        m51877g("glDeleteTextures");
    }

    /* JADX INFO: renamed from: t */
    public static int m51890t() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        m51877g("glGenFramebuffers");
        return iArr[0];
    }

    /* JADX INFO: renamed from: u */
    public static int m51891u() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m51877g("glGenTextures");
        return iArr[0];
    }

    /* JADX INFO: renamed from: v */
    public static String m51892v(InterfaceC12721c0 interfaceC12721c0) {
        try {
            String strMo48454a = interfaceC12721c0.mo48454a("sTexture", "vTextureCoord");
            if (strMo48454a != null && strMo48454a.contains("vTextureCoord") && strMo48454a.contains("sTexture")) {
                return strMo48454a;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m51893w() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return "0.0";
        }
        return ((String) C12778g.m48587g(matcher.group(1))) + "." + ((String) C12778g.m48587g(matcher.group(2)));
    }

    /* JADX INFO: renamed from: x */
    public static Size m51894x(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return new Size(m51896z(eGLDisplay, eGLSurface, 12375), m51896z(eGLDisplay, eGLSurface, 12374));
    }

    /* JADX INFO: renamed from: y */
    public static int m51895y(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        m51877g("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        C5555r1.m25300l("GLUtils", "Could not compile shader: " + str);
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + strGlGetShaderInfoLog);
    }

    /* JADX INFO: renamed from: z */
    public static int m51896z(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }
}
