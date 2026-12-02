package me;

import java.io.OutputStream;
import je.C6866n;

/* JADX INFO: renamed from: me.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8046b {
    /* JADX INFO: renamed from: a */
    public abstract OutputStream mo32821a();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: b */
    public void m32822b(byte[] bArr) throws X {
        C6866n.m28866l(bArr);
        C8050f c8050fM32830a = C8050f.m32830a();
        try {
            OutputStream outputStream = (OutputStream) c8050fM32830a.m32831b(mo32821a());
            outputStream.write(bArr);
            outputStream.flush();
            c8050fM32830a.close();
        } catch (Throwable th2) {
            try {
                throw c8050fM32830a.m32832c(th2);
            } catch (Throwable th3) {
                c8050fM32830a.close();
                throw th3;
            }
        }
    }
}
