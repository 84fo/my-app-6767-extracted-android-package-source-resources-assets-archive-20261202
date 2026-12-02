package gf;

import java.math.BigInteger;
import re.C10684d0;

/* JADX INFO: renamed from: gf.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5928b {

    /* JADX INFO: renamed from: a */
    public final BigInteger f23012a;

    public C5928b(BigInteger bigInteger) {
        this.f23012a = bigInteger;
    }

    /* JADX INFO: renamed from: a */
    public static C5928b m26156a(BigInteger bigInteger, C10684d0 c10684d0) {
        if (c10684d0 != null) {
            return new C5928b(bigInteger);
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    /* JADX INFO: renamed from: b */
    public BigInteger m26157b(C10684d0 c10684d0) {
        if (c10684d0 != null) {
            return this.f23012a;
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
