package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.AbstractC6020b0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.c0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003¨\u0006\u0010"}, m29992d2 = {"Lgv/c0;", "Lgv/b0;", "S", BuildConfig.FLAVOR, "value", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;)Z", "isClosed", "b", "(Ljava/lang/Object;)Lgv/b0;", "getSegment$annotations", "()V", "segment", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6022c0<S extends AbstractC6020b0<S>> {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static <S extends AbstractC6020b0<S>> Object m26401a(@Nullable Object obj) {
        return obj;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final S m26402b(Object obj) {
        if (obj == C6019b.f23275a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.m30302d(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) obj;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m26403c(Object obj) {
        return obj == C6019b.f23275a;
    }
}
