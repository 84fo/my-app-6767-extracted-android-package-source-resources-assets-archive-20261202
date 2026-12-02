package af;

import java.security.GeneralSecurityException;
import p530we.C12572b;
import p620ze.C13832i;
import p620ze.InterfaceC13830g;

/* JADX INFO: renamed from: af.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C0169h implements InterfaceC13830g {

    /* JADX INFO: renamed from: b */
    public static final C12572b.b f513b = C12572b.b.f45921b;

    /* JADX INFO: renamed from: a */
    public final C13832i f514a;

    public C0169h(C13832i c13832i) throws GeneralSecurityException {
        if (!f513b.mo48126a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f514a = c13832i;
    }
}
