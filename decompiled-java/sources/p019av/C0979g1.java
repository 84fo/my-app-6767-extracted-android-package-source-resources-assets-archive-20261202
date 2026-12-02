package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p157gv.C6055t;
import p203iv.C6679c;
import p203iv.ExecutorC6678b;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.g1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0005\u0010\b¨\u0006\u0015"}, m29992d2 = {"Lav/g1;", BuildConfig.FLAVOR, "<init>", "()V", "Lav/l0;", "b", "Lav/l0;", "a", "()Lav/l0;", "getDefault$annotations", "Default", "c", "d", "getUnconfined$annotations", "Unconfined", "Lav/n2;", "()Lav/n2;", "getMain$annotations", "Main", "getIO$annotations", "IO", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0979g1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0979g1 f4349a = new C0979g1();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC1003l0 Default = C6679c.f25664i;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC1003l0 Unconfined = C0986h3.f4361c;

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC1003l0 m5661a() {
        return Default;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC1003l0 m5662b() {
        return ExecutorC6678b.f25662d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC1015n2 m5663c() {
        return C6055t.dispatcher;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final AbstractC1003l0 m5664d() {
        return Unconfined;
    }
}
