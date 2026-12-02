package bo;

import fo.C5276j;
import java.util.Set;
import java.util.regex.Pattern;
import p111eo.C4358b0;
import p111eo.C4373o;
import p156go.C5973h;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: bo.d */
/* JADX INFO: loaded from: classes3.dex */
public class C1370d implements InterfaceC5966a {

    /* JADX INFO: renamed from: a */
    public static final Pattern f5803a = Pattern.compile("^[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f5804b = Pattern.compile("^([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)$");

    /* JADX INFO: renamed from: bo.d$a */
    public static class a implements InterfaceC5967b {
        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: a */
        public InterfaceC5966a mo7559a() {
            return new C1370d();
        }

        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: b */
        public Set<Character> mo7560b() {
            return C1369c.m7557a(new Object[]{'<'});
        }
    }

    @Override // p156go.InterfaceC5966a
    /* JADX INFO: renamed from: a */
    public InterfaceC5972g mo7558a(InterfaceC5968c interfaceC5968c) {
        String str;
        C5974i c5974iMo5269a = interfaceC5968c.mo5269a();
        c5974iMo5269a.m26263h();
        C5973h c5973hM26269o = c5974iMo5269a.m26269o();
        if (c5974iMo5269a.m26257b('>') > 0) {
            C5276j c5276jM26259d = c5974iMo5269a.m26259d(c5973hM26269o, c5974iMo5269a.m26269o());
            String strM24419c = c5276jM26259d.m24419c();
            c5974iMo5269a.m26263h();
            if (f5803a.matcher(strM24419c).matches()) {
                str = strM24419c;
            } else if (f5804b.matcher(strM24419c).matches()) {
                str = "mailto:" + strM24419c;
            } else {
                str = null;
            }
            if (str != null) {
                C4373o c4373o = new C4373o(str, null);
                C4358b0 c4358b0 = new C4358b0(strM24419c);
                c4358b0.m21354l(c5276jM26259d.m24421e());
                c4373o.mo21344c(c4358b0);
                return InterfaceC5972g.m26254b(c4373o, c5974iMo5269a.m26269o());
            }
        }
        return InterfaceC5972g.m26253a();
    }
}
