package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2807o0 implements InterfaceC2804n0 {
    /* JADX INFO: renamed from: i */
    public static <K, V> int m14372i(int i10, Object obj, Object obj2) {
        C2801m0 c2801m0 = (C2801m0) obj;
        C2798l0 c2798l0 = (C2798l0) obj2;
        int iM14311a = 0;
        if (c2801m0.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : c2801m0.entrySet()) {
            iM14311a += c2798l0.m14311a(i10, entry.getKey(), entry.getValue());
        }
        return iM14311a;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> C2801m0<K, V> m14373j(Object obj, Object obj2) {
        C2801m0<K, V> c2801m0M14339r = (C2801m0) obj;
        C2801m0<K, V> c2801m0 = (C2801m0) obj2;
        if (!c2801m0.isEmpty()) {
            if (!c2801m0M14339r.m14336l()) {
                c2801m0M14339r = c2801m0M14339r.m14339r();
            }
            c2801m0M14339r.m14338p(c2801m0);
        }
        return c2801m0M14339r;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: a */
    public Object mo14341a(Object obj, Object obj2) {
        return m14373j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: b */
    public C2798l0.a<?, ?> mo14342b(Object obj) {
        ((C2798l0) obj).m14312c();
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: c */
    public Map<?, ?> mo14343c(Object obj) {
        return (C2801m0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: d */
    public Object mo14344d(Object obj) {
        return C2801m0.m14332e().m14339r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: e */
    public Map<?, ?> mo14345e(Object obj) {
        return (C2801m0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: f */
    public Object mo14346f(Object obj) {
        ((C2801m0) obj).m14337o();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: g */
    public int mo14347g(int i10, Object obj, Object obj2) {
        return m14372i(i10, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2804n0
    /* JADX INFO: renamed from: h */
    public boolean mo14348h(Object obj) {
        return !((C2801m0) obj).m14336l();
    }
}
