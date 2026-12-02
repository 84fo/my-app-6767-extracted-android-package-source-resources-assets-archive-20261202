package sn;

import android.annotation.SuppressLint;
import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p118f1.AbstractC4777b2;
import p118f1.C4787e1;
import p118f1.C4824r;
import p118f1.C4825r0;
import p118f1.C4839w;
import p140fu.C5447c;
import p261l2.C7418b;
import p261l2.C7423g;
import p549x2.InterfaceC12772a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.y0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0003\u0013\u0011\u0015B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m29992d2 = {"Lsn/y0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lf1/r0;", "recorder", "Ler/c;", "sdkFilesManager", BuildConfig.FLAVOR, "isAudioRequired", "<init>", "(Landroid/content/Context;Lf1/r0;Ler/c;Z)V", "Lzt/n;", "Ljava/io/File;", "e", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "()V", "a", "Landroid/content/Context;", "b", "Lf1/r0;", "Ler/c;", "d", "Z", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "recordingExecutor", "Ldv/c0;", "Lsn/y0$c;", "f", "Ldv/c0;", "videoStateFlow", "Lsn/y0$b;", "g", "Lsn/y0$b;", "currentSession", "h", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11067y0 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4825r0 recorder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean isAudioRequired;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Executor recordingExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<c> videoStateFlow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public b currentSession;

    /* JADX INFO: renamed from: sn.y0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lsn/y0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lf1/r0;", "Landroid/content/Context;", "context", "Ler/c;", "sdkFilesManager", BuildConfig.FLAVOR, "isAudioRequired", "Lsn/y0;", "a", "(Lf1/r0;Landroid/content/Context;Ler/c;Z)Lsn/y0;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C11067y0 m43582a(@NotNull C4825r0 c4825r0, @NotNull Context context, @NotNull C4468c sdkFilesManager, boolean z10) throws C11049p0 {
            Intrinsics.checkNotNullParameter(c4825r0, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
            C11067y0 c11067y0 = new C11067y0(context, c4825r0, sdkFilesManager, z10);
            c11067y0.m43580c();
            return c11067y0;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: sn.y0$b */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lsn/y0$b;", BuildConfig.FLAVOR, "Lf1/e1;", "recording", "Ljava/io/File;", "outputFile", "<init>", "(Lf1/e1;Ljava/io/File;)V", BuildConfig.FLAVOR, "a", "()V", "e", "Lf1/e1;", "getRecording", "()Lf1/e1;", "b", "Ljava/io/File;", "c", "()Ljava/io/File;", BuildConfig.FLAVOR, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "d", "(Ljava/lang/Throwable;)V", "error", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C4787e1 recording;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final File outputFile;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public Throwable error;

        public b(@NotNull C4787e1 recording, @NotNull File outputFile) {
            Intrinsics.checkNotNullParameter(recording, "recording");
            Intrinsics.checkNotNullParameter(outputFile, "outputFile");
            this.recording = recording;
            this.outputFile = outputFile;
        }

        /* JADX INFO: renamed from: a */
        public final void m43583a() {
            this.recording.close();
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final File getOutputFile() {
            return this.outputFile;
        }

        /* JADX INFO: renamed from: d */
        public final void m43586d(@Nullable Throwable th2) {
            this.error = th2;
        }

        /* JADX INFO: renamed from: e */
        public final void m43587e() {
            this.recording.m22687e();
        }
    }

    /* JADX INFO: renamed from: sn.y0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Lsn/y0$c;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum c {
        NotStarted,
        Started,
        Finalized;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f41003e = C6362b.m27375a(m43588a());
    }

    /* JADX INFO: renamed from: sn.y0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.RecordingHelper", m26366f = "RecordingHelper.kt", m26367l = {87}, m26368m = "stop-IoAF18A")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f41004t;

        /* JADX INFO: renamed from: u */
        public Object f41005u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f41006v;

        /* JADX INFO: renamed from: x */
        public int f41008x;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41006v = obj;
            this.f41008x |= Integer.MIN_VALUE;
            Object objM43581e = C11067y0.this.m43581e(this);
            return objM43581e == C5447c.m24843e() ? objM43581e : C13946n.m52690a(objM43581e);
        }
    }

    /* JADX INFO: renamed from: sn.y0$e */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lsn/y0$c;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lsn/y0$c;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.RecordingHelper$stop$2", m26366f = "RecordingHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<c, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41009t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f41010u;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = new e(interfaceC4681b);
            eVar.f41010u = obj;
            return eVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            c cVar = (c) this.f41010u;
            C5447c.m24843e();
            if (this.f41009t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C6005b.m26361a(cVar != c.Finalized);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((e) create(cVar, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C11067y0(@NotNull Context context, @NotNull C4825r0 recorder, @NotNull C4468c sdkFilesManager, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.context = context;
        this.recorder = recorder;
        this.sdkFilesManager = sdkFilesManager;
        this.isAudioRequired = z10;
        Executor executorM30989i = C7418b.m30989i(context);
        Intrinsics.checkNotNullExpressionValue(executorM30989i, "getMainExecutor(...)");
        this.recordingExecutor = executorM30989i;
        this.videoStateFlow = C3941r0.m20075a(c.NotStarted);
    }

    /* JADX INFO: renamed from: d */
    public static final void m43579d(C11067y0 c11067y0, AbstractC4777b2 event) {
        File outputFile;
        Intrinsics.checkNotNullParameter(event, "event");
        b bVar = c11067y0.currentSession;
        if (event instanceof AbstractC4777b2.d) {
            c11067y0.videoStateFlow.setValue(c.Started);
            return;
        }
        if (event instanceof AbstractC4777b2.a) {
            AbstractC4777b2.a aVar = (AbstractC4777b2.a) event;
            if (aVar.m22659k()) {
                if (bVar != null) {
                    bVar.m43586d(new C11023f0("Recording completed with error code " + aVar.m22658j(), aVar.m22657i()));
                }
                if (bVar != null && (outputFile = bVar.getOutputFile()) != null) {
                    outputFile.delete();
                }
            }
            if (bVar != null) {
                bVar.m43583a();
            }
            c11067y0.currentSession = null;
            c11067y0.videoStateFlow.setValue(c.Finalized);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: c */
    public final void m43580c() throws C11049p0 {
        if (this.currentSession != null) {
            return;
        }
        File fileM21649e = this.sdkFilesManager.m21649e("mp4");
        boolean z10 = C7423g.m31017b(this.context, "android.permission.RECORD_AUDIO") == 0;
        if (this.isAudioRequired && !z10) {
            throw new C11049p0();
        }
        C4839w c4839wM22891d0 = this.recorder.m22891d0(this.context, new C4824r.a(fileM21649e).m22833a());
        if (this.isAudioRequired && z10) {
            c4839wM22891d0.m22989j();
        }
        Intrinsics.checkNotNullExpressionValue(c4839wM22891d0, "apply(...)");
        C4787e1 c4787e1M22988i = c4839wM22891d0.m22988i(this.recordingExecutor, new InterfaceC12772a() { // from class: sn.x0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C11067y0.m43579d(this.f40981a, (AbstractC4777b2) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(c4787e1M22988i, "start(...)");
        this.currentSession = new b(c4787e1M22988i, fileM21649e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: e */
    public final Object m43581e(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        d dVar;
        b bVar;
        File file;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f41008x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f41008x = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f41006v;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f41008x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            b bVar2 = this.currentSession;
            if (bVar2 == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C11057t0()));
            }
            File outputFile = bVar2.getOutputFile();
            bVar2.m43587e();
            InterfaceC3920h interfaceC3920hM19993O = C3924j.m19993O(this.videoStateFlow, new e(null));
            dVar.f41004t = bVar2;
            dVar.f41005u = outputFile;
            dVar.f41008x = 1;
            if (C3924j.m20008i(interfaceC3920hM19993O, dVar) == objM24843e) {
                return objM24843e;
            }
            bVar = bVar2;
            file = outputFile;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) dVar.f41005u;
            bVar = (b) dVar.f41004t;
            C13947o.m52701b(obj);
        }
        Throwable error = bVar.getError();
        if (error == null) {
            return C13946n.m52691b(file);
        }
        C13946n.Companion companion2 = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(error));
    }
}
