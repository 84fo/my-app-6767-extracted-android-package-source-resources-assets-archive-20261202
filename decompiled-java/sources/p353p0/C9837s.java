package p353p0;

import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0679b0;
import androidx.p637lifecycle.InterfaceC0688e0;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p446t.InterfaceC11160a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p0.s */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lp0/s;", "I", "O", "Landroidx/lifecycle/b0;", "initialValue", "Lt/a;", "mapFunction", "<init>", "(Ljava/lang/Object;Lt/a;)V", "Landroidx/lifecycle/a0;", "liveDataSource", BuildConfig.FLAVOR, "u", "(Landroidx/lifecycle/a0;)V", "f", "()Ljava/lang/Object;", "m", "Ljava/lang/Object;", "n", "Lt/a;", "o", "Landroidx/lifecycle/a0;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C9837s<I, O> extends C0679b0<O> {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final O initialValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11160a<I, O> mapFunction;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public AbstractC0676a0<I> liveDataSource;

    public C9837s(O o10, @NotNull InterfaceC11160a<I, O> mapFunction) {
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        this.initialValue = o10;
        this.mapFunction = mapFunction;
    }

    /* JADX INFO: renamed from: v */
    public static final void m39359v(final C9837s c9837s, AbstractC0676a0 abstractC0676a0) {
        final Function1 function1 = new Function1() { // from class: p0.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9837s.m39360w(this.f37034a, obj);
            }
        };
        super.m3621p(abstractC0676a0, new InterfaceC0688e0() { // from class: p0.r
            @Override // androidx.p637lifecycle.InterfaceC0688e0
            /* JADX INFO: renamed from: a */
            public final void mo3623a(Object obj) {
                C9837s.m39361x(function1, obj);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m39360w(C9837s c9837s, Object obj) {
        c9837s.mo3601o(c9837s.mapFunction.apply(obj));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final void m39361x(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // androidx.p637lifecycle.AbstractC0676a0
    @Nullable
    /* JADX INFO: renamed from: f */
    public O mo3592f() {
        AbstractC0676a0<I> abstractC0676a0 = this.liveDataSource;
        return abstractC0676a0 == null ? this.initialValue : this.mapFunction.apply(abstractC0676a0.mo3592f());
    }

    /* JADX INFO: renamed from: u */
    public final void m39362u(@NotNull final AbstractC0676a0<I> liveDataSource) {
        Intrinsics.checkNotNullParameter(liveDataSource, "liveDataSource");
        AbstractC0676a0<I> abstractC0676a0 = this.liveDataSource;
        if (abstractC0676a0 != null) {
            Intrinsics.checkNotNull(abstractC0676a0);
            super.m3622q(abstractC0676a0);
        }
        this.liveDataSource = liveDataSource;
        C9844z.m39376e(new Runnable() { // from class: p0.p
            @Override // java.lang.Runnable
            public final void run() {
                C9837s.m39359v(this.f37032a, liveDataSource);
            }
        });
    }
}
