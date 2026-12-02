package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10965p1 extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10977t1 f40559a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40560b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40561c;

    /* JADX INFO: renamed from: d */
    public final Integer f40562d;

    public C10965p1(C10977t1 c10977t1, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40559a = c10977t1;
        this.f40560b = c5929c;
        this.f40561c = c5927a;
        this.f40562d = num;
    }

    /* JADX INFO: renamed from: b */
    public static C10965p1 m43201b(C10977t1.a aVar, C5929c c5929c, Integer num) throws GeneralSecurityException {
        C10977t1.a aVar2 = C10977t1.a.f40591d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c5929c.m26160c() == 32) {
            C10977t1 c10977t1M43242b = C10977t1.m43242b(aVar);
            return new C10965p1(c10977t1M43242b, c5929c, m43202e(c10977t1M43242b, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c5929c.m26160c());
    }

    /* JADX INFO: renamed from: e */
    public static C5927a m43202e(C10977t1 c10977t1, Integer num) {
        if (c10977t1.m43243c() == C10977t1.a.f40591d) {
            return C13208e0.f48385a;
        }
        if (c10977t1.m43243c() == C10977t1.a.f40590c) {
            return C13208e0.m50461a(num.intValue());
        }
        if (c10977t1.m43243c() == C10977t1.a.f40589b) {
            return C13208e0.m50462b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + c10977t1.m43243c());
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40562d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43203c() {
        return this.f40560b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43204d() {
        return this.f40561c;
    }

    /* JADX INFO: renamed from: f */
    public C10977t1 m43205f() {
        return this.f40559a;
    }
}
