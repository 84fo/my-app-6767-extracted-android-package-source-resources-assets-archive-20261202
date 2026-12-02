package aq;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p143g.C5474a;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: aq.g0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 \u00072\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0096A¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Laq/g0;", "Ldv/g0;", "Lg/a;", "<init>", "()V", "activityResult", BuildConfig.FLAVOR, "b", "(Lg/a;)Z", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0903g0 implements InterfaceC3919g0<C5474a> {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC3909b0<C5474a> f4222c = C3923i0.m19973b(0, 1, EnumC3461a.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3909b0<C5474a> f4223a = f4222c;

    /* JADX INFO: renamed from: b */
    public final boolean m5383b(@Nullable C5474a activityResult) {
        return f4222c.mo19922a(activityResult);
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super C5474a> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.f4223a.collect(interfaceC3922i, interfaceC4681b);
    }
}
