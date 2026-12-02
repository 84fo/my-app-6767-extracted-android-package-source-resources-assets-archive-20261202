package p309nh;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p536wl.InterfaceC12618c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nh.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lnh/i;", BuildConfig.FLAVOR, "Lwl/c;", "designFoundations", "Ljava/lang/Runnable;", "onTokensChanged", "<init>", "(Lwl/c;Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "b", "()V", "c", "a", "Lwl/c;", "Ljava/lang/Runnable;", "Lav/p0;", "Lav/p0;", "scope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8724i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12618c designFoundations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Runnable onTokensChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: nh.i$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "it"}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.components.ToolbarTokensObserver$start$1", m26366f = "ToolbarTokensObserver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<Unit, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33250t;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8724i.this.new a(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f33250t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C8724i.this.onTokensChanged.run();
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(unit, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C8724i(@NotNull InterfaceC12618c designFoundations, @NotNull Runnable onTokensChanged) {
        Intrinsics.checkNotNullParameter(designFoundations, "designFoundations");
        Intrinsics.checkNotNullParameter(onTokensChanged, "onTokensChanged");
        this.designFoundations = designFoundations;
        this.onTokensChanged = onTokensChanged;
    }

    /* JADX INFO: renamed from: b */
    public final void m35751b() {
        this.scope = C1025q0.m5912b();
        InterfaceC3920h interfaceC3920hM19983E = C3924j.m19983E(this.designFoundations.mo48253a(), new a(null));
        InterfaceC1021p0 interfaceC1021p0 = this.scope;
        Intrinsics.checkNotNull(interfaceC1021p0);
        C3924j.m20025z(interfaceC3920hM19983E, interfaceC1021p0);
    }

    /* JADX INFO: renamed from: c */
    public final void m35752c() {
        InterfaceC1021p0 interfaceC1021p0 = this.scope;
        if (interfaceC1021p0 != null) {
            C1025q0.m5916f(interfaceC1021p0, null, 1, null);
        }
        this.scope = null;
    }
}
