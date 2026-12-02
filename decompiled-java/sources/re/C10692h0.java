package re;

import cf.C1606h0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import java.io.IOException;
import java.security.GeneralSecurityException;
import ye.C13206d0;
import ye.C13224m0;
import ye.C13231q;

/* JADX INFO: renamed from: re.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10692h0 {
    /* JADX INFO: renamed from: a */
    public static AbstractC10709x m42107a(byte[] bArr) throws GeneralSecurityException {
        try {
            return C13206d0.m50412c().m50418i(C13224m0.m50580b(C1606h0.m8546j0(bArr, C2809p.m14392b())));
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m42108b(AbstractC10709x abstractC10709x) {
        return abstractC10709x instanceof C13231q ? ((C13231q) abstractC10709x).m50599b().m50582d().m13732n() : ((C13224m0) C13206d0.m50412c().m50424o(abstractC10709x, C13224m0.class)).m50582d().m13732n();
    }
}
