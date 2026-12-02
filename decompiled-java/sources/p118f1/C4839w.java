package p118f1;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p261l2.C7423g;
import p353p0.C9824f;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f1.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010*R\u0016\u0010,\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0016\u0010-\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010+¨\u0006/"}, m29992d2 = {"Lf1/w;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lf1/r0;", "recorder", "Lf1/u;", "outputOptions", "<init>", "(Landroid/content/Context;Lf1/r0;Lf1/u;)V", "a", "()Landroid/content/Context;", "e", "()Lf1/r0;", "d", "()Lf1/u;", "Ljava/util/concurrent/Executor;", "c", "()Ljava/util/concurrent/Executor;", "Lx2/a;", "Lf1/b2;", "b", "()Lx2/a;", BuildConfig.FLAVOR, "f", "()Z", "g", "h", "initialMuted", "k", "(Z)Lf1/w;", "listenerExecutor", "listener", "Lf1/e1;", "i", "(Ljava/util/concurrent/Executor;Lx2/a;)Lf1/e1;", "Lf1/r0;", "Lf1/u;", "Landroid/content/Context;", "applicationContext", "Lx2/a;", "eventListener", "Ljava/util/concurrent/Executor;", "Z", "isAudioEnabled", "isAudioInitialMuted", "isPersistent", "camera-video_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4839w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4825r0 recorder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4833u outputOptions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12772a<AbstractC4777b2> eventListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Executor listenerExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isAudioEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isAudioInitialMuted;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isPersistent;

    public C4839w(@NotNull Context context, @NotNull C4825r0 recorder, @NotNull AbstractC4833u outputOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(outputOptions, "outputOptions");
        this.recorder = recorder;
        this.outputOptions = outputOptions;
        Context contextM39276a = C9824f.m39276a(context);
        Intrinsics.checkNotNullExpressionValue(contextM39276a, "getApplicationContext(...)");
        this.applicationContext = contextM39276a;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ C4839w m22979l(C4839w c4839w, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c4839w.m22990k(z10);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final InterfaceC12772a<AbstractC4777b2> m22981b() {
        return this.eventListener;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Executor getListenerExecutor() {
        return this.listenerExecutor;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final AbstractC4833u getOutputOptions() {
        return this.outputOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C4825r0 getRecorder() {
        return this.recorder;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsAudioEnabled() {
        return this.isAudioEnabled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsAudioInitialMuted() {
        return this.isAudioInitialMuted;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsPersistent() {
        return this.isPersistent;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final C4787e1 m22988i(@NotNull Executor listenerExecutor, @NotNull InterfaceC12772a<AbstractC4777b2> listener) {
        Intrinsics.checkNotNullParameter(listenerExecutor, "listenerExecutor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C12778g.m48588h(listenerExecutor, "Listener Executor can't be null.");
        C12778g.m48588h(listener, "Event listener can't be null");
        this.listenerExecutor = listenerExecutor;
        this.eventListener = listener;
        C4787e1 c4787e1M22907u0 = this.recorder.m22907u0(this);
        Intrinsics.checkNotNullExpressionValue(c4787e1M22907u0, "start(...)");
        return c4787e1M22907u0;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C4839w m22989j() {
        return m22979l(this, false, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C4839w m22990k(boolean initialMuted) {
        if (C7423g.m31017b(this.applicationContext, "android.permission.RECORD_AUDIO") == -1) {
            throw new SecurityException("Attempted to enable audio for recording but application does not have RECORD_AUDIO permission granted.");
        }
        C12778g.m48590j(this.recorder.m22879P(), "The Recorder this recording is associated to doesn't support audio.");
        this.isAudioEnabled = true;
        this.isAudioInitialMuted = initialMuted;
        return this;
    }
}
