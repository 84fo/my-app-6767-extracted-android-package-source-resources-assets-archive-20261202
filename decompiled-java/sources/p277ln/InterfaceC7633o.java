package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p087dv.InterfaceC3920h;
import p575xu.InterfaceC12979m;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.o */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \b*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001\bJ\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lln/o;", "OutputT", BuildConfig.FLAVOR, "Ldv/h;", "run", "()Ldv/h;", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public interface InterfaceC7633o<OutputT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f29096a;

    /* JADX INFO: renamed from: ln.o$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u000f\u0010\u0003¨\u0006\u0011"}, m29992d2 = {"Lln/o$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "delayMs", BuildConfig.FLAVOR, "key", "Lln/o;", BuildConfig.FLAVOR, "a", "(JLjava/lang/String;)Lln/o;", "Lxu/m;", "b", "Lxu/m;", "getTYPE_OF_NOTHING$annotations", "TYPE_OF_NOTHING", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f29096a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC12979m TYPE_OF_NOTHING = C7252d0.m30332k(Void.class);

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ InterfaceC7633o m31577b(Companion companion, long j10, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = BuildConfig.FLAVOR;
            }
            return companion.m31578a(j10, str);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC7633o<Unit> m31578a(long delayMs, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new TimerWorker(delayMs, key);
        }
    }

    /* JADX INFO: renamed from: ln.o$b */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static <OutputT> boolean m31579a(@NotNull InterfaceC7633o<? extends OutputT> interfaceC7633o, @NotNull InterfaceC7633o<?> otherWorker) {
            Intrinsics.checkNotNullParameter(interfaceC7633o, "this");
            Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
            return Intrinsics.m30301c(C7252d0.m30323b(otherWorker.getClass()), C7252d0.m30323b(interfaceC7633o.getClass()));
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker);

    @NotNull
    InterfaceC3920h<OutputT> run();
}
