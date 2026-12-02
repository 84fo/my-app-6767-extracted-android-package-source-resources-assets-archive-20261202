package sn;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import androidx.camera.view.PreviewView;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.C4684e;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C1046v1;
import p063d1.C3527k;
import p117f0.C4765h;
import p118f1.C4771a0;
import p118f1.C4818p;
import p118f1.C4820p1;
import p118f1.C4825r0;
import p118f1.C4842x;
import p140fu.C5446b;
import p140fu.C5447c;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p144g0.C5522j0;
import p144g0.C5534m0;
import p144g0.C5566u0;
import p144g0.C5569v;
import p144g0.C5580x2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5561t;
import p204j.AbstractC6689a;
import p204j.ActivityC6690b;
import p261l2.C7418b;
import p571xq.C12928g;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7249c;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: sn.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001*B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0086@¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u00102\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, m29992d2 = {"Lsn/t;", BuildConfig.FLAVOR, "Ler/c;", "sdkFilesManager", "<init>", "(Ler/c;)V", "Landroidx/camera/view/PreviewView;", "previewView", "Lsn/t$a;", "cameraDirection", "Lg0/u0$a;", "imageAnalyzer", BuildConfig.FLAVOR, "useCameraCapture", "useVideoCapture", "Lkotlin/Function1;", "Lsn/k;", BuildConfig.FLAVOR, "onCameraError", "f", "(Landroidx/camera/view/PreviewView;Lsn/t$a;Lg0/u0$a;ZZLkotlin/jvm/functions/Function1;)V", "enable", "c", "(Z)V", "d", "(Landroidx/camera/view/PreviewView;)V", "Lzt/n;", "Ljava/io/File;", "m", "(Ler/c;Leu/b;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "isAudioRequired", "k", "(Landroid/content/Context;Z)Z", "l", "(Leu/b;)Ljava/lang/Object;", "Lg0/l;", "camera", "Lsn/v;", "j", "(Lg0/l;)Lsn/v;", "a", "Ler/c;", "Lsn/x;", "b", "Lsn/x;", "currentCameraSession", "e", "()Lsn/v;", "cameraProperties", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11056t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C11064x currentCameraSession;

    /* JADX INFO: renamed from: sn.t$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Lsn/t$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        FRONT,
        BACK,
        EXTERNAL;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f40939e = C6362b.m27375a(m43547a());
    }

    /* JADX INFO: renamed from: sn.t$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"sn/t$b", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onDestroy", "(Landroidx/lifecycle/s;)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0690f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ExecutorService f40940a;

        public b(ExecutorService executorService) {
            this.f40940a = executorService;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.f40940a.shutdown();
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: sn.t$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraPreview", m26366f = "CameraPreview.kt", m26367l = {227}, m26368m = "stopVideo-IoAF18A")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f40941t;

        /* JADX INFO: renamed from: u */
        public Object f40942u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f40943v;

        /* JADX INFO: renamed from: x */
        public int f40945x;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40943v = obj;
            this.f40945x |= Integer.MIN_VALUE;
            Object objM43545l = C11056t.this.m43545l(this);
            return objM43545l == C5447c.m24843e() ? objM43545l : C13946n.m52690a(objM43545l);
        }
    }

    /* JADX INFO: renamed from: sn.t$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraPreview", m26366f = "CameraPreview.kt", m26367l = {189}, m26368m = "takePicture-gIAlu-s")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f40946t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f40947u;

        /* JADX INFO: renamed from: w */
        public int f40949w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40947u = obj;
            this.f40949w |= Integer.MIN_VALUE;
            Object objM43546m = C11056t.this.m43546m(null, this);
            return objM43546m == C5447c.m24843e() ? objM43546m : C13946n.m52690a(objM43546m);
        }
    }

    /* JADX INFO: renamed from: sn.t$e */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"sn/t$e", "Lg0/f1$g;", "Lg0/f1$i;", "outputFileResults", BuildConfig.FLAVOR, "d", "(Lg0/f1$i;)V", "Lg0/h1;", "exception", "e", "(Lg0/h1;)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements C5507f1.g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4681b<C13946n<? extends File>> f40950a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f40951b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b, File file) {
            this.f40950a = interfaceC4681b;
            this.f40951b = file;
        }

        @Override // p144g0.C5507f1.g
        /* JADX INFO: renamed from: d */
        public void mo25157d(C5507f1.i outputFileResults) {
            Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
            InterfaceC4681b<C13946n<? extends File>> interfaceC4681b = this.f40950a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC4681b.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(this.f40951b))));
        }

        @Override // p144g0.C5507f1.g
        /* JADX INFO: renamed from: e */
        public void mo25158e(C5515h1 exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            InterfaceC4681b<C13946n<? extends File>> interfaceC4681b = this.f40950a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC4681b.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(exception)))));
        }
    }

    public C11056t(@NotNull C4468c sdkFilesManager) {
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.sdkFilesManager = sdkFilesManager;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m43536g(C11056t c11056t, PreviewView previewView, a aVar, C5566u0.a aVar2, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        c11056t.m43542f(previewView, aVar, aVar2, z10, z11, function1);
    }

    /* JADX INFO: renamed from: h */
    public static final void m43537h(final PreviewView previewView, final boolean z10, final C5566u0.a aVar, final boolean z11, final C5569v c5569v, final C11056t c11056t, final Function1 function1) {
        if (previewView.isAttachedToWindow()) {
            Context context = previewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AbstractC6689a abstractC6689aM28306t1 = C11017d0.m43404b(context).m28306t1();
            if (abstractC6689aM28306t1 != null) {
                abstractC6689aM28306t1.mo28282k();
            }
            final int rotation = previewView.getDisplay().getRotation();
            final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            C3527k.Companion aVar2 = C3527k.INSTANCE;
            Context context2 = previewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final InterfaceFutureC10017x<C3527k> interfaceFutureC10017xM18684c = aVar2.m18684c(context2);
            interfaceFutureC10017xM18684c.mo39979a(new Runnable() { // from class: sn.s
                @Override // java.lang.Runnable
                public final void run() {
                    C11056t.m43538i(interfaceFutureC10017xM18684c, rotation, z10, aVar, executorServiceNewSingleThreadExecutor, z11, previewView, c5569v, c11056t, function1);
                }
            }, C7418b.m30989i(previewView.getContext()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final void m43538i(InterfaceFutureC10017x interfaceFutureC10017x, int i10, boolean z10, C5566u0.a aVar, ExecutorService executorService, boolean z11, PreviewView previewView, C5569v c5569v, C11056t c11056t, Function1 function1) {
        C5507f1 c5507f1M25126f;
        C3527k c3527k = (C3527k) interfaceFutureC10017x.get();
        C5488a2 c5488a2M25024f = new C5488a2.a().mo22811c(i10).m25024f();
        Intrinsics.checkNotNullExpressionValue(c5488a2M25024f, "build(...)");
        C5580x2.a aVar2 = new C5580x2.a();
        aVar2.m25472b(c5488a2M25024f);
        C4825r0 c4825r0M22926c = null;
        if (z10) {
            c5507f1M25126f = new C5507f1.b().m25128i(1).mo22811c(i10).m25126f();
            aVar2.m25472b(c5507f1M25126f);
        } else {
            c5507f1M25126f = null;
        }
        if (aVar != null) {
            C5566u0 c5566u0M25333f = new C5566u0.c().m25336j(0).mo22812d(new Size(2000, 2000)).mo22811c(i10).m25333f();
            Intrinsics.checkNotNullExpressionValue(c5566u0M25333f, "build(...)");
            c5566u0M25333f.m25329t0(executorService, aVar);
            aVar2.m25472b(c5566u0M25333f);
        }
        if (z11) {
            C4825r0.i iVarM22928e = new C4825r0.i().m22928e(executorService);
            C4842x c4842x = C4842x.f19461c;
            c4825r0M22926c = iVarM22928e.m22929f(C4771a0.m22630d(c4842x, C4818p.m22744b(c4842x))).m22926c();
            aVar2.m25472b(C4820p1.m22765m1(c4825r0M22926c));
        }
        c3527k.m18679h();
        try {
            Context context = previewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ActivityC6690b activityC6690bM43404b = C11017d0.m43404b(context);
            C5580x2 c5580x2M25473c = aVar2.m25473c();
            Intrinsics.checkNotNullExpressionValue(c5580x2M25473c, "build(...)");
            InterfaceC5529l interfaceC5529lM18675c = c3527k.m18675c(activityC6690bM43404b, c5569v, c5580x2M25473c);
            c11056t.currentCameraSession = new C11064x(interfaceC5529lM18675c, c5507f1M25126f, c4825r0M22926c, c11056t.m43543j(interfaceC5529lM18675c));
            Context context2 = previewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C12928g.m49504i(context2).mo3649a().mo3678a(new b(executorService));
            c5488a2M25024f.m25019q0(previewView.getSurfaceProvider());
        } catch (IllegalArgumentException unused) {
            function1.invoke(new C11061v0());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m43539c(boolean enable) {
        InterfaceC5529l interfaceC5529lM43568a;
        C11064x c11064x = this.currentCameraSession;
        if (c11064x == null || (interfaceC5529lM43568a = c11064x.getCamera()) == null) {
            return;
        }
        interfaceC5529lM43568a.mo18610c().mo25252a(enable);
    }

    /* JADX INFO: renamed from: d */
    public final void m43540d(@NotNull PreviewView previewView) {
        InterfaceC5529l interfaceC5529lM43568a;
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        C11064x c11064x = this.currentCameraSession;
        if (c11064x == null || (interfaceC5529lM43568a = c11064x.getCamera()) == null) {
            return;
        }
        interfaceC5529lM43568a.mo18610c().mo25255o(new C5534m0.a(new C5522j0(previewView.getDisplay(), interfaceC5529lM43568a.mo18611d(), previewView.getWidth(), previewView.getHeight()).m25364b(previewView.getWidth() / 2.0f, previewView.getHeight() / 2.0f), 1).m25262b());
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C11060v m43541e() {
        C11060v c11060vM43569b;
        C11064x c11064x = this.currentCameraSession;
        return (c11064x == null || (c11060vM43569b = c11064x.getCameraProperties()) == null) ? new C11060v(null, null, null, 0, 0, 31, null) : c11060vM43569b;
    }

    /* JADX INFO: renamed from: f */
    public final void m43542f(@NotNull final PreviewView previewView, @NotNull a cameraDirection, @Nullable final C5566u0.a imageAnalyzer, final boolean useCameraCapture, final boolean useVideoCapture, @NotNull final Function1<? super AbstractC11037k, Unit> onCameraError) {
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(cameraDirection, "cameraDirection");
        Intrinsics.checkNotNullParameter(onCameraError, "onCameraError");
        final C5569v c5569vM25361a = new C5569v.a().m25362b(cameraDirection == a.FRONT ? 0 : 1).m25361a();
        Intrinsics.checkNotNullExpressionValue(c5569vM25361a, "build(...)");
        previewView.post(new Runnable() { // from class: sn.r
            @Override // java.lang.Runnable
            public final void run() {
                C11056t.m43537h(previewView, useCameraCapture, imageAnalyzer, useVideoCapture, c5569vM25361a, this, onCameraError);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final C11060v m43543j(InterfaceC5529l camera) {
        C11060v.b bVar;
        try {
            InterfaceC5561t interfaceC5561tMo18611d = camera.mo18611d();
            Intrinsics.checkNotNullExpressionValue(interfaceC5561tMo18611d, "getCameraInfo(...)");
            C4765h c4765hM22607a = C4765h.m22607a(interfaceC5561tMo18611d);
            Intrinsics.checkNotNullExpressionValue(c4765hM22607a, "from(...)");
            String strM22609c = c4765hM22607a.m22609c();
            Intrinsics.checkNotNullExpressionValue(strM22609c, "getCameraId(...)");
            Rect rect = (Rect) c4765hM22607a.m22608b(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect == null) {
                rect = new Rect();
            }
            Size size = new Size(rect.width(), rect.height());
            Integer num = (Integer) c4765hM22607a.m22608b(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == 1) {
                bVar = C11060v.b.Environment;
            } else {
                bVar = (num != null && num.intValue() == 0) ? C11060v.b.User : C11060v.b.Unknown;
            }
            C11060v.b bVar2 = bVar;
            Range[] rangeArr = (Range[]) c4765hM22607a.m22608b(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int iIntValue = 0;
            if (rangeArr != null && rangeArr.length != 0) {
                Iterator itM30320a = C7249c.m30320a(rangeArr);
                while (itM30320a.hasNext()) {
                    Integer num2 = (Integer) ((Range) itM30320a.next()).getUpper();
                    if (num2.intValue() > iIntValue) {
                        Intrinsics.checkNotNull(num2);
                        iIntValue = num2.intValue();
                    }
                }
            }
            return new C11060v(strM22609c, bVar2, size, iIntValue, 0, 16, null);
        } catch (IllegalArgumentException unused) {
            return new C11060v(null, null, null, 0, 0, 31, null);
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m43544k(@NotNull Context context, boolean isAudioRequired) {
        C4825r0 c4825r0M43572e;
        Intrinsics.checkNotNullParameter(context, "context");
        C11064x c11064x = this.currentCameraSession;
        if (c11064x == null || c11064x.getCurrentRecordingHelper() != null || (c4825r0M43572e = c11064x.getRecorder()) == null) {
            return false;
        }
        c11064x.m43573f(C11067y0.INSTANCE.m43582a(c4825r0M43572e, context, this.sdkFilesManager, isAudioRequired));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: l */
    public final Object m43545l(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        c cVar;
        C11064x c11064x;
        Object value;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f40945x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f40945x = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object obj = cVar.f40943v;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f40945x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C11064x c11064x2 = this.currentCameraSession;
            if (c11064x2 == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C11057t0()));
            }
            C11067y0 c11067y0M43570c = c11064x2.getCurrentRecordingHelper();
            if (c11067y0M43570c == null) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C11057t0()));
            }
            cVar.f40941t = c11064x2;
            cVar.f40942u = C6015l.m26378a(c11067y0M43570c);
            cVar.f40945x = 1;
            Object objM43581e = c11067y0M43570c.m43581e(cVar);
            if (objM43581e == objM24843e) {
                return objM24843e;
            }
            c11064x = c11064x2;
            value = objM43581e;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11064x = (C11064x) cVar.f40941t;
            C13947o.m52701b(obj);
            value = ((C13946n) obj).getValue();
        }
        c11064x.m43573f(null);
        return value;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: m */
    public final Object m43546m(@NotNull C4468c c4468c, @NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f40949w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f40949w = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objM22249a = dVar.f40947u;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f40949w;
        if (i11 == 0) {
            C13947o.m52701b(objM22249a);
            dVar.f40946t = c4468c;
            dVar.f40949w = 1;
            C4684e c4684e = new C4684e(C5446b.m24841c(dVar));
            C11064x c11064x = this.currentCameraSession;
            C5507f1 c5507f1M43571d = c11064x != null ? c11064x.getImageCapture() : null;
            if (c5507f1M43571d == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                c4684e.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(new C11061v0())))));
            } else {
                File fileM21649e = c4468c.m21649e("jpg");
                C5507f1.h hVarM25165a = new C5507f1.h.a(fileM21649e).m25165a();
                Intrinsics.checkNotNullExpressionValue(hVarM25165a, "build(...)");
                c5507f1M43571d.m25107T0(hVarM25165a, C1046v1.m5950a(C0979g1.m5663c().getImmediate()), new e(c4684e, fileM21649e));
            }
            objM22249a = c4684e.m22249a();
            if (objM22249a == C5447c.m24843e()) {
                C6011h.m26375c(dVar);
            }
            if (objM22249a == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM22249a);
        }
        return ((C13946n) objM22249a).getValue();
    }
}
