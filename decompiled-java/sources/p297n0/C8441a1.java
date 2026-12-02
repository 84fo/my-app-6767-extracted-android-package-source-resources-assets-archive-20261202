package p297n0;

import p144g0.C5555r1;
import p144g0.InterfaceC5496c2;

/* JADX INFO: renamed from: n0.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8441a1 implements InterfaceC8518n3 {

    /* JADX INFO: renamed from: d */
    public final InterfaceC5496c2 f32305d;

    /* JADX INFO: renamed from: n0.a1$a */
    public class a implements InterfaceC5496c2 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f32306d;

        public a(long j10) {
            this.f32306d = j10;
        }

        @Override // p144g0.InterfaceC5496c2
        /* JADX INFO: renamed from: a */
        public long mo25043a() {
            return this.f32306d;
        }

        @Override // p144g0.InterfaceC5496c2
        /* JADX INFO: renamed from: e */
        public InterfaceC5496c2.c mo25037e(InterfaceC5496c2.b bVar) {
            return bVar.mo25045n() == 1 ? InterfaceC5496c2.c.f21512d : InterfaceC5496c2.c.f21513e;
        }
    }

    /* JADX INFO: renamed from: n0.a1$b */
    public static final class b implements InterfaceC8518n3 {

        /* JADX INFO: renamed from: d */
        public final InterfaceC5496c2 f32308d;

        public b(long j10) {
            this.f32308d = new C8441a1(j10);
        }

        @Override // p144g0.InterfaceC5496c2
        /* JADX INFO: renamed from: a */
        public long mo25043a() {
            return this.f32308d.mo25043a();
        }

        @Override // p297n0.InterfaceC8518n3
        /* JADX INFO: renamed from: b */
        public InterfaceC5496c2 mo34689b(long j10) {
            return new b(j10);
        }

        @Override // p144g0.InterfaceC5496c2
        /* JADX INFO: renamed from: e */
        public InterfaceC5496c2.c mo25037e(InterfaceC5496c2.b bVar) {
            if (this.f32308d.mo25037e(bVar).m25051d()) {
                return InterfaceC5496c2.c.f21513e;
            }
            Throwable thMo25046o = bVar.mo25046o();
            if (thMo25046o instanceof C8495j1.b) {
                C5555r1.m25291c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((C8495j1.b) thMo25046o).m34936a() > 0) {
                    return InterfaceC5496c2.c.f21515g;
                }
            }
            return InterfaceC5496c2.c.f21512d;
        }
    }

    public C8441a1(long j10) {
        this.f32305d = new C8450b4(j10, new a(j10));
    }

    @Override // p144g0.InterfaceC5496c2
    /* JADX INFO: renamed from: a */
    public long mo25043a() {
        return this.f32305d.mo25043a();
    }

    @Override // p297n0.InterfaceC8518n3
    /* JADX INFO: renamed from: b */
    public InterfaceC5496c2 mo34689b(long j10) {
        return new C8441a1(j10);
    }

    @Override // p144g0.InterfaceC5496c2
    /* JADX INFO: renamed from: e */
    public InterfaceC5496c2.c mo25037e(InterfaceC5496c2.b bVar) {
        return this.f32305d.mo25037e(bVar);
    }
}
