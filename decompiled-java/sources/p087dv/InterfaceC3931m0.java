package p087dv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: dv.m0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Ldv/m0;", BuildConfig.FLAVOR, "Ldv/p0;", BuildConfig.FLAVOR, "subscriptionCount", "Ldv/h;", "Ldv/k0;", "a", "(Ldv/p0;)Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC3931m0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f16578a;

    /* JADX INFO: renamed from: dv.m0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, m29992d2 = {"Ldv/m0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ldv/m0;", "b", "Ldv/m0;", "a", "()Ldv/m0;", "Eagerly", "c", "Lazily", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f16578a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3931m0 Eagerly = new C3933n0();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3931m0 Lazily = new C3935o0();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC3931m0 m20045a() {
            return Eagerly;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC3931m0 m20046b() {
            return Lazily;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    InterfaceC3920h<EnumC3927k0> mo20044a(@NotNull InterfaceC3937p0<Integer> subscriptionCount);
}
