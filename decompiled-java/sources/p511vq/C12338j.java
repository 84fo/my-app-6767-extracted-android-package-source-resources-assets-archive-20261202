package p511vq;

import android.content.Context;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6664b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import mq.AbstractC8181b0;
import mq.AbstractC8352y0;
import mq.C8238i1;
import mq.C8251j6;
import mq.C8301q5;
import mq.InterfaceC8359z0;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p483un.C11801c;
import p628zn.EnumC13875a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11008a0;
import to.C11423a;
import to.C11430e;

/* JADX INFO: renamed from: vq.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJG\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102&\u0010\u0017\u001a\"0\u0012R\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0014j\u0002`\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lvq/j;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lir/b;", "navigationStateManager", "Lto/e;", "featureFlagManager", "<init>", "(Landroid/content/Context;Lsn/a0$a;Lun/c$a;Lir/b;Lto/e;)V", "Lmq/q5$b;", "renderProps", "Lmq/y0$f;", "renderState", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/selfie/RenderContext;", "Lln/k;", "Lmq/y0;", "Lmq/q5$c;", "context", "Lmq/q5$d;", "q", "(Lmq/q5$b;Lmq/y0$f;Lln/k$a;)Lmq/q5$d;", "a", "Landroid/content/Context;", "b", "Lsn/a0$a;", "c", "Lun/c$a;", "d", "Lir/b;", "e", "Lto/e;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12338j {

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
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: vq.j$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.video_capture.LocalVideoCaptureRenderer$renderFinalizeVideoCapture$1", m26366f = "LocalVideoCaptureRenderer.kt", m26367l = {RequestError.NO_DEV_KEY}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45429t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC8352y0.FinalizeLocalVideoCapture f45430u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC7629k<C8301q5.Input, AbstractC8352y0, C8301q5.c, Object>.a f45431v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture, AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a aVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f45430u = finalizeLocalVideoCapture;
            this.f45431v = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Unit m47740p(AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = objM31587c instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) objM31587c : null;
            if (finalizeLocalVideoCapture == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(AbstractC8352y0.FinalizeLocalVideoCapture.m33969z(finalizeLocalVideoCapture, null, 0L, true, false, null, 0L, null, null, 251, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f45430u, this.f45431v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f45429t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long minDurationMs = this.f45430u.getMinDurationMs();
                this.f45429t = 1;
                if (C1061z0.m5964b(minDurationMs, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f45431v.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vq.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C12338j.a.m47740p((AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    public C12338j(@NotNull Context applicationContext, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull C6664b navigationStateManager, @NotNull C11430e featureFlagManager) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        this.applicationContext = applicationContext;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.navigationStateManager = navigationStateManager;
        this.featureFlagManager = featureFlagManager;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m47730i(AbstractC7629k.a aVar, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ArrayList arrayList = new ArrayList();
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        arrayList.add(new AbstractC8181b0.SelfieVideo(absolutePath, AbstractC8181b0.a.MANUAL));
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vq.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12338j.m47731j(arrayList, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m47731j(List list, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = objM31587c instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) objM31587c : null;
        if (finalizeLocalVideoCapture == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC8352y0.FinalizeLocalVideoCapture.m33969z(finalizeLocalVideoCapture, CollectionsKt.m30052w0(((AbstractC8352y0) action.m31587c()).mo33931w(), list), 0L, false, true, null, 0L, null, null, 246, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m47732k(AbstractC7629k.a aVar, final AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vq.g
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12338j.m47733l(finalizeLocalVideoCapture, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m47733l(AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture2 = objM31587c instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) objM31587c : null;
        if (finalizeLocalVideoCapture2 != null && finalizeLocalVideoCapture2.getIsFinalizeComplete()) {
            action.m31589e(C8251j6.m33270D(action, ((AbstractC8352y0) action.m31587c()).mo33931w(), null, finalizeLocalVideoCapture.getCameraProperties(), finalizeLocalVideoCapture.getStartSelfieTimestamp(), C8251j6.m33285k(action, false)));
            return Unit.f28062a;
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m47734m(AbstractC7629k.a aVar) {
        C8251j6.m33298x(aVar, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m47735n(AbstractC7629k.a aVar) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vq.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12338j.m47736o((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m47736o(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m47737p(C12338j c12338j, AbstractC7629k.a aVar, C8301q5.Input input) {
        C8251j6.m33300z(c12338j.applicationContext, aVar, input, true);
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final C8301q5.d m47738q(@NotNull final C8301q5.Input renderProps, @NotNull final AbstractC8352y0.FinalizeLocalVideoCapture renderState, @NotNull final AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a context) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        context.mo31521b("finalize_delay", new a(renderState, context, null));
        return C8238i1.m33260m(renderProps, context, null, null, (1006632960 & 16) != 0 ? null : null, null, false, new C8301q5.d.c.b.C14158c(new Function1() { // from class: vq.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12338j.m47730i(context, (File) obj);
            }
        }, new Function0() { // from class: vq.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12338j.m47732k(context, renderState);
            }
        }, renderState.getIsDelayComplete(), renderState.getIsFinalizeComplete() ? C8301q5.d.c.EnumC14160c.COMPLETE : C8301q5.d.c.EnumC14160c.FINALIZING, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: vq.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12338j.m47734m(context);
            }
        }, new Function0() { // from class: vq.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12338j.m47735n(context);
            }
        }, C8251j6.m33287m(context, false), new Function0() { // from class: vq.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12338j.m47737p(this.f45419a, context, renderProps);
            }
        }, EnumC13875a.Upload, null, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }
}
