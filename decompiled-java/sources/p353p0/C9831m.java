package p353p0;

import androidx.p637lifecycle.AbstractC0676a0;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p446t.InterfaceC11160a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p0.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lp0/m;", BuildConfig.FLAVOR, "<init>", "()V", "I", "O", "Landroidx/lifecycle/a0;", Payload.SOURCE, "Lt/a;", "mapFunction", "a", "(Landroidx/lifecycle/a0;Lt/a;)Landroidx/lifecycle/a0;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C9831m {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9831m f37028a = new C9831m();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <I, O> AbstractC0676a0<O> m39352a(@NotNull AbstractC0676a0<I> source, @NotNull InterfaceC11160a<I, O> mapFunction) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        C9837s c9837s = new C9837s(mapFunction.apply(source.mo3592f()), mapFunction);
        c9837s.m39362u(source);
        return c9837s;
    }
}
