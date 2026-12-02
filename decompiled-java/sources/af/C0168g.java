package af;

import java.security.GeneralSecurityException;
import p530we.C12572b;
import p620ze.C13824a;
import p620ze.InterfaceC13830g;

/* JADX INFO: renamed from: af.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0168g implements InterfaceC13830g {

    /* JADX INFO: renamed from: b */
    public static final C12572b.b f511b = C12572b.b.f45920a;

    /* JADX INFO: renamed from: a */
    public final C13824a f512a;

    public C0168g(C13824a c13824a) throws GeneralSecurityException {
        if (!f511b.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.f512a = c13824a;
    }
}
