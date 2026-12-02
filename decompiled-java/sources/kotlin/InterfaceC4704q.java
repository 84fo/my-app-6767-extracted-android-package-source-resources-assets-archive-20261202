package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import org.jetbrains.annotations.NotNull;
import p087dv.InterfaceC3920h;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: ev.q */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lev/q;", "T", "Ldv/h;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "g", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC4704q<T> extends InterfaceC3920h<T> {

    /* JADX INFO: renamed from: ev.q$a */
    @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC3920h m22279a(InterfaceC4704q interfaceC4704q, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                coroutineContext = C7242e.f28124a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                enumC3461a = EnumC3461a.SUSPEND;
            }
            return interfaceC4704q.mo19926g(coroutineContext, i10, enumC3461a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    InterfaceC3920h<T> mo19926g(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow);
}
