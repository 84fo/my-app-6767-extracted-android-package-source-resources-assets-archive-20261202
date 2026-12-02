package p260l1;

import android.util.Range;
import android.util.Rational;
import p118f1.AbstractC4770a;
import p144g0.C5555r1;
import p185i1.AbstractC6378a;
import p297n0.InterfaceC8442a2;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7406f implements InterfaceC12779h<AbstractC6378a> {

    /* JADX INFO: renamed from: a */
    public final AbstractC4770a f28496a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8442a2.a f28497b;

    /* JADX INFO: renamed from: c */
    public final Rational f28498c;

    public C7406f(AbstractC4770a abstractC4770a, InterfaceC8442a2.a aVar, Rational rational) {
        this.f28496a = abstractC4770a;
        this.f28497b = aVar;
        this.f28498c = rational;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC6378a get() {
        int iM30942e = C7402b.m30942e(this.f28496a);
        int iM30943f = C7402b.m30943f(this.f28496a);
        int iMo22619c = this.f28496a.mo22619c();
        int iMo34695c = this.f28497b.mo34695c();
        if (iMo22619c == -1) {
            C5555r1.m25289a("AudioSrcAdPrflRslvr", "Resolved AUDIO channel count from AudioProfile: " + iMo34695c);
            iMo22619c = iMo34695c;
        } else {
            C5555r1.m25289a("AudioSrcAdPrflRslvr", "Media spec AUDIO channel count overrides AudioProfile [AudioProfile channel count: " + iMo34695c + ", Resolved Channel Count: " + iMo22619c + "]");
        }
        Range<Integer> rangeMo22620d = this.f28496a.mo22620d();
        int iMo34699g = this.f28497b.mo34699g();
        CaptureEncodeRates captureEncodeRatesM30944g = C7402b.m30944g(rangeMo22620d, iMo34699g, iMo22619c, iM30943f, this.f28498c);
        C5555r1.m25289a("AudioSrcAdPrflRslvr", "Using resolved AUDIO sample rate or nearest supported from AudioProfile: Capture sample rate: " + captureEncodeRatesM30944g.getCaptureRate() + "Hz. Encode sample rate: " + captureEncodeRatesM30944g.getEncodeRate() + "Hz. [AudioProfile sample rate: " + iMo34699g + "Hz]");
        return AbstractC6378a.m27394a().mo27404d(iM30942e).mo27403c(iM30943f).mo27406f(iMo22619c).mo27405e(captureEncodeRatesM30944g.getCaptureRate()).mo27407g(captureEncodeRatesM30944g.getEncodeRate()).m27402b();
    }
}
