package p607z;

import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.Objects;
import p144g0.AbstractC5573w;
import p144g0.C5555r1;
import p297n0.C8477g1;
import p297n0.InterfaceC8525p0;

/* JADX INFO: renamed from: z.z2 */
/* JADX INFO: loaded from: classes.dex */
public class C13628z2 {

    /* JADX INFO: renamed from: a */
    public final C8477g1 f49705a;

    /* JADX INFO: renamed from: b */
    public final C0685d0<AbstractC5573w> f49706b;

    /* JADX INFO: renamed from: z.z2$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49707a;

        static {
            int[] iArr = new int[InterfaceC8525p0.a.values().length];
            f49707a = iArr;
            try {
                iArr[InterfaceC8525p0.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49707a[InterfaceC8525p0.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49707a[InterfaceC8525p0.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49707a[InterfaceC8525p0.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49707a[InterfaceC8525p0.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f49707a[InterfaceC8525p0.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f49707a[InterfaceC8525p0.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f49707a[InterfaceC8525p0.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public C13628z2(C8477g1 c8477g1) {
        this.f49705a = c8477g1;
        C0685d0<AbstractC5573w> c0685d0 = new C0685d0<>();
        this.f49706b = c0685d0;
        c0685d0.mo3599m(AbstractC5573w.m25400a(AbstractC5573w.b.CLOSED));
    }

    /* JADX INFO: renamed from: a */
    public AbstractC0676a0<AbstractC5573w> m51829a() {
        return this.f49706b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC5573w m51830b() {
        return this.f49705a.m34823c() ? AbstractC5573w.m25400a(AbstractC5573w.b.OPENING) : AbstractC5573w.m25400a(AbstractC5573w.b.PENDING_OPEN);
    }

    /* JADX INFO: renamed from: c */
    public void m51831c(InterfaceC8525p0.a aVar, AbstractC5573w.a aVar2) {
        AbstractC5573w abstractC5573wM51830b;
        if (aVar2 == null || aVar2.mo25056d() != 8) {
            switch (a.f49707a[aVar.ordinal()]) {
                case 1:
                    abstractC5573wM51830b = m51830b();
                    break;
                case 2:
                    abstractC5573wM51830b = AbstractC5573w.m25401b(AbstractC5573w.b.OPENING, aVar2);
                    break;
                case 3:
                case 4:
                    abstractC5573wM51830b = AbstractC5573w.m25401b(AbstractC5573w.b.OPEN, aVar2);
                    break;
                case 5:
                case 6:
                    abstractC5573wM51830b = AbstractC5573w.m25401b(AbstractC5573w.b.CLOSING, aVar2);
                    break;
                case 7:
                case 8:
                    abstractC5573wM51830b = AbstractC5573w.m25401b(AbstractC5573w.b.CLOSED, aVar2);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + aVar);
            }
        } else {
            abstractC5573wM51830b = AbstractC5573w.m25401b(AbstractC5573w.b.CLOSED, aVar2);
        }
        C5555r1.m25289a("CameraStateMachine", "New public camera state " + abstractC5573wM51830b + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f49706b.mo3592f(), abstractC5573wM51830b)) {
            return;
        }
        C5555r1.m25289a("CameraStateMachine", "Publishing new public camera state " + abstractC5573wM51830b);
        this.f49706b.mo3599m(abstractC5573wM51830b);
    }
}
