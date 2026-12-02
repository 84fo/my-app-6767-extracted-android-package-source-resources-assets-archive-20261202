package p311nk;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: nk.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lnk/e;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "(Leu/b;)Ljava/lang/Object;", "userId", BuildConfig.FLAVOR, "c", "(J)V", BuildConfig.FLAVOR, "b", "()Z", "Ldv/c0;", "Ldv/c0;", "userIdStateFlow", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8772e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8772e f33481a = new C8772e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3911c0<Long> userIdStateFlow = C3941r0.m20075a(-1L);

    /* JADX INFO: renamed from: nk.e$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.user.UserInfoStore$awaitSignedInUserId$2", m26366f = "UserInfoStore.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<Long, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33483t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ long f33484u;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f33484u = ((Number) obj).longValue();
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return m36104m(l10.longValue(), interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            long j10 = this.f33484u;
            C5447c.m24843e();
            if (this.f33483t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C6005b.m26361a(j10 != -1);
        }

        /* JADX INFO: renamed from: m */
        public final Object m36104m(long j10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((a) create(Long.valueOf(j10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m36101a(@NotNull InterfaceC4681b<? super Long> interfaceC4681b) {
        return C3924j.m20020u(userIdStateFlow, new a(null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m36102b() {
        return userIdStateFlow.getValue().longValue() != -1;
    }

    /* JADX INFO: renamed from: c */
    public final void m36103c(long userId) {
        userIdStateFlow.setValue(Long.valueOf(userId));
    }
}
