package p282m0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import androidx.camera.core.InterfaceC0298d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.y */
/* JADX INFO: loaded from: classes.dex */
public class C7788y implements InterfaceC12717a0<a, C5507f1.i> {

    /* JADX INFO: renamed from: a */
    public DngCreator f29529a;

    /* JADX INFO: renamed from: m0.y$a */
    public static abstract class a {
        /* JADX INFO: renamed from: d */
        public static a m32096d(InterfaceC0298d interfaceC0298d, int i10, C5507f1.h hVar) {
            return new C7734c(interfaceC0298d, i10, hVar);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC0298d mo31930a();

        /* JADX INFO: renamed from: b */
        public abstract C5507f1.h mo31931b();

        /* JADX INFO: renamed from: c */
        public abstract int mo31932c();
    }

    public C7788y(CameraCharacteristics cameraCharacteristics, CaptureResult captureResult) {
        this(new DngCreator(cameraCharacteristics, captureResult));
    }

    /* JADX INFO: renamed from: b */
    public static int m32093b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 90) {
            return 6;
        }
        if (i10 != 180) {
            return i10 != 270 ? 0 : 8;
        }
        return 3;
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5507f1.i apply(a aVar) {
        C5507f1.h hVarMo31931b = aVar.mo31931b();
        File fileM32112e = C7790z.m32112e(hVarMo31931b);
        m32095c(fileM32112e, aVar.mo31930a(), aVar.mo31932c());
        return new C5507f1.i(C7790z.m32117j(fileM32112e, hVarMo31931b), 32);
    }

    /* JADX INFO: renamed from: c */
    public final void m32095c(File file, InterfaceC0298d interfaceC0298d, int i10) {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.f29529a.setOrientation(m32093b(i10));
                    this.f29529a.writeImage(fileOutputStream, interfaceC0298d.mo1440q());
                    fileOutputStream.close();
                    interfaceC0298d.close();
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                throw new C5515h1(1, "Failed to write to temp file", e10);
            } catch (IllegalArgumentException e11) {
                throw new C5515h1(1, "Image with an unsupported format was used", e11);
            } catch (IllegalStateException e12) {
                throw new C5515h1(1, "Not enough metadata information has been set to write a well-formatted DNG file", e12);
            }
        } catch (Throwable th4) {
            interfaceC0298d.close();
            throw th4;
        }
    }

    public C7788y(DngCreator dngCreator) {
        this.f29529a = dngCreator;
    }
}
