package p145g1;

import java.util.Objects;
import p118f1.C4820p1;
import p118f1.InterfaceC4773a2;
import p283m1.InterfaceC7845r1;
import p297n0.C8455c3;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8516n1;
import p433s0.InterfaceC10870r;
import p549x2.C12778g;

/* JADX INFO: renamed from: g1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5589a<T extends InterfaceC4773a2> implements InterfaceC8492i4<C4820p1<T>>, InterfaceC8490i2, InterfaceC10870r {

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC8516n1.a<InterfaceC4773a2> f21885Q = InterfaceC8516n1.a.m35005a("camerax.video.VideoCapture.videoOutput", InterfaceC4773a2.class);

    /* JADX INFO: renamed from: R */
    public static final InterfaceC8516n1.a<InterfaceC7845r1.a> f21886R = InterfaceC8516n1.a.m35005a("camerax.video.VideoCapture.videoEncoderInfoFinder", InterfaceC7845r1.a.class);

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.a<Boolean> f21887S = InterfaceC8516n1.a.m35005a("camerax.video.VideoCapture.forceEnableSurfaceProcessing", Boolean.class);

    /* JADX INFO: renamed from: P */
    public final C8455c3 f21888P;

    public C5589a(C8455c3 c8455c3) {
        C12778g.m48581a(c8455c3.mo34737a(f21885Q));
        this.f21888P = c8455c3;
    }

    /* JADX INFO: renamed from: h0 */
    public InterfaceC7845r1.a m25492h0() {
        InterfaceC7845r1.a aVar = (InterfaceC7845r1.a) mo34741e(f21886R);
        Objects.requireNonNull(aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: i0 */
    public T m25493i0() {
        InterfaceC4773a2 interfaceC4773a2 = (InterfaceC4773a2) mo34741e(f21885Q);
        Objects.requireNonNull(interfaceC4773a2);
        return (T) interfaceC4773a2;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m25494j0() {
        Boolean bool = (Boolean) mo34744h(f21887S, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    @Override // p297n0.InterfaceC8508l3
    /* JADX INFO: renamed from: n */
    public InterfaceC8516n1 mo6143n() {
        return this.f21888P;
    }

    @Override // p297n0.InterfaceC8484h2
    /* JADX INFO: renamed from: p */
    public int mo25495p() {
        return 34;
    }
}
