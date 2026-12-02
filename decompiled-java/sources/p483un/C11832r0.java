package p483un;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaRecorder;
import android.os.Build;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AudioConfiguration;
import sn.C11016d;
import sn.C11039k1;

/* JADX INFO: renamed from: un.r0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103R\u0016\u00107\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010;R\u0011\u0010>\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b5\u0010=¨\u0006?"}, m29992d2 = {"Lun/r0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lun/h0;", "cameraChoice", BuildConfig.FLAVOR, "fps", "orientationHint", BuildConfig.FLAVOR, "recordAudio", "<init>", "(Landroid/content/Context;Lun/h0;IIZ)V", BuildConfig.FLAVOR, "p", "(Leu/b;)Ljava/lang/Object;", "Ljava/io/File;", "q", "h", "m", "()V", "isInitialPrepare", "n", "(Z)V", "l", "j", "()Ljava/io/File;", "Landroid/media/MediaRecorder;", "k", "()Landroid/media/MediaRecorder;", "a", "Landroid/content/Context;", "b", "Lun/h0;", "c", "I", "d", "e", "Z", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getOnSurfaceChanged", "()Lkotlin/jvm/functions/Function0;", "o", "(Lkotlin/jvm/functions/Function0;)V", "onSurfaceChanged", "Landroid/view/Surface;", "g", "Landroid/view/Surface;", "_surface", "Ljava/io/File;", "currentFile", "i", "Landroid/media/MediaRecorder;", "mediaRecorder", "isPrepared", "isDestroyed", "Lkv/a;", "Lkv/a;", "mutex", "()Landroid/view/Surface;", "surface", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11832r0 {

    /* JADX INFO: renamed from: n */
    public static final boolean f43303n = true;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11812h0 cameraChoice;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int fps;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int orientationHint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean recordAudio;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onSurfaceChanged;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Surface _surface;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public File currentFile;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public MediaRecorder mediaRecorder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isPrepared;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isDestroyed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: un.r0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.MediaRecorderWrapper", m26366f = "MediaRecorderWrapper.kt", m26367l = {212}, m26368m = "destroy")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f43316t;

        /* JADX INFO: renamed from: u */
        public int f43317u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f43318v;

        /* JADX INFO: renamed from: x */
        public int f43320x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43318v = obj;
            this.f43320x |= Integer.MIN_VALUE;
            return C11832r0.this.m45717h(this);
        }
    }

    /* JADX INFO: renamed from: un.r0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.MediaRecorderWrapper$startRecording$2", m26366f = "MediaRecorderWrapper.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43321t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11832r0.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws IOException {
            C5447c.m24843e();
            if (this.f43321t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            try {
                C11832r0.this.mediaRecorder.start();
            } catch (IllegalStateException unused) {
                C11832r0.this.mediaRecorder.reset();
                C11832r0.this.m45721l(false);
                C11832r0.this.mediaRecorder.start();
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.r0$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ljava/io/File;", "<anonymous>", "(Lav/p0;)Ljava/io/File;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.MediaRecorderWrapper$stopRecording$2", m26366f = "MediaRecorderWrapper.kt", m26367l = {212}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super File>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f43323t;

        /* JADX INFO: renamed from: u */
        public Object f43324u;

        /* JADX INFO: renamed from: v */
        public int f43325v;

        /* JADX INFO: renamed from: w */
        public int f43326w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11832r0.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super File> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7383a interfaceC7383a;
            C11832r0 c11832r0;
            File file;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43326w;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                interfaceC7383a = C11832r0.this.mutex;
                C11832r0 c11832r1 = C11832r0.this;
                this.f43323t = interfaceC7383a;
                this.f43324u = c11832r1;
                this.f43325v = 0;
                this.f43326w = 1;
                if (interfaceC7383a.mo221d(null, this) == objM24843e) {
                    return objM24843e;
                }
                c11832r0 = c11832r1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11832r0 = (C11832r0) this.f43324u;
                interfaceC7383a = (InterfaceC7383a) this.f43323t;
                C13947o.m52701b(obj);
            }
            try {
                if (c11832r0.isDestroyed) {
                    interfaceC7383a.mo223f(null);
                    return null;
                }
                try {
                    c11832r0.mediaRecorder.stop();
                    file = c11832r0.currentFile;
                } catch (RuntimeException unused) {
                    c11832r0.currentFile.delete();
                    file = null;
                }
                c11832r0.mediaRecorder.release();
                if (c11832r0.isDestroyed) {
                    interfaceC7383a.mo223f(null);
                    return file;
                }
                c11832r0.mediaRecorder = c11832r0.m45720k();
                c11832r0.m45721l(false);
                interfaceC7383a.mo223f(null);
                return file;
            } catch (Throwable th2) {
                interfaceC7383a.mo223f(null);
                throw th2;
            }
        }
    }

    public C11832r0(@NotNull Context context, @NotNull C11812h0 cameraChoice, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraChoice, "cameraChoice");
        this.context = context;
        this.cameraChoice = cameraChoice;
        this.fps = i10;
        this.orientationHint = i11;
        this.recordAudio = z10;
        this._surface = f43303n ? MediaCodec.createPersistentInputSurface() : null;
        this.currentFile = m45719j();
        this.mediaRecorder = m45720k();
        this.mutex = C7389g.m30891b(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: h */
    public final Object m45717h(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        b bVar;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f43320x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f43320x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f43318v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f43320x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (this.isDestroyed) {
                return Unit.f28062a;
            }
            InterfaceC7383a interfaceC7383a2 = this.mutex;
            bVar.f43316t = interfaceC7383a2;
            bVar.f43317u = 0;
            bVar.f43320x = 1;
            if (interfaceC7383a2.mo221d(null, bVar) == objM24843e) {
                return objM24843e;
            }
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) bVar.f43316t;
            C13947o.m52701b(obj);
        }
        try {
            if (this.isDestroyed) {
                Unit unit = Unit.f28062a;
                interfaceC7383a.mo223f(null);
                return unit;
            }
            this.isDestroyed = true;
            Unit unit2 = Unit.f28062a;
            interfaceC7383a.mo223f(null);
            try {
                m45718i().release();
            } catch (RuntimeException unused) {
            }
            try {
                this.mediaRecorder.stop();
            } catch (RuntimeException unused2) {
            } finally {
                this.currentFile.delete();
            }
            return Unit.f28062a;
        } catch (Throwable th2) {
            interfaceC7383a.mo223f(null);
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final Surface m45718i() {
        Surface surface = this._surface;
        if (surface != null) {
            return surface;
        }
        Surface surface2 = this.mediaRecorder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
        return surface2;
    }

    /* JADX INFO: renamed from: j */
    public final File m45719j() {
        return new File(this.context.getCacheDir(), "video_recording_" + System.currentTimeMillis() + ".mp4");
    }

    /* JADX INFO: renamed from: k */
    public final MediaRecorder m45720k() {
        if (Build.VERSION.SDK_INT < 31) {
            return new MediaRecorder();
        }
        C11830q0.m45709a();
        return C11828p0.m45708a(this.context);
    }

    /* JADX INFO: renamed from: l */
    public final void m45721l(boolean isInitialPrepare) throws IOException {
        if (!isInitialPrepare) {
            this.currentFile = m45719j();
        }
        m45723n(isInitialPrepare);
    }

    /* JADX INFO: renamed from: m */
    public final void m45722m() {
        if (this.isPrepared) {
            return;
        }
        this.isPrepared = true;
        m45721l(true);
    }

    /* JADX INFO: renamed from: n */
    public final void m45723n(boolean isInitialPrepare) throws IOException {
        Function0<Unit> function0;
        this.mediaRecorder.setVideoSource(2);
        if (this.recordAudio) {
            this.mediaRecorder.setAudioSource(1);
        }
        this.mediaRecorder.setOutputFormat(2);
        this.mediaRecorder.setVideoFrameRate(this.fps);
        this.mediaRecorder.setVideoSize(this.cameraChoice.getSize().getWidth(), this.cameraChoice.getSize().getHeight());
        this.mediaRecorder.setVideoEncoder(2);
        this.mediaRecorder.setVideoEncodingBitRate(C11039k1.m43485a(this.cameraChoice.getSize().getWidth(), this.cameraChoice.getSize().getHeight()));
        if (this.recordAudio) {
            AudioConfiguration audioConfigurationM43402a = C11016d.m43402a();
            if (audioConfigurationM43402a != null) {
                this.mediaRecorder.setAudioSamplingRate(audioConfigurationM43402a.getSampleRateInHz());
                this.mediaRecorder.setAudioChannels(1);
            }
            this.mediaRecorder.setAudioEncoder(3);
        }
        this.mediaRecorder.setOrientationHint(this.orientationHint);
        boolean z10 = f43303n;
        if (z10) {
            this.mediaRecorder.setInputSurface(m45718i());
        }
        this.mediaRecorder.setOutputFile(this.currentFile.getAbsolutePath());
        this.mediaRecorder.prepare();
        if (z10 || isInitialPrepare || (function0 = this.onSurfaceChanged) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: renamed from: o */
    public final void m45724o(@Nullable Function0<Unit> function0) {
        this.onSurfaceChanged = function0;
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final Object m45725p(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(C0979g1.m5661a(), new c(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public final Object m45726q(@NotNull InterfaceC4681b<? super File> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5661a(), new d(null), interfaceC4681b);
    }
}
