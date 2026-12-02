package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: gv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00028\u0000\"\u000e\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lgv/b0;", "S", BuildConfig.FLAVOR, "id", "Lkotlin/Function2;", "createNewSegment", "Lgv/c0;", "c", "(Lgv/b0;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lgv/c;", "N", "b", "(Lgv/c;)Lgv/c;", "Lkotlinx/atomicfu/AtomicInt;", BuildConfig.FLAVOR, "delta", "Lkotlin/Function1;", BuildConfig.FLAVOR, "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILkotlin/jvm/functions/Function1;)Z", "Lgv/e0;", "a", "Lgv/e0;", "CLOSED", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6019b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f23275a = new C6026e0("CLOSED");

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <N extends AbstractC6021c<N>> N m26381b(@NotNull N n10) {
        while (true) {
            Object objM26395g = n10.m26395g();
            if (objM26395g == f23275a) {
                return n10;
            }
            AbstractC6021c abstractC6021c = (AbstractC6021c) objM26395g;
            if (abstractC6021c != null) {
                n10 = (N) abstractC6021c;
            } else if (n10.m26398m()) {
                return n10;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <S extends AbstractC6020b0<S>> Object m26382c(@NotNull S s8, long j10, @NotNull Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s8.id >= j10 && !s8.mo26384k()) {
                return C6022c0.m26401a(s8);
            }
            Object objM26395g = s8.m26395g();
            if (objM26395g == f23275a) {
                return C6022c0.m26401a(f23275a);
            }
            S sInvoke = (S) ((AbstractC6021c) objM26395g);
            if (sInvoke == null) {
                sInvoke = function2.invoke(Long.valueOf(s8.id + 1), s8);
                if (s8.m26400o(sInvoke)) {
                    if (s8.mo26384k()) {
                        s8.m26399n();
                    }
                }
            }
            s8 = (Object) sInvoke;
        }
    }
}
