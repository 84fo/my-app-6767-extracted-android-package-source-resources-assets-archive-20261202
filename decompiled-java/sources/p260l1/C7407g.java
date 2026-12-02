package p260l1;

import android.util.Range;
import android.util.Rational;
import p118f1.AbstractC4770a;
import p144g0.C5555r1;
import p185i1.AbstractC6378a;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7407g implements InterfaceC12779h<AbstractC6378a> {

    /* JADX INFO: renamed from: a */
    public final AbstractC4770a f28499a;

    /* JADX INFO: renamed from: b */
    public final Rational f28500b;

    public C7407g(AbstractC4770a abstractC4770a, Rational rational) {
        this.f28499a = abstractC4770a;
        this.f28500b = rational;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC6378a get() {
        int iM30942e = C7402b.m30942e(this.f28499a);
        int iM30943f = C7402b.m30943f(this.f28499a);
        int iMo22619c = this.f28499a.mo22619c();
        if (iMo22619c == -1) {
            C5555r1.m25289a("DefAudioResolver", "Using fallback AUDIO channel count: 1");
            iMo22619c = 1;
        } else {
            C5555r1.m25289a("DefAudioResolver", "Using supplied AUDIO channel count: " + iMo22619c);
        }
        Range<Integer> rangeMo22620d = this.f28499a.mo22620d();
        CaptureEncodeRates captureEncodeRatesM30944g = C7402b.m30944g(rangeMo22620d, AbstractC4770a.f19118b.equals(rangeMo22620d) ? 44100 : ((Integer) rangeMo22620d.getUpper()).intValue(), iMo22619c, iM30942e, this.f28500b);
        C5555r1.m25289a("DefAudioResolver", "Using AUDIO sample rate resolved from AudioSpec: Capture sample rate: " + captureEncodeRatesM30944g.getCaptureRate() + "Hz. Encode sample rate: " + captureEncodeRatesM30944g.getEncodeRate() + "Hz.");
        return AbstractC6378a.m27394a().mo27404d(iM30942e).mo27403c(iM30943f).mo27406f(iMo22619c).mo27405e(captureEncodeRatesM30944g.getCaptureRate()).mo27407g(captureEncodeRatesM30944g.getEncodeRate()).m27402b();
    }
}
