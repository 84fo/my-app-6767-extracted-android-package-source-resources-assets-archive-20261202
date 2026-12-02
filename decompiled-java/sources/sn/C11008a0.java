package sn;

import android.content.Context;
import android.view.View;
import androidx.camera.view.PreviewView;
import androidx.p637lifecycle.InterfaceC0688e0;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p599yn.InterfaceC13301a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.a0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0096@¢\u0006\u0004\b\u001e\u0010\u001dJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0096@¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0016\u0010/\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u001c\u00104\u001a\b\u0012\u0004\u0012\u000202018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000202058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u00106R\u0014\u0010:\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u00109R\u0014\u0010<\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010;¨\u0006="}, m29992d2 = {"Lsn/a0;", "Lsn/i;", "Landroid/content/Context;", "context", "Lyn/a;", "cameraStatsManager", "Ler/c;", "sdkFilesManager", "Lsn/t;", "cameraPreview", "Landroidx/camera/view/PreviewView;", "previewView", "Lsn/z;", "cameraXBinder", BuildConfig.FLAVOR, "isAudioRequired", "<init>", "(Landroid/content/Context;Lyn/a;Ler/c;Lsn/t;Landroidx/camera/view/PreviewView;Lsn/z;Z)V", BuildConfig.FLAVOR, "j", "()V", "destroy", "enable", "a", "(Z)V", "d", "Lzt/n;", "Ljava/io/File;", "g", "(Leu/b;)Ljava/lang/Object;", "i", "k", "enableAnalyzer", "e", "Landroid/content/Context;", "b", "Lyn/a;", "c", "Ler/c;", "Lsn/t;", "Landroidx/camera/view/PreviewView;", "n", "()Landroidx/camera/view/PreviewView;", "f", "Lsn/z;", "Z", "h", "isBound", "recordingStarted", "Ldv/c0;", "Lsn/y;", "Ldv/c0;", "_previewState", "Ldv/p0;", "()Ldv/p0;", "cameraState", "Lsn/v;", "()Lsn/v;", "cameraProperties", "()Z", "isRecordingLocally", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11008a0 implements InterfaceC11031i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final PreviewView previewView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11068z cameraXBinder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isAudioRequired;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isBound;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile boolean recordingStarted;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3911c0<InterfaceC11066y> _previewState;

    /* JADX INFO: renamed from: sn.a0$a */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lsn/a0$a;", BuildConfig.FLAVOR, "Lsn/t;", "cameraPreview", "Landroidx/camera/view/PreviewView;", "previewView", "Lsn/z;", "cameraXBinder", BuildConfig.FLAVOR, "isAudioRequired", "Lsn/a0;", "a", "(Lsn/t;Landroidx/camera/view/PreviewView;Lsn/z;Z)Lsn/a0;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C11008a0 mo43381a(@NotNull C11056t cameraPreview, @NotNull PreviewView previewView, @NotNull InterfaceC11068z cameraXBinder, boolean isAudioRequired);
    }

    /* JADX INFO: renamed from: sn.a0$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"sn/a0$b", "Landroidx/lifecycle/e0;", "Landroidx/camera/view/PreviewView$e;", "value", BuildConfig.FLAVOR, "b", "(Landroidx/camera/view/PreviewView$e;)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0688e0<PreviewView.EnumC0307e> {
        public b() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(PreviewView.EnumC0307e value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (value == PreviewView.EnumC0307e.STREAMING) {
                C11008a0.this._previewState.setValue(new InterfaceC11066y.Ready(true));
                C11008a0.this.mo43371c().getPreviewStreamState().mo3600n(this);
            }
        }
    }

    /* JADX INFO: renamed from: sn.a0$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"sn/a0$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
            C11008a0.this.cameraStatsManager.mo50819d();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
            C11008a0.this.cameraStatsManager.mo50818c();
        }
    }

    /* JADX INFO: renamed from: sn.a0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraXController", m26366f = "CameraXController.kt", m26367l = {113}, m26368m = "stopVideo-IoAF18A")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f40743t;

        /* JADX INFO: renamed from: v */
        public int f40745v;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40743t = obj;
            this.f40745v |= Integer.MIN_VALUE;
            Object objMo43379k = C11008a0.this.mo43379k(this);
            return objMo43379k == C5447c.m24843e() ? objMo43379k : C13946n.m52690a(objMo43379k);
        }
    }

    /* JADX INFO: renamed from: sn.a0$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraXController", m26366f = "CameraXController.kt", m26367l = {97}, m26368m = "takePicture-IoAF18A")
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f40746t;

        /* JADX INFO: renamed from: v */
        public int f40748v;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40746t = obj;
            this.f40748v |= Integer.MIN_VALUE;
            Object objMo43375g = C11008a0.this.mo43375g(this);
            return objMo43375g == C5447c.m24843e() ? objMo43375g : C13946n.m52690a(objMo43375g);
        }
    }

    public C11008a0(@NotNull Context context, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C4468c sdkFilesManager, @NotNull C11056t cameraPreview, @NotNull PreviewView previewView, @NotNull InterfaceC11068z cameraXBinder, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(cameraXBinder, "cameraXBinder");
        this.context = context;
        this.cameraStatsManager = cameraStatsManager;
        this.sdkFilesManager = sdkFilesManager;
        this.cameraPreview = cameraPreview;
        this.previewView = previewView;
        this.cameraXBinder = cameraXBinder;
        this.isAudioRequired = z10;
        this._previewState = C3941r0.m20075a(InterfaceC11066y.c.f40985a);
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: a */
    public void mo43369a(boolean enable) {
        this.cameraPreview.m43539c(enable);
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC3937p0<InterfaceC11066y> mo43370b() {
        return this._previewState;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: d */
    public void mo43372d() {
        this.cameraPreview.m43540d(mo43371c());
    }

    @Override // sn.InterfaceC11031i
    public void destroy() {
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: e */
    public void mo43373e(boolean enableAnalyzer) {
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: f */
    public C11060v mo43374f() {
        return this.cameraPreview.m43541e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo43375g(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        e eVar;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f40748v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f40748v = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object obj = eVar.f40746t;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f40748v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C13946n) obj).getValue();
        }
        C13947o.m52701b(obj);
        C11056t c11056t = this.cameraPreview;
        C4468c c4468c = this.sdkFilesManager;
        eVar.f40748v = 1;
        Object objM43546m = c11056t.m43546m(c4468c, eVar);
        return objM43546m == objM24843e ? objM24843e : objM43546m;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getRecordingOngoing() {
        return this.recordingStarted;
    }

    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo43377i(@NotNull InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        if (this.recordingStarted) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C6005b.m26361a(false));
        }
        try {
            boolean zM43544k = this.cameraPreview.m43544k(this.context, this.isAudioRequired);
            if (zM43544k) {
                this.recordingStarted = true;
            }
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C6005b.m26361a(zM43544k));
        } catch (C11049p0 e10) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(e10));
        }
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: j */
    public void mo43378j() {
        if (this.isBound) {
            return;
        }
        this._previewState.setValue(InterfaceC11066y.d.f40986a);
        this.isBound = true;
        this.cameraXBinder.mo33370a();
        mo43371c().getPreviewStreamState().m3596j(new b());
        if (mo43371c().isAttachedToWindow()) {
            this.cameraStatsManager.mo50819d();
        }
        mo43371c().addOnAttachStateChangeListener(new c());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo43379k(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f40745v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f40745v = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f40743t;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f40745v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C13946n) obj).getValue();
        }
        C13947o.m52701b(obj);
        if (!this.recordingStarted) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C11057t0()));
        }
        this.recordingStarted = false;
        C11056t c11056t = this.cameraPreview;
        dVar.f40745v = 1;
        Object objM43545l = c11056t.m43545l(dVar);
        return objM43545l == objM24843e ? objM24843e : objM43545l;
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter and merged with bridge method [inline-methods] */
    public PreviewView getPreviewView() {
        return this.previewView;
    }
}
