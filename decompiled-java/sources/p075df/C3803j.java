package p075df;

import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import re.C10695j;
import ye.C13207e;

/* JADX INFO: renamed from: df.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3803j extends AbstractC3787b1 {

    /* JADX INFO: renamed from: a */
    public final C3813o f15960a;

    /* JADX INFO: renamed from: b */
    public final C5929c f15961b;

    public C3803j(C3813o c3813o, C5929c c5929c) {
        this.f15960a = c3813o;
        this.f15961b = c5929c;
    }

    /* JADX INFO: renamed from: d */
    public static C3803j m19453d(C3813o c3813o, C5929c c5929c) throws GeneralSecurityException {
        if (c3813o == null) {
            throw new GeneralSecurityException("Ed25519 key cannot be constructed without an Ed25519 public key");
        }
        if (c5929c.m26160c() == 32) {
            if (Arrays.equals(c3813o.m19498f().m26155d(), C13207e.m50447v(C13207e.m50435j(c5929c.m26161d(C10695j.m42114a()))))) {
                return new C3803j(c3813o, c5929c);
            }
            throw new GeneralSecurityException("Ed25519 keys mismatch");
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + c5929c.m26160c());
    }

    /* JADX INFO: renamed from: e */
    public C3801i m19454e() {
        return this.f15960a.m19497e();
    }

    /* JADX INFO: renamed from: f */
    public C5929c m19455f() {
        return this.f15961b;
    }

    @Override // p075df.AbstractC3787b1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C3813o mo19401c() {
        return this.f15960a;
    }
}
