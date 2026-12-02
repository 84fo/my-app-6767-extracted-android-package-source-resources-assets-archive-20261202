package p607z;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.C0299e;
import androidx.camera.core.C0300f;
import androidx.camera.core.InterfaceC0298d;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p001a0.C0008c0;
import p036c0.C1434e;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8502k2;
import p297n0.C8523o3;
import p297n0.InterfaceC8496j2;
import p353p0.C9823e;
import p372q0.C10212c;
import p447t0.C11161a;
import p518w0.C12395f;
import p518w0.InterfaceC12392c;

/* JADX INFO: renamed from: z.m6 */
/* JADX INFO: loaded from: classes.dex */
public final class C13538m6 implements InterfaceC13506i6 {

    /* JADX INFO: renamed from: a */
    public final C0008c0 f49348a;

    /* JADX INFO: renamed from: b */
    public final Executor f49349b;

    /* JADX INFO: renamed from: c */
    public final C12395f f49350c;

    /* JADX INFO: renamed from: d */
    public boolean f49351d = false;

    /* JADX INFO: renamed from: e */
    public boolean f49352e = false;

    /* JADX INFO: renamed from: f */
    public boolean f49353f;

    /* JADX INFO: renamed from: g */
    public boolean f49354g;

    /* JADX INFO: renamed from: h */
    public C0300f f49355h;

    /* JADX INFO: renamed from: i */
    public AbstractC8551u1 f49356i;

    /* JADX INFO: renamed from: j */
    public b f49357j;

    /* JADX INFO: renamed from: z.m6$a */
    public class a extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f49358a;

        public a(b bVar) {
            this.f49358a = bVar;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                this.f49358a.m51537d(C11161a.m43950c(inputSurface, 1));
            }
        }
    }

    /* JADX INFO: renamed from: z.m6$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public ImageWriter f49360a;

        /* JADX INFO: renamed from: b */
        public final AtomicBoolean f49361b = new AtomicBoolean(true);

        /* JADX INFO: renamed from: c */
        public final Executor f49362c;

        public b(Executor executor) {
            this.f49362c = executor;
        }

        /* JADX INFO: renamed from: b */
        public void m51535b() {
            this.f49361b.set(false);
        }

        /* JADX INFO: renamed from: c */
        public boolean m51536c(final InterfaceC0298d interfaceC0298d) {
            ImageWriter imageWriter;
            Image imageMo1440q = interfaceC0298d.mo1440q();
            if (this.f49361b.get() && (imageWriter = this.f49360a) != null && imageMo1440q != null) {
                try {
                    C11161a.m43951d(imageWriter, imageMo1440q);
                    C11161a.m43952e(this.f49360a, new ImageWriter.OnImageReleasedListener() { // from class: z.n6
                        @Override // android.media.ImageWriter.OnImageReleasedListener
                        public final void onImageReleased(ImageWriter imageWriter2) {
                            interfaceC0298d.close();
                        }
                    }, this.f49362c);
                    return true;
                } catch (IllegalStateException e10) {
                    C5555r1.m25291c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m51537d(ImageWriter imageWriter) {
            if (this.f49361b.get()) {
                if (this.f49360a != null) {
                    C5555r1.m25300l("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                    this.f49360a.close();
                }
                this.f49360a = imageWriter;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m51538e() {
            m51535b();
            ImageWriter imageWriter = this.f49360a;
            if (imageWriter != null) {
                imageWriter.close();
            }
        }
    }

    public C13538m6(C0008c0 c0008c0, Executor executor) {
        this.f49353f = false;
        this.f49354g = false;
        this.f49348a = c0008c0;
        this.f49349b = executor;
        this.f49353f = C13554o6.m51570a(c0008c0, 4);
        this.f49354g = C1434e.m7711b(ZslDisablerQuirk.class) != null;
        this.f49350c = new C12395f(3, new InterfaceC12392c.a() { // from class: z.l6
            @Override // p518w0.InterfaceC12392c.a
            /* JADX INFO: renamed from: a */
            public final void mo47848a(Object obj) {
                ((InterfaceC0298d) obj).close();
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m51528i(C13538m6 c13538m6, InterfaceC8496j2 interfaceC8496j2) {
        c13538m6.getClass();
        try {
            InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
            if (interfaceC0298dMo1454b != null) {
                c13538m6.f49350c.mo47831b(interfaceC0298dMo1454b);
            }
        } catch (IllegalStateException e10) {
            C5555r1.m25291c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m51529j(C0300f c0300f, b bVar) {
        c0300f.m1471j();
        bVar.m51538e();
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: a */
    public boolean mo51457a() {
        return this.f49351d;
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: b */
    public void mo51458b(C8523o3.b bVar) {
        m51530k();
        if (this.f49351d) {
            bVar.m35028B(1);
            return;
        }
        if (this.f49354g) {
            bVar.m35028B(1);
            return;
        }
        Map<Integer, Size> mapM51532m = m51532m(this.f49348a);
        if (!this.f49353f || mapM51532m.isEmpty() || !mapM51532m.containsKey(34) || !m51533n(this.f49348a, 34)) {
            bVar.m35028B(1);
            return;
        }
        Size size = mapM51532m.get(34);
        C0299e c0299e = new C0299e(size.getWidth(), size.getHeight(), 34, 9);
        final C0300f c0300f = new C0300f(c0299e);
        Surface surface = c0300f.getSurface();
        Objects.requireNonNull(surface);
        C8502k2 c8502k2 = new C8502k2(surface, new Size(c0300f.getWidth(), c0300f.getHeight()), 34);
        final b bVar2 = new b(this.f49349b);
        this.f49355h = c0300f;
        this.f49356i = c8502k2;
        this.f49357j = bVar2;
        c0300f.mo1458f(new InterfaceC8496j2.a() { // from class: z.j6
            @Override // p297n0.InterfaceC8496j2.a
            /* JADX INFO: renamed from: a */
            public final void mo25052a(InterfaceC8496j2 interfaceC8496j2) {
                C13538m6.m51528i(this.f49275a, interfaceC8496j2);
            }
        }, C10212c.m40917d());
        c8502k2.m35151k().mo39979a(new Runnable() { // from class: z.k6
            @Override // java.lang.Runnable
            public final void run() {
                C13538m6.m51529j(c0300f, bVar2);
            }
        }, this.f49349b);
        bVar.m35041l(c8502k2);
        bVar.m35034e(c0299e.m1462m());
        bVar.m35040k(new a(bVar2));
        bVar.m35052x(new InputConfiguration(c0300f.getWidth(), c0300f.getHeight(), c0300f.mo1455c()));
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: c */
    public void mo51459c() {
        m51530k();
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: d */
    public void mo51460d(boolean z10) {
        this.f49352e = z10;
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: e */
    public void mo51461e(boolean z10) {
        if (this.f49351d != z10 && z10) {
            m51531l();
        }
        this.f49351d = z10;
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: f */
    public InterfaceC0298d mo51462f() {
        try {
            return this.f49350c.mo47830a();
        } catch (NoSuchElementException unused) {
            C5555r1.m25291c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: g */
    public boolean mo51463g(InterfaceC0298d interfaceC0298d) {
        b bVar = this.f49357j;
        if (bVar != null) {
            return bVar.m51536c(interfaceC0298d);
        }
        return false;
    }

    @Override // p607z.InterfaceC13506i6
    /* JADX INFO: renamed from: h */
    public boolean mo51464h() {
        return this.f49352e;
    }

    /* JADX INFO: renamed from: k */
    public final void m51530k() {
        C0300f c0300f = this.f49355h;
        if (c0300f != null) {
            c0300f.mo1456d();
            this.f49355h = null;
        }
        b bVar = this.f49357j;
        if (bVar != null) {
            bVar.m51535b();
            this.f49357j = null;
        }
        m51531l();
        AbstractC8551u1 abstractC8551u1 = this.f49356i;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
            this.f49356i = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m51531l() {
        C12395f c12395f = this.f49350c;
        while (!c12395f.isEmpty()) {
            c12395f.mo47830a().close();
        }
    }

    /* JADX INFO: renamed from: m */
    public final Map<Integer, Size> m51532m(C0008c0 c0008c0) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) c0008c0.m9a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            C5555r1.m25291c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new C9823e(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m51533n(C0008c0 c0008c0, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c0008c0.m9a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }
}
