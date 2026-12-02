package re;

/* JADX INFO: renamed from: re.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C10707v {
    /* JADX INFO: renamed from: a */
    public static C10701p m42192a(InterfaceC10703r interfaceC10703r, InterfaceC10677a interfaceC10677a, byte[] bArr) {
        return C10701p.m42154w(interfaceC10703r, interfaceC10677a, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C10701p m42193b(InterfaceC10703r interfaceC10703r, C10684d0 c10684d0) {
        if (c10684d0 != null) {
            return C10683d.m42099a(interfaceC10703r);
        }
        throw new NullPointerException("SecretKeyAccess cannot be null");
    }

    /* JADX INFO: renamed from: c */
    public static void m42194c(C10701p c10701p, InterfaceC10704s interfaceC10704s, InterfaceC10677a interfaceC10677a, byte[] bArr) {
        c10701p.m42157C(interfaceC10704s, interfaceC10677a, bArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m42195d(C10701p c10701p, InterfaceC10704s interfaceC10704s, C10684d0 c10684d0) {
        if (c10684d0 == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        C10683d.m42100b(c10701p, interfaceC10704s);
    }
}
