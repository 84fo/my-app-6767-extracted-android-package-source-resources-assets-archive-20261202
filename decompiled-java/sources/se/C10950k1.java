package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10950k1 extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10962o1 f40515a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40516b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40517c;

    /* JADX INFO: renamed from: d */
    public final Integer f40518d;

    public C10950k1(C10962o1 c10962o1, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40515a = c10962o1;
        this.f40516b = c5929c;
        this.f40517c = c5927a;
        this.f40518d = num;
    }

    /* JADX INFO: renamed from: b */
    public static C10950k1 m43152b(C10962o1 c10962o1, C5929c c5929c, Integer num) throws GeneralSecurityException {
        C10962o1.a aVarM43190d = c10962o1.m43190d();
        C10962o1.a aVar = C10962o1.a.f40545c;
        if (aVarM43190d != aVar && num == null) {
            throw new GeneralSecurityException("For given Variant " + c10962o1.m43190d() + " the value of idRequirement must be non-null");
        }
        if (c10962o1.m43190d() == aVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c5929c.m26160c() == 32) {
            return new C10950k1(c10962o1, c5929c, m43153e(c10962o1, num), num);
        }
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + c5929c.m26160c());
    }

    /* JADX INFO: renamed from: e */
    public static C5927a m43153e(C10962o1 c10962o1, Integer num) {
        if (c10962o1.m43190d() == C10962o1.a.f40545c) {
            return C13208e0.f48385a;
        }
        if (c10962o1.m43190d() == C10962o1.a.f40544b) {
            return C13208e0.m50462b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + c10962o1.m43190d());
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40518d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43154c() {
        return this.f40516b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43155d() {
        return this.f40517c;
    }

    /* JADX INFO: renamed from: f */
    public C10962o1 m43156f() {
        return this.f40515a;
    }
}
