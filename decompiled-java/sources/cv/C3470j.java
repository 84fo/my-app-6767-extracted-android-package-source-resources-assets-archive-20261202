package cv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: cv.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"E", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onUndeliveredElement", "Lcv/g;", "a", "(ILcv/a;Lkotlin/jvm/functions/Function1;)Lcv/g;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3470j {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <E> InterfaceC3467g<E> m18499a(int i10, @NotNull EnumC3461a enumC3461a, @Nullable Function1<? super E, Unit> function1) {
        if (i10 == -2) {
            return enumC3461a == EnumC3461a.SUSPEND ? new C3465e(InterfaceC3467g.INSTANCE.m18496a(), function1) : new C3479s(1, enumC3461a, function1);
        }
        if (i10 == -1) {
            if (enumC3461a == EnumC3461a.SUSPEND) {
                return new C3479s(1, EnumC3461a.DROP_OLDEST, function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return enumC3461a == EnumC3461a.SUSPEND ? new C3465e(0, function1) : new C3479s(1, enumC3461a, function1);
        }
        if (i10 != Integer.MAX_VALUE) {
            return enumC3461a == EnumC3461a.SUSPEND ? new C3465e(i10, function1) : new C3479s(i10, enumC3461a, function1);
        }
        return new C3465e(Integer.MAX_VALUE, function1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC3467g m18500b(int i10, EnumC3461a enumC3461a, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            enumC3461a = EnumC3461a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return m18499a(i10, enumC3461a, function1);
    }
}
