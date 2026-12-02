package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10919a0 extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10931e0 f40442a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40443b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40444c;

    /* JADX INFO: renamed from: d */
    public final Integer f40445d;

    public C10919a0(C10931e0 c10931e0, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40442a = c10931e0;
        this.f40443b = c5929c;
        this.f40444c = c5927a;
        this.f40445d = num;
    }

    /* JADX INFO: renamed from: b */
    public static C10919a0 m43086b(C10931e0.a aVar, C5929c c5929c, Integer num) throws GeneralSecurityException {
        C10931e0.a aVar2 = C10931e0.a.f40457d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c5929c.m26160c() == 32) {
            C10931e0 c10931e0M43099b = C10931e0.m43099b(aVar);
            return new C10919a0(c10931e0M43099b, c5929c, m43087e(c10931e0M43099b, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c5929c.m26160c());
    }

    /* JADX INFO: renamed from: e */
    public static C5927a m43087e(C10931e0 c10931e0, Integer num) {
        if (c10931e0.m43100c() == C10931e0.a.f40457d) {
            return C13208e0.f48385a;
        }
        if (c10931e0.m43100c() == C10931e0.a.f40456c) {
            return C13208e0.m50461a(num.intValue());
        }
        if (c10931e0.m43100c() == C10931e0.a.f40455b) {
            return C13208e0.m50462b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + c10931e0.m43100c());
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40445d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43088c() {
        return this.f40443b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43089d() {
        return this.f40444c;
    }

    /* JADX INFO: renamed from: f */
    public C10931e0 m43090f() {
        return this.f40442a;
    }
}
