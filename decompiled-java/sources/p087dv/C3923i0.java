package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import kotlin.C4695h;
import org.jetbrains.annotations.NotNull;
import p157gv.C6026e0;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: dv.i0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\r\u001a\u0004\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0011\u001a\u00020\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"T", BuildConfig.FLAVOR, "replay", "extraBufferCapacity", "Lcv/a;", "onBufferOverflow", "Ldv/b0;", "a", "(IILcv/a;)Ldv/b0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "index", "f", "([Ljava/lang/Object;J)Ljava/lang/Object;", "item", BuildConfig.FLAVOR, "g", "([Ljava/lang/Object;JLjava/lang/Object;)V", "Ldv/g0;", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Ldv/h;", "e", "(Ldv/g0;Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "Lgv/e0;", "Lgv/e0;", "NO_VALUE", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3923i0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f16556a = new C6026e0("NO_VALUE");

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3909b0<T> m19972a(int i10, int i11, @NotNull EnumC3461a enumC3461a) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i11).toString());
        }
        if (i10 > 0 || i11 > 0 || enumC3461a == EnumC3461a.SUSPEND) {
            int i12 = i11 + i10;
            if (i12 < 0) {
                i12 = Integer.MAX_VALUE;
            }
            return new C3921h0(i10, i12, enumC3461a);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC3461a).toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC3909b0 m19973b(int i10, int i11, EnumC3461a enumC3461a, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            enumC3461a = EnumC3461a.SUSPEND;
        }
        return m19972a(i10, i11, enumC3461a);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m19976e(@NotNull InterfaceC3919g0<? extends T> interfaceC3919g0, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        return ((i10 == 0 || i10 == -3) && enumC3461a == EnumC3461a.SUSPEND) ? interfaceC3919g0 : new C4695h(interfaceC3919g0, coroutineContext, i10, enumC3461a);
    }

    /* JADX INFO: renamed from: f */
    public static final Object m19977f(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }

    /* JADX INFO: renamed from: g */
    public static final void m19978g(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }
}
