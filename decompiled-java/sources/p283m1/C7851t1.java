package p283m1;

import android.media.MediaCodecInfo;
import android.util.Range;
import java.util.Objects;
import p144g0.C5555r1;
import p298n1.C8579a;
import p321o1.C9081g;

/* JADX INFO: renamed from: m1.t1 */
/* JADX INFO: loaded from: classes.dex */
public class C7851t1 extends AbstractC7812g1 implements InterfaceC7845r1 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7845r1.a f29748d = new InterfaceC7845r1.a() { // from class: m1.s1
        @Override // p283m1.InterfaceC7845r1.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC7845r1 mo32300a(String str) {
            return C7851t1.m32301k(str);
        }
    };

    /* JADX INFO: renamed from: c */
    public final MediaCodecInfo.VideoCapabilities f29749c;

    public C7851t1(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.f29614b.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.f29749c = videoCapabilities;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ InterfaceC7845r1 m32301k(String str) {
        try {
            return C9081g.m37123l(new C7851t1(C8579a.m35282c(str), str), null);
        } catch (C7824k1 e10) {
            C5555r1.m25301m("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static IllegalArgumentException m32302l(Throwable th2) {
        return th2 instanceof IllegalArgumentException ? (IllegalArgumentException) th2 : new IllegalArgumentException(th2);
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: a */
    public boolean mo32288a() {
        return true;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: b */
    public Range<Integer> mo32289b(int i10) {
        try {
            return this.f29749c.getSupportedWidthsFor(i10);
        } catch (Throwable th2) {
            throw m32302l(th2);
        }
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: c */
    public int mo32290c() {
        return this.f29749c.getHeightAlignment();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: d */
    public boolean mo32291d(int i10, int i11) {
        return this.f29749c.isSizeSupported(i10, i11);
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: f */
    public int mo32292f() {
        return this.f29749c.getWidthAlignment();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: g */
    public Range<Integer> mo32293g() {
        return this.f29749c.getBitrateRange();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: h */
    public Range<Integer> mo32294h(int i10) {
        try {
            return this.f29749c.getSupportedHeightsFor(i10);
        } catch (Throwable th2) {
            throw m32302l(th2);
        }
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: i */
    public Range<Integer> mo32295i() {
        return this.f29749c.getSupportedWidths();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: j */
    public Range<Integer> mo32296j() {
        return this.f29749c.getSupportedHeights();
    }
}
