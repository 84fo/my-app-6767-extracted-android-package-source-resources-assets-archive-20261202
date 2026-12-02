package p113eq;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eq.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096A¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Leq/m;", "Ldv/g0;", "Leq/l;", "<init>", "()V", "output", BuildConfig.FLAVOR, "b", "(Leq/l;)Z", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "nfc_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4460m implements InterfaceC3919g0<AbstractC4459l> {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC3909b0<AbstractC4459l> f18103c = C3923i0.m19973b(0, 1, EnumC3461a.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3909b0<AbstractC4459l> f18104a = f18103c;

    /* JADX INFO: renamed from: b */
    public final boolean m21619b(@NotNull AbstractC4459l output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return f18103c.mo19922a(output);
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super AbstractC4459l> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.f18104a.collect(interfaceC3922i, interfaceC4681b);
    }
}
