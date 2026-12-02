package re;

import cf.C1602f0;
import cf.C1610j0;
import cf.C1612k0;
import cf.EnumC1604g0;
import cf.EnumC1622p0;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: renamed from: re.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10694i0 {

    /* JADX INFO: renamed from: a */
    public static final Charset f39703a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static C1612k0.c m42109a(C1610j0.c cVar) {
        return C1612k0.c.m8637e0().m8645H(cVar.m8603e0().m8509f0()).m8644G(cVar.m8606h0()).m8643F(cVar.m8605g0()).m8642D(cVar.m8604f0()).build();
    }

    /* JADX INFO: renamed from: b */
    public static C1612k0 m42110b(C1610j0 c1610j0) {
        C1612k0.b bVarM8631F = C1612k0.m8626e0().m8631F(c1610j0.m8592h0());
        Iterator<C1610j0.c> it = c1610j0.m8591g0().iterator();
        while (it.hasNext()) {
            bVarM8631F.m8630D(m42109a(it.next()));
        }
        return bVarM8631F.build();
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m42111c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Barcode.FORMAT_UPC_E];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m42112d(C1610j0.c cVar) throws GeneralSecurityException {
        if (!cVar.m8607i0()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m8604f0())));
        }
        if (cVar.m8605g0() == EnumC1622p0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m8604f0())));
        }
        if (cVar.m8606h0() == EnumC1604g0.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m8604f0())));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m42113e(C1610j0 c1610j0) {
        int iM8592h0 = c1610j0.m8592h0();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        for (C1610j0.c cVar : c1610j0.m8591g0()) {
            if (cVar.m8606h0() == EnumC1604g0.ENABLED) {
                m42112d(cVar);
                if (cVar.m8604f0() == iM8592h0) {
                    if (z10) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z10 = true;
                }
                if (cVar.m8603e0().m8508e0() != C1602f0.c.ASYMMETRIC_PUBLIC) {
                    z11 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z10 && !z11) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
