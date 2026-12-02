package p136fp;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import ir.C6664b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.EnumC7360l;
import ls.C7686g;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p081dp.EnumC3881e;
import p112ep.C4397e;
import p140fu.C5447c;
import p201ip.C6636l;
import p483un.C11801c;
import p509vo.AbstractC12187i3;
import p509vo.AbstractC12189j0;
import p509vo.C12152b3;
import p509vo.C12161d2;
import p509vo.C12184i0;
import p509vo.Frame;
import p509vo.IdConfig;
import p509vo.InterfaceC12208n;
import p509vo.InterfaceC12267y3;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11008a0;
import sn.C11060v;

/* JADX INFO: renamed from: fp.v0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJQ\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m29992d2 = {"Lfp/v0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lir/b;", "navigationStateManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Lsn/a0$a;Lun/c$a;Lir/b;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lvo/d2$a;", "renderProps", "Lvo/j0$e;", "renderState", "Lls/g;", "Lvo/j0;", "workflowContext", "Lip/l;", "videoCaptureHelper", "Lkotlin/Function1;", "Lvo/d2$b;", BuildConfig.FLAVOR, "onOutput", "Lkr/l;", "transition", "Lvo/y3;", "i", "(Lvo/d2$a;Lvo/j0$e;Lls/g;Lip/l;Lkotlin/jvm/functions/Function1;Lkr/l;)Lvo/y3;", "Ljava/io/File;", "file", "Lsn/v;", "cameraProperties", "h", "(Ljava/io/File;Lvo/j0$e;Lvo/d2$a;Lip/l;Lsn/v;Lls/g;)V", "a", "Landroid/content/Context;", "b", "Lsn/a0$a;", "c", "Lun/c$a;", "d", "Lir/b;", "e", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5331v0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11008a0.a cameraXControllerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C11801c.a camera2ControllerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: fp.v0$a */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.renderers.GovIdLocalVideoCaptureRenderer$renderFinalizeVideoCapture$1", m26366f = "GovIdLocalVideoCaptureRenderer.kt", m26367l = {54}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f21003t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC12189j0.FinalizeLocalVideoCapture f21004u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7686g<AbstractC12189j0> f21005v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC12189j0.FinalizeLocalVideoCapture finalizeLocalVideoCapture, C7686g<AbstractC12189j0> c7686g, InterfaceC4681b<? super a> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f21004u = finalizeLocalVideoCapture;
            this.f21005v = c7686g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f21004u, this.f21005v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f21003t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long minDurationMs = this.f21004u.getMinDurationMs();
                this.f21003t = 1;
                if (C1061z0.m5964b(minDurationMs, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = this.f21005v.m31756i();
            AbstractC12189j0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = interfaceC7687hM31756i instanceof AbstractC12189j0.FinalizeLocalVideoCapture ? (AbstractC12189j0.FinalizeLocalVideoCapture) interfaceC7687hM31756i : null;
            if (finalizeLocalVideoCapture == null) {
                return Unit.f28062a;
            }
            this.f21005v.m31762p(AbstractC12189j0.FinalizeLocalVideoCapture.m47248H(finalizeLocalVideoCapture, null, null, null, null, 0, null, null, null, 0L, true, 511, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C5331v0(@NotNull Context applicationContext, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull C6664b navigationStateManager, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.applicationContext = applicationContext;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.navigationStateManager = navigationStateManager;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m24547j(List list, C11060v c11060v) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(c11060v, "<unused var>");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m24548k(Function1 function1) {
        function1.invoke(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m24549l(C7686g c7686g, C12161d2.a aVar, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, null, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m24550m(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m24551n(C5331v0 c5331v0, AbstractC12189j0.FinalizeLocalVideoCapture finalizeLocalVideoCapture, C12161d2.a aVar, C6636l c6636l, C7686g c7686g, File file, C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        c5331v0.m24554h(file, finalizeLocalVideoCapture, aVar, c6636l, cameraProperties, c7686g);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m24552o() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m24553p(C5331v0 c5331v0, C7686g c7686g, C12161d2.a aVar) {
        C4397e.m21393q(c5331v0.applicationContext, c7686g, aVar, true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public final void m24554h(File file, AbstractC12189j0.FinalizeLocalVideoCapture renderState, C12161d2.a renderProps, C6636l videoCaptureHelper, C11060v cameraProperties, C7686g<AbstractC12189j0> workflowContext) {
        List<InterfaceC12208n> listMo47209D = renderState.mo47209D();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo47209D, 10));
        Iterator<T> it = listMo47209D.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC12208n) it.next()).getSide());
        }
        InterfaceC12208n.d dVar = InterfaceC12208n.d.FRONT;
        boolean zContains = arrayList.contains(dVar);
        InterfaceC12208n.d dVar2 = InterfaceC12208n.d.BACK;
        boolean zContains2 = arrayList.contains(dVar2);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        List listM30201d = C7218o.m30201d(new Frame(absolutePath, "video/*"));
        if (zContains && zContains2) {
            dVar = InterfaceC12208n.d.FRONT_AND_BACK;
        } else if (!zContains && zContains2) {
            dVar = dVar2;
        }
        C4397e.m21395s(renderState, workflowContext, renderProps, new InterfaceC12208n.GovernmentIdVideo(listM30201d, dVar, renderState.getId().getIdClassKey(), InterfaceC12208n.a.f44738b), renderState.getId(), videoCaptureHelper, cameraProperties, false, null, 0, null, null, 3840, null);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final InterfaceC12267y3 m24555i(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.FinalizeLocalVideoCapture renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final Function1<? super C12161d2.b, Unit> onOutput, @NotNull EnumC7360l transition) {
        IdConfig.e side;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        Intrinsics.checkNotNullParameter(transition, "transition");
        workflowContext.m31759m("finalize_delay", new a(renderState, workflowContext, null));
        AbstractC12187i3 currentPart = renderState.getCurrentPart();
        AbstractC12187i3.SideIdPart sideIdPart = currentPart instanceof AbstractC12187i3.SideIdPart ? (AbstractC12187i3.SideIdPart) currentPart : null;
        if (sideIdPart == null || (side = sideIdPart.getSide()) == null) {
            side = IdConfig.e.Front;
        }
        IdConfig.e eVar = side;
        IdConfig.IdSideConfig idSideConfigM47124g = renderState.getId().m47124g(eVar);
        String strM46854K = C12152b3.m46854K(renderProps.getStrings(), eVar, renderState.getId().getIdClassKey(), renderState.getCountryCode());
        String strM46853J = C12152b3.m46853J(renderProps.getStrings(), eVar, renderState.getId().getIdClassKey(), renderState.getCountryCode());
        String capturing = renderProps.getStrings().getCapturing();
        InterfaceC12267y3.b.a aVar = InterfaceC12267y3.b.a.Disabled;
        EnumC3881e type = renderState.getId().getType();
        InterfaceC12267y3.f overlay = idSideConfigM47124g.getOverlay();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        List listM30215k = C7220p.m30215k();
        int partIndex = renderState.getPartIndex();
        Function1<Throwable, Unit> function1M21382f = C4397e.m21382f(workflowContext, false, onOutput);
        boolean isDelayComplete = renderState.getIsDelayComplete();
        return C12184i0.m47190f(renderProps, strM46854K, strM46853J, capturing, aVar, overlay, type, eVar, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0119: RETURN 
              (wrap vo.y3$b:0x0115: INVOKE 
              (r39v0 'renderProps' vo.d2$a)
              (r7v3 'strM46854K' java.lang.String)
              (r9v3 'strM46853J' java.lang.String)
              (r10v4 'capturing' java.lang.String)
              (r11v1 'aVar' vo.y3$b$a)
              (r13v0 'overlay' vo.y3$f)
              (r12v1 'type' dp.e)
              (r8v2 'eVar' vo.d3$e)
              (r14v0 'c6663aM28161b' ir.a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0002: ARITH (1610874880 int) & (wrap ??:SGET  A[WRAPPED] com.google.mlkit.vision.barcode.common.Barcode.FORMAT_UPC_A int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.d0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function2:0x00bc: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: fp.o0.<init>():void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function0:0x00c3: CONSTRUCTOR (r43v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE]) A[MD:(kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.p0.<init>(kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              (wrap kotlin.jvm.functions.Function0:0x00cb: CONSTRUCTOR 
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r43v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE])
             A[MD:(ls.g, vo.d2$a, kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.q0.<init>(ls.g, vo.d2$a, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              false
              (r14v1 'listM30215k' java.util.List)
              (r40v0 'renderState' vo.j0$e)
              (r16v1 'partIndex' int)
              (wrap sn.a0$a:0x00b4: IGET (r38v0 'this' fp.v0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.v0.b sn.a0$a)
              (wrap un.c$a:0x00b6: IGET (r38v0 'this' fp.v0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.v0.c un.c$a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0011: ARITH (262144 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0019: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.e0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0020: ARITH (524288 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0028: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.f0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function1:0x00d2: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: fp.r0.<init>():void type: CONSTRUCTOR))
              (r21v0 'function1M21382f' kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>)
              (wrap zn.a:?: TERNARY null = ((wrap int:0x002f: ARITH (2097152 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0034: SGET  A[WRAPPED] zn.a.c zn.a) : (wrap zn.a:0x00b2: SGET  A[WRAPPED] zn.a.b zn.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x003b: ARITH (4194304 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? true : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0046: ARITH (8388608 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : true)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0051: ARITH (16777216 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : (r25v0 'isDelayComplete' boolean))
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x005b: ARITH (33554432 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0063: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.g0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function2:0x00dc: CONSTRUCTOR 
              (r38v0 'this' fp.v0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r40v0 'renderState' vo.j0$e A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r42v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
             A[MD:(fp.v0, vo.j0$e, vo.d2$a, ip.l, ls.g):void (m), WRAPPED] call: fp.s0.<init>(fp.v0, vo.j0$e, vo.d2$a, ip.l, ls.g):void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function0:?: TERNARY null = ((wrap int:0x006a: ARITH (67108864 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0072: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.h0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function0:0x00e2: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: fp.t0.<init>():void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function0:0x00e7: CONSTRUCTOR 
              (r38v0 'this' fp.v0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
             A[MD:(fp.v0, ls.g, vo.d2$a):void (m), WRAPPED] call: fp.u0.<init>(fp.v0, ls.g, vo.d2$a):void type: CONSTRUCTOR)
              (wrap int:?: TERNARY null = ((wrap int:0x0079: ARITH (268435456 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0080: INVOKE (r39v0 'renderProps' vo.d2$a) VIRTUAL call: vo.d2.a.w():int A[MD:():int (m), WRAPPED]) : (0 int))
              (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0087: ARITH (536870912 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (null java.lang.String))
              (wrap zo.i:?: TERNARY null = ((wrap int:0x0092: ARITH (1073741824 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null zo.i) : (null zo.i))
              (wrap ks.a:?: TERNARY null = ((wrap int:0x009c: ARITH (1610874880 int) & (Integer.MIN_VALUE int) A[WRAPPED]) != (0 int)) ? (null ks.a) : (null ks.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x00a4: ARITH (3 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kr.l:?: TERNARY null = ((wrap int:0x00ad: ARITH (3 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x00b3: SGET  A[WRAPPED] kr.l.a kr.l) : (r44v0 'transition' kr.l))
             STATIC call: vo.i0.f(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.List, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b A[MD:(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, boolean, java.util.List<? extends sn.e>, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2<? super java.io.File, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b (m), WRAPPED])
             in method: fp.v0.i(vo.d2$a, vo.j0$e, ls.g<vo.j0>, ip.l, kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit>, kr.l):vo.y3, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: vo.d0, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 15 more
            */
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136fp.C5331v0.m24555i(vo.d2$a, vo.j0$e, ls.g, ip.l, kotlin.jvm.functions.Function1, kr.l):vo.y3");
    }
}
