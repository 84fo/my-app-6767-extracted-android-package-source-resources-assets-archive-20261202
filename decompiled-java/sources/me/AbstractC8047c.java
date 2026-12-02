package me;

import java.io.InputStream;
import java.io.OutputStream;
import je.C6866n;

/* JADX INFO: renamed from: me.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8047c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: a */
    public long m32823a(AbstractC8046b abstractC8046b) throws X {
        C6866n.m28866l(abstractC8046b);
        C8050f c8050fM32830a = C8050f.m32830a();
        try {
            long jM32826b = C8048d.m32826b((InputStream) c8050fM32830a.m32831b(mo32824b()), (OutputStream) c8050fM32830a.m32831b(abstractC8046b.mo32821a()));
            c8050fM32830a.close();
            return jM32826b;
        } catch (Throwable th2) {
            try {
                throw c8050fM32830a.m32832c(th2);
            } catch (Throwable th3) {
                c8050fM32830a.close();
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InputStream mo32824b();
}
