package p282m0;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p353p0.C9825g;
import p493v0.C11955c;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C7744f0 implements InterfaceC12717a0<a, C5507f1.i> {

    /* JADX INFO: renamed from: m0.f0$a */
    public static abstract class a {
        /* JADX INFO: renamed from: c */
        public static a m31954c(AbstractC12719b0<byte[]> abstractC12719b0, C5507f1.h hVar) {
            return new C7740e(abstractC12719b0, hVar);
        }

        /* JADX INFO: renamed from: a */
        public abstract C5507f1.h mo31946a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC12719b0<byte[]> mo31947b();
    }

    /* JADX INFO: renamed from: b */
    public static void m31952b(File file, byte[] bArr) throws C5515h1 {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new C11955c().m46359b(bArr));
                fileOutputStream.close();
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
        }
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5507f1.i apply(a aVar) throws C5515h1 {
        AbstractC12719b0<byte[]> abstractC12719b0Mo31947b = aVar.mo31947b();
        C5507f1.h hVarMo31946a = aVar.mo31946a();
        File fileM32112e = C7790z.m32112e(hVarMo31946a);
        m31952b(fileM32112e, abstractC12719b0Mo31947b.mo48441c());
        C9825g c9825gMo48442d = abstractC12719b0Mo31947b.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        C7790z.m32119l(fileM32112e, c9825gMo48442d, hVarMo31946a, abstractC12719b0Mo31947b.mo48444f());
        return new C5507f1.i(C7790z.m32117j(fileM32112e, hVarMo31946a), Barcode.FORMAT_QR_CODE);
    }
}
