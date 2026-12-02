package p157gv;

import com.github.luben.zstd.BuildConfig;
import gu.AbstractC6004a;
import org.jetbrains.annotations.NotNull;
import p000a.C0000a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gv.d0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001c\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b*\f\b\u0000\u0010\u0010\"\u00020\u000f2\u00020\u000f*\f\b\u0000\u0010\u0011\"\u00020\u00052\u00020\u0005¨\u0006\u0012"}, m29992d2 = {BuildConfig.FLAVOR, "E", "exception", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/StackTraceElement;", "Ljava/lang/StackTraceElement;", "ARTIFICIAL_FRAME", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "baseContinuationImplClassName", "c", "stackTraceRecoveryClassName", "Lgu/e;", "CoroutineStackFrame", "StackTraceElement", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6024d0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final StackTraceElement f23280a = new C0000a().m0a();

    /* JADX INFO: renamed from: b */
    public static final String f23281b;

    /* JADX INFO: renamed from: c */
    public static final String f23282c;

    static {
        Object objM52691b;
        Object objM52691b2;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(AbstractC6004a.class.getCanonicalName());
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) != null) {
            objM52691b = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f23281b = (String) objM52691b;
        try {
            objM52691b2 = C13946n.m52691b(C6024d0.class.getCanonicalName());
        } catch (Throwable th3) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b2 = C13946n.m52691b(C13947o.m52700a(th3));
        }
        if (C13946n.m52694e(objM52691b2) != null) {
            objM52691b2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f23282c = (String) objM52691b2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <E extends Throwable> E m26406a(@NotNull E e10) {
        return e10;
    }
}
