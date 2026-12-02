package se;

import gf.C5927a;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: se.m0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10955m0 extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10958n0 f40529a;

    /* JADX INFO: renamed from: b */
    public final C5927a f40530b;

    /* JADX INFO: renamed from: c */
    public final Integer f40531c;

    public C10955m0(C10958n0 c10958n0, C5927a c5927a, Integer num) {
        this.f40529a = c10958n0;
        this.f40530b = c5927a;
        this.f40531c = num;
    }

    /* JADX INFO: renamed from: b */
    public static C10955m0 m43172b(C10958n0 c10958n0, Integer num) throws GeneralSecurityException {
        C5927a c5927aM26152a;
        if (c10958n0.m43177d() == C10958n0.a.f40534b) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            c5927aM26152a = C5927a.m26152a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (c10958n0.m43177d() != C10958n0.a.f40535c) {
                throw new GeneralSecurityException("Unknown Variant: " + c10958n0.m43177d());
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            c5927aM26152a = C5927a.m26152a(new byte[0]);
        }
        return new C10955m0(c10958n0, c5927aM26152a, num);
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40531c;
    }

    /* JADX INFO: renamed from: c */
    public C5927a m43173c() {
        return this.f40530b;
    }

    /* JADX INFO: renamed from: d */
    public C10958n0 m43174d() {
        return this.f40529a;
    }
}
