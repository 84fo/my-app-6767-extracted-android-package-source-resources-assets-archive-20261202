package re;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: re.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10706u {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC10705t> f39734a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public static InterfaceC10705t m42191a(String str) throws GeneralSecurityException {
        for (InterfaceC10705t interfaceC10705t : f39734a) {
            if (interfaceC10705t.mo42189a(str)) {
                return interfaceC10705t;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
