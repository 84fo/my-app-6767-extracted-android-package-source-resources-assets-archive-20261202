package p260l1;

import android.util.Range;
import android.util.Size;
import p118f1.AbstractC4781c2;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p283m1.AbstractC7839p1;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8442a2;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.o */
/* JADX INFO: loaded from: classes.dex */
public class C7415o implements InterfaceC12779h<AbstractC7839p1> {

    /* JADX INFO: renamed from: a */
    public final String f28523a;

    /* JADX INFO: renamed from: b */
    public final EnumC8444a4 f28524b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4781c2 f28525c;

    /* JADX INFO: renamed from: d */
    public final Size f28526d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8442a2.c f28527e;

    /* JADX INFO: renamed from: f */
    public final C5526k0 f28528f;

    /* JADX INFO: renamed from: g */
    public final Range<Integer> f28529g;

    public C7415o(String str, EnumC8444a4 enumC8444a4, AbstractC4781c2 abstractC4781c2, Size size, InterfaceC8442a2.c cVar, C5526k0 c5526k0, Range<Integer> range) {
        this.f28523a = str;
        this.f28524b = enumC8444a4;
        this.f28525c = abstractC4781c2;
        this.f28526d = size;
        this.f28527e = cVar;
        this.f28528f = c5526k0;
        this.f28529g = range;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC7839p1 get() {
        CaptureEncodeRates captureEncodeRatesM30972c = C7413m.m30972c(this.f28525c, this.f28529g);
        C5555r1.m25289a("VidEncVdPrflRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + captureEncodeRatesM30972c.getCaptureRate() + "fps. Encode frame rate = " + captureEncodeRatesM30972c.getEncodeRate() + "fps.");
        Range<Integer> rangeMo22663c = this.f28525c.mo22663c();
        C5555r1.m25289a("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iM30975f = C7413m.m30975f(this.f28527e.mo34703c(), this.f28528f.m25244a(), this.f28527e.mo34702b(), captureEncodeRatesM30972c.getEncodeRate(), this.f28527e.mo34706f(), this.f28526d.getWidth(), this.f28527e.mo34712l(), this.f28526d.getHeight(), this.f28527e.mo34708h(), rangeMo22663c);
        int iMo34710j = this.f28527e.mo34710j();
        return AbstractC7839p1.m32297d().mo32159i(this.f28523a).mo32158h(this.f28524b).mo32161k(this.f28526d).mo32152b(iM30975f).mo32153c(captureEncodeRatesM30972c.getCaptureRate()).mo32156f(captureEncodeRatesM30972c.getEncodeRate()).mo32160j(iMo34710j).mo32155e(C7413m.m30971b(this.f28523a, iMo34710j)).mo32151a();
    }
}
