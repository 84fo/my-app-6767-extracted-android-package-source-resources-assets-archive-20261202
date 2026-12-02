package p260l1;

import android.util.Range;
import android.util.Size;
import p118f1.AbstractC4781c2;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p283m1.AbstractC7839p1;
import p297n0.EnumC8444a4;
import p298n1.C8580b;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.n */
/* JADX INFO: loaded from: classes.dex */
public class C7414n implements InterfaceC12779h<AbstractC7839p1> {

    /* JADX INFO: renamed from: g */
    public static final Size f28516g = new Size(1280, 720);

    /* JADX INFO: renamed from: a */
    public final String f28517a;

    /* JADX INFO: renamed from: b */
    public final EnumC8444a4 f28518b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4781c2 f28519c;

    /* JADX INFO: renamed from: d */
    public final Size f28520d;

    /* JADX INFO: renamed from: e */
    public final C5526k0 f28521e;

    /* JADX INFO: renamed from: f */
    public final Range<Integer> f28522f;

    public C7414n(String str, EnumC8444a4 enumC8444a4, AbstractC4781c2 abstractC4781c2, Size size, C5526k0 c5526k0, Range<Integer> range) {
        this.f28517a = str;
        this.f28518b = enumC8444a4;
        this.f28519c = abstractC4781c2;
        this.f28520d = size;
        this.f28521e = c5526k0;
        this.f28522f = range;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC7839p1 get() {
        CaptureEncodeRates captureEncodeRatesM30972c = C7413m.m30972c(this.f28519c, this.f28522f);
        C5555r1.m25289a("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + captureEncodeRatesM30972c.getCaptureRate() + "fps. Encode frame rate = " + captureEncodeRatesM30972c.getEncodeRate() + "fps.");
        Range<Integer> rangeMo22663c = this.f28519c.mo22663c();
        C5555r1.m25289a("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int iM25244a = this.f28521e.m25244a();
        int encodeRate = captureEncodeRatesM30972c.getEncodeRate();
        int width = this.f28520d.getWidth();
        Size size = f28516g;
        int iM30975f = C7413m.m30975f(14000000, iM25244a, 8, encodeRate, 30, width, size.getWidth(), this.f28520d.getHeight(), size.getHeight(), rangeMo22663c);
        int iM35283a = C8580b.m35283a(this.f28517a, this.f28521e);
        return AbstractC7839p1.m32297d().mo32159i(this.f28517a).mo32158h(this.f28518b).mo32161k(this.f28520d).mo32152b(iM30975f).mo32153c(captureEncodeRatesM30972c.getCaptureRate()).mo32156f(captureEncodeRatesM30972c.getEncodeRate()).mo32160j(iM35283a).mo32155e(C7413m.m30971b(this.f28517a, iM35283a)).mo32151a();
    }
}
