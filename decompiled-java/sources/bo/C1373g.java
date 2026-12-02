package bo;

import fo.InterfaceC5269c;
import p111eo.C4371m;
import p111eo.C4373o;
import p111eo.C4374p;
import p156go.C5974i;
import p156go.InterfaceC5969d;
import p156go.InterfaceC5970e;
import p156go.InterfaceC5971f;

/* JADX INFO: renamed from: bo.g */
/* JADX INFO: loaded from: classes3.dex */
public class C1373g implements InterfaceC5970e {
    /* JADX INFO: renamed from: b */
    public static InterfaceC5971f m7561b(InterfaceC5969d interfaceC5969d, C5974i c5974i, String str, String str2) {
        return (interfaceC5969d.mo5286a() == null || !interfaceC5969d.mo5286a().m21288o().equals("!")) ? InterfaceC5971f.m26252b(new C4373o(str, str2), c5974i.m26269o()) : InterfaceC5971f.m26252b(new C4371m(str, str2), c5974i.m26269o()).mo7571c();
    }

    @Override // p156go.InterfaceC5970e
    /* JADX INFO: renamed from: a */
    public InterfaceC5971f mo7562a(InterfaceC5969d interfaceC5969d, C5974i c5974i, InterfaceC5269c interfaceC5269c) {
        if (interfaceC5969d.mo5290e() != null) {
            return m7561b(interfaceC5969d, c5974i, interfaceC5969d.mo5290e(), interfaceC5969d.mo5287b());
        }
        String strMo5288c = interfaceC5969d.mo5288c();
        if (strMo5288c == null || strMo5288c.isEmpty()) {
            strMo5288c = interfaceC5969d.mo5289d();
        }
        C4374p c4374p = (C4374p) interfaceC5269c.mo5239a(C4374p.class, strMo5288c);
        return c4374p != null ? m7561b(interfaceC5969d, c5974i, c4374p.m21339p(), c4374p.m21341r()) : InterfaceC5971f.m26251a();
    }
}
