package ao;

import co.C1683f;
import com.appsflyer.share.attribution.RequestError;
import java.util.Objects;
import p111eo.AbstractC4355a;
import p111eo.AbstractC4375q;
import p111eo.C4359c;
import p111eo.C4376r;
import p111eo.C4380v;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6256d;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.x */
/* JADX INFO: loaded from: classes3.dex */
public class C0874x extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final AbstractC4375q f4042a;

    /* JADX INFO: renamed from: b */
    public boolean f4043b;

    /* JADX INFO: renamed from: c */
    public int f4044c;

    /* JADX INFO: renamed from: ao.x$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            b bVarM5309o;
            InterfaceC6256d interfaceC6256dMo5221a = interfaceC6259g.mo5221a();
            if (interfaceC6260h.mo5201d() < C1683f.f7270a && (bVarM5309o = C0874x.m5309o(interfaceC6260h.mo5199b().m24412a(), interfaceC6260h.mo5202e(), interfaceC6260h.mo5200c() + interfaceC6260h.mo5201d(), !interfaceC6259g.mo5222b().m24422f())) != null) {
                int i10 = bVarM5309o.f4046b;
                C0875y c0875y = new C0875y(interfaceC6260h.mo5201d(), i10 - interfaceC6260h.mo5200c());
                if ((interfaceC6256dMo5221a instanceof C0874x) && C0874x.m5308n((AbstractC4375q) interfaceC6256dMo5221a.mo5162f(), bVarM5309o.f4045a)) {
                    return AbstractC6258f.m27112d(c0875y).mo5169a(i10);
                }
                C0874x c0874x = new C0874x(bVarM5309o.f4045a);
                bVarM5309o.f4045a.m21343q(true);
                return AbstractC6258f.m27112d(c0874x, c0875y).mo5169a(i10);
            }
            return AbstractC6258f.m27111c();
        }
    }

    /* JADX INFO: renamed from: ao.x$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC4375q f4045a;

        /* JADX INFO: renamed from: b */
        public final int f4046b;

        public b(AbstractC4375q abstractC4375q, int i10) {
            this.f4045a = abstractC4375q;
            this.f4046b = i10;
        }
    }

    /* JADX INFO: renamed from: ao.x$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final AbstractC4375q f4047a;

        /* JADX INFO: renamed from: b */
        public final int f4048b;

        public c(AbstractC4375q abstractC4375q, int i10) {
            this.f4047a = abstractC4375q;
            this.f4048b = i10;
        }
    }

    public C0874x(AbstractC4375q abstractC4375q) {
        this.f4042a = abstractC4375q;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m5307m(CharSequence charSequence, int i10) {
        char cCharAt;
        return i10 >= charSequence.length() || (cCharAt = charSequence.charAt(i10)) == '\t' || cCharAt == ' ';
    }

    /* JADX INFO: renamed from: n */
    public static boolean m5308n(AbstractC4375q abstractC4375q, AbstractC4375q abstractC4375q2) {
        if ((abstractC4375q instanceof C4359c) && (abstractC4375q2 instanceof C4359c)) {
            return Objects.equals(((C4359c) abstractC4375q).m21290r(), ((C4359c) abstractC4375q2).m21290r());
        }
        if ((abstractC4375q instanceof C4380v) && (abstractC4375q2 instanceof C4380v)) {
            return Objects.equals(((C4380v) abstractC4375q).m21358r(), ((C4380v) abstractC4375q2).m21358r());
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static b m5309o(CharSequence charSequence, int i10, int i11, boolean z10) {
        boolean z11;
        c cVarM5310p = m5310p(charSequence, i10);
        if (cVarM5310p == null) {
            return null;
        }
        AbstractC4375q abstractC4375q = cVarM5310p.f4047a;
        int i12 = cVarM5310p.f4048b;
        int i13 = i11 + (i12 - i10);
        int length = charSequence.length();
        int iM9132a = i13;
        while (true) {
            if (i12 >= length) {
                z11 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z11 = true;
                    break;
                }
                iM9132a++;
            } else {
                iM9132a += C1683f.m9132a(iM9132a);
            }
            i12++;
        }
        if (z10 && (((abstractC4375q instanceof C4380v) && ((C4380v) abstractC4375q).m21359s().intValue() != 1) || !z11)) {
            return null;
        }
        if (!z11 || iM9132a - i13 > C1683f.f7270a) {
            iM9132a = i13 + 1;
        }
        return new b(abstractC4375q, iM9132a);
    }

    /* JADX INFO: renamed from: p */
    public static c m5310p(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return m5311q(charSequence, i10);
        }
        int i11 = i10 + 1;
        if (!m5307m(charSequence, i11)) {
            return null;
        }
        C4359c c4359c = new C4359c();
        c4359c.m21291s(String.valueOf(cCharAt));
        return new c(c4359c, i11);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    /* JADX INFO: renamed from: q */
    public static c m5311q(CharSequence charSequence, int i10) {
        int i11;
        int length = charSequence.length();
        int i12 = 0;
        for (int i13 = i10; i13 < length; i13++) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i12 >= 1) {
                    i11 = i13 + 1;
                    if (m5307m(charSequence, i11)) {
                        String string = charSequence.subSequence(i10, i13).toString();
                        C4380v c4380v = new C4380v();
                        c4380v.m21362v(Integer.valueOf(Integer.parseInt(string)));
                        c4380v.m21361u(String.valueOf(cCharAt));
                        return new c(c4380v, i11);
                    }
                }
                return null;
            }
            switch (cCharAt) {
                case '0':
                case '1':
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i12++;
                    if (i12 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i13 < length) {
                char cCharAt2 = charSequence.charAt(i13);
                if (cCharAt2 != ')') {
                }
                if (i12 >= 1) {
                    i11 = i13 + 1;
                    if (m5307m(charSequence, i11)) {
                        String string2 = charSequence.subSequence(i10, i13).toString();
                        C4380v c4380v2 = new C4380v();
                        c4380v2.m21362v(Integer.valueOf(Integer.parseInt(string2)));
                        c4380v2.m21361u(String.valueOf(cCharAt2));
                        return new c(c4380v2, i11);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        if (interfaceC6260h.mo5198a()) {
            this.f4043b = true;
            this.f4044c = 0;
        } else if (this.f4043b) {
            this.f4044c++;
        }
        return C6255c.m27108b(interfaceC6260h.getIndex());
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: b */
    public boolean mo5166b() {
        return true;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f4042a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: g */
    public boolean mo5167g(AbstractC4355a abstractC4355a) {
        if (!(abstractC4355a instanceof C4376r)) {
            return false;
        }
        if (this.f4043b && this.f4044c == 1) {
            this.f4042a.m21343q(false);
            this.f4043b = false;
        }
        return true;
    }
}
