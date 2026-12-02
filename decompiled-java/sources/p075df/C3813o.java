package p075df;

import gf.C5927a;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: df.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3813o extends AbstractC3790c1 {

    /* JADX INFO: renamed from: a */
    public final C3801i f16009a;

    /* JADX INFO: renamed from: b */
    public final C5927a f16010b;

    /* JADX INFO: renamed from: c */
    public final C5927a f16011c;

    /* JADX INFO: renamed from: d */
    public final Integer f16012d;

    public C3813o(C3801i c3801i, C5927a c5927a, C5927a c5927a2, Integer num) {
        this.f16009a = c3801i;
        this.f16010b = c5927a;
        this.f16011c = c5927a2;
        this.f16012d = num;
    }

    /* JADX INFO: renamed from: c */
    public static C3813o m19495c(C3801i.a aVar, C5927a c5927a, Integer num) throws GeneralSecurityException {
        C3801i c3801iM19448b = C3801i.m19448b(aVar);
        C3801i.a aVar2 = C3801i.a.f15954e;
        if (!aVar.equals(aVar2) && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar.equals(aVar2) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c5927a.m26154c() == 32) {
            return new C3813o(c3801iM19448b, c5927a, m19496d(c3801iM19448b, num), num);
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + c5927a.m26154c());
    }

    /* JADX INFO: renamed from: d */
    public static C5927a m19496d(C3801i c3801i, Integer num) {
        if (c3801i.m19449c() == C3801i.a.f15954e) {
            return C13208e0.f48385a;
        }
        if (c3801i.m19449c() == C3801i.a.f15952c || c3801i.m19449c() == C3801i.a.f15953d) {
            return C13208e0.m50461a(num.intValue());
        }
        if (c3801i.m19449c() == C3801i.a.f15951b) {
            return C13208e0.m50462b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + c3801i.m19449c());
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f16012d;
    }

    @Override // p075df.AbstractC3790c1
    /* JADX INFO: renamed from: b */
    public C5927a mo19412b() {
        return this.f16011c;
    }

    /* JADX INFO: renamed from: e */
    public C3801i m19497e() {
        return this.f16009a;
    }

    /* JADX INFO: renamed from: f */
    public C5927a m19498f() {
        return this.f16010b;
    }
}
