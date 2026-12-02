package bo;

import java.util.Set;
import java.util.regex.Pattern;
import p111eo.C4358b0;
import p111eo.C4367i;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: bo.e */
/* JADX INFO: loaded from: classes3.dex */
public class C1371e implements InterfaceC5966a {

    /* JADX INFO: renamed from: a */
    public static final Pattern f5805a = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* JADX INFO: renamed from: bo.e$a */
    public static class a implements InterfaceC5967b {
        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: a */
        public InterfaceC5966a mo7559a() {
            return new C1371e();
        }

        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: b */
        public Set<Character> mo7560b() {
            return C1369c.m7557a(new Object[]{'\\'});
        }
    }

    @Override // p156go.InterfaceC5966a
    /* JADX INFO: renamed from: a */
    public InterfaceC5972g mo7558a(InterfaceC5968c interfaceC5968c) {
        C5974i c5974iMo5269a = interfaceC5968c.mo5269a();
        c5974iMo5269a.m26263h();
        char cM26266l = c5974iMo5269a.m26266l();
        if (cM26266l == '\n') {
            c5974iMo5269a.m26263h();
            return InterfaceC5972g.m26254b(new C4367i(), c5974iMo5269a.m26269o());
        }
        if (!f5805a.matcher(String.valueOf(cM26266l)).matches()) {
            return InterfaceC5972g.m26254b(new C4358b0("\\"), c5974iMo5269a.m26269o());
        }
        c5974iMo5269a.m26263h();
        return InterfaceC5972g.m26254b(new C4358b0(String.valueOf(cM26266l)), c5974iMo5269a.m26269o());
    }
}
