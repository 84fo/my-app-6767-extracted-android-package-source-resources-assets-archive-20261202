package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1013n0;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: gv.x */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f**\b\u0000\u0010\r\u001a\u0004\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u000e"}, m29992d2 = {"E", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "element", "Lgv/s0;", "undeliveredElementException", "b", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lgv/s0;)Lgv/s0;", "Lkotlin/coroutines/CoroutineContext;", "context", "a", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "OnUndeliveredElement", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6059x {
    /* JADX INFO: renamed from: a */
    public static final <E> void m26524a(@NotNull Function1<? super E, Unit> function1, E e10, @NotNull CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
        C6054s0 c6054s0M26525b = m26525b(function1, e10, null);
        if (c6054s0M26525b != null) {
            C1013n0.m5846a(coroutineContext, c6054s0M26525b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <E> C6054s0 m26525b(@NotNull Function1<? super E, Unit> function1, E e10, @Nullable C6054s0 c6054s0) throws IllegalAccessException, InvocationTargetException {
        try {
            function1.invoke(e10);
            return c6054s0;
        } catch (Throwable th2) {
            if (c6054s0 != null && c6054s0.getCause() != th2) {
                C13927a.m52660a(c6054s0, th2);
                return c6054s0;
            }
            return new C6054s0("Exception in undelivered element handler for " + e10, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C6054s0 m26526c(Function1 function1, Object obj, C6054s0 c6054s0, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            c6054s0 = null;
        }
        return m26525b(function1, obj, c6054s0);
    }
}
