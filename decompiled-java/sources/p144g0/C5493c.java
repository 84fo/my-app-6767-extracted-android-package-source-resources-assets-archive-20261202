package p144g0;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.C0295a;
import androidx.camera.core.InterfaceC0298d;
import java.util.concurrent.Executor;
import p297n0.InterfaceC8496j2;
import p353p0.C9833o;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: loaded from: classes.dex */
public class C5493c implements InterfaceC8496j2 {

    /* JADX INFO: renamed from: a */
    public final ImageReader f21503a;

    /* JADX INFO: renamed from: b */
    public final Object f21504b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f21505c = true;

    public C5493c(ImageReader imageReader) {
        this.f21503a = imageReader;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25038a(final C5493c c5493c, Executor executor, final InterfaceC8496j2.a aVar, ImageReader imageReader) {
        synchronized (c5493c.f21504b) {
            try {
                if (!c5493c.f21505c) {
                    executor.execute(new Runnable() { // from class: g0.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5493c.m25039h(this.f21494a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m25039h(C5493c c5493c, InterfaceC8496j2.a aVar) {
        c5493c.getClass();
        aVar.mo25052a(c5493c);
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: b */
    public InterfaceC0298d mo1454b() {
        Image imageAcquireLatestImage;
        synchronized (this.f21504b) {
            try {
                imageAcquireLatestImage = this.f21503a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!m25040i(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new C0295a(imageAcquireLatestImage);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: c */
    public int mo1455c() {
        int imageFormat;
        synchronized (this.f21504b) {
            imageFormat = this.f21503a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // p297n0.InterfaceC8496j2
    public void close() {
        synchronized (this.f21504b) {
            this.f21503a.close();
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: d */
    public void mo1456d() {
        synchronized (this.f21504b) {
            this.f21505c = true;
            this.f21503a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: e */
    public int mo1457e() {
        int maxImages;
        synchronized (this.f21504b) {
            maxImages = this.f21503a.getMaxImages();
        }
        return maxImages;
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: f */
    public void mo1458f(final InterfaceC8496j2.a aVar, final Executor executor) {
        synchronized (this.f21504b) {
            this.f21505c = false;
            this.f21503a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: g0.a
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C5493c.m25038a(this.f21474a, executor, aVar, imageReader);
                }
            }, C9833o.m39355a());
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: g */
    public InterfaceC0298d mo1459g() {
        Image imageAcquireNextImage;
        synchronized (this.f21504b) {
            try {
                imageAcquireNextImage = this.f21503a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!m25040i(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new C0295a(imageAcquireNextImage);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    public int getHeight() {
        int height;
        synchronized (this.f21504b) {
            height = this.f21503a.getHeight();
        }
        return height;
    }

    @Override // p297n0.InterfaceC8496j2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f21504b) {
            surface = this.f21503a.getSurface();
        }
        return surface;
    }

    @Override // p297n0.InterfaceC8496j2
    public int getWidth() {
        int width;
        synchronized (this.f21504b) {
            width = this.f21503a.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m25040i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }
}
