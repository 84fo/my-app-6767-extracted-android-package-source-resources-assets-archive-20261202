package se;

import gf.C5927a;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.t0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10976t0 extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10979u0 f40585a;

    /* JADX INFO: renamed from: b */
    public final C5927a f40586b;

    /* JADX INFO: renamed from: c */
    public final Integer f40587c;

    public C10976t0(C10979u0 c10979u0, C5927a c5927a, Integer num) {
        this.f40585a = c10979u0;
        this.f40586b = c5927a;
        this.f40587c = num;
    }

    /* JADX INFO: renamed from: b */
    public static C10976t0 m43239b(C10979u0 c10979u0, Integer num) throws GeneralSecurityException {
        C5927a c5927aM50462b;
        if (c10979u0.m43257e() == C10979u0.d.f40621c) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            c5927aM50462b = C13208e0.f48385a;
        } else {
            if (c10979u0.m43257e() != C10979u0.d.f40620b) {
                throw new GeneralSecurityException("Unknown Variant: " + c10979u0.m43257e());
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            c5927aM50462b = C13208e0.m50462b(num.intValue());
        }
        return new C10976t0(c10979u0, c5927aM50462b, num);
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40587c;
    }

    /* JADX INFO: renamed from: c */
    public C5927a m43240c() {
        return this.f40586b;
    }

    /* JADX INFO: renamed from: d */
    public C10979u0 m43241d() {
        return this.f40585a;
    }
}
