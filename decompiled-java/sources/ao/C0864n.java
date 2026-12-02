package ao;

import fo.C5275i;
import java.util.regex.Pattern;
import p111eo.AbstractC4355a;
import p111eo.C4369k;
import p111eo.C4381w;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.n */
/* JADX INFO: loaded from: classes3.dex */
public class C0864n extends AbstractC6253a {

    /* JADX INFO: renamed from: e */
    public static final Pattern[][] f3988e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style|textarea)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style|textarea)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|search|section|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};

    /* JADX INFO: renamed from: a */
    public final C4369k f3989a;

    /* JADX INFO: renamed from: b */
    public final Pattern f3990b;

    /* JADX INFO: renamed from: c */
    public boolean f3991c;

    /* JADX INFO: renamed from: d */
    public C0849a f3992d;

    /* JADX INFO: renamed from: ao.n$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            int iMo5202e = interfaceC6260h.mo5202e();
            CharSequence charSequenceM24412a = interfaceC6260h.mo5199b().m24412a();
            if (interfaceC6260h.mo5201d() < 4 && charSequenceM24412a.charAt(iMo5202e) == '<') {
                for (int i10 = 1; i10 <= 7; i10++) {
                    if (i10 != 7 || (!(interfaceC6259g.mo5221a().mo5162f() instanceof C4381w) && !interfaceC6260h.mo5203f().mo5313e())) {
                        Pattern pattern = C0864n.f3988e[i10][0];
                        Pattern pattern2 = C0864n.f3988e[i10][1];
                        if (pattern.matcher(charSequenceM24412a.subSequence(iMo5202e, charSequenceM24412a.length())).find()) {
                            return AbstractC6258f.m27112d(new C0864n(pattern2)).mo5170b(interfaceC6260h.getIndex());
                        }
                    }
                }
            }
            return AbstractC6258f.m27111c();
        }
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        if (this.f3991c) {
            return C6255c.m27110d();
        }
        return (interfaceC6260h.mo5198a() && this.f3990b == null) ? C6255c.m27110d() : C6255c.m27108b(interfaceC6260h.getIndex());
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: c */
    public void mo5229c(C5275i c5275i) {
        this.f3992d.m5148a(c5275i.m24412a());
        Pattern pattern = this.f3990b;
        if (pattern == null || !pattern.matcher(c5275i.m24412a()).find()) {
            return;
        }
        this.f3991c = true;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f3989a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: h */
    public void mo5230h() {
        this.f3989a.m21333p(this.f3992d.m5149b());
        this.f3992d = null;
    }

    public C0864n(Pattern pattern) {
        this.f3989a = new C4369k();
        this.f3991c = false;
        this.f3992d = new C0849a();
        this.f3990b = pattern;
    }
}
