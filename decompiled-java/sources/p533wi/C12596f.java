package p533wi;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wi.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lwi/f;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "conversationId", BuildConfig.FLAVOR, "conversationGuid", "message", "Lwi/f$a;", "onFailed", BuildConfig.FLAVOR, "d", "(JLjava/lang/String;Ljava/lang/String;Lwi/f$a;)V", "c", "(JLjava/lang/String;)V", "userId", "b", "(J)V", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12596f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12596f f46030a = new C12596f();

    /* JADX INFO: renamed from: wi.f$a */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lwi/f$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "resultType", BuildConfig.FLAVOR, "isModerated", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Z)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo48209a(@NotNull String resultType, boolean isModerated);
    }

    /* JADX INFO: renamed from: wi.f$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.JobDispatcherBridge$fetchAvatarHeadshotsAsync$1", m26366f = "JobDispatcherBridge.kt", m26367l = {48}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46031t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f46032u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46032u = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f46032u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46031t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f46032u;
                this.f46031t = 1;
                if (C12597g.m48211a(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: wi.f$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.JobDispatcherBridge$fetchUserAndHeadshotAsync$1", m26366f = "JobDispatcherBridge.kt", m26367l = {RequestError.NO_DEV_KEY}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46033t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f46034u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46034u = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f46034u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46033t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f46034u;
                this.f46033t = 1;
                if (C12597g.m48213c(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: wi.f$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.JobDispatcherBridge$markAsReadAsync$1", m26366f = "JobDispatcherBridge.kt", m26367l = {34}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46035t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f46036u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f46037v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, String str, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46036u = j10;
            this.f46037v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f46036u, this.f46037v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46035t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f46036u;
                String str = this.f46037v;
                this.f46035t = 1;
                if (C12594d.m48202a(j10, str, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: wi.f$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.job.JobDispatcherBridge$sendChatMessageAsync$1", m26366f = "JobDispatcherBridge.kt", m26367l = {20}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46038t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f46039u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f46040v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f46041w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ a f46042x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, String str, String str2, a aVar, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f46039u = j10;
            this.f46040v = str;
            this.f46041w = str2;
            this.f46042x = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f46039u, this.f46040v, this.f46041w, this.f46042x, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM48203b;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46038t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f46039u;
                String str = this.f46040v;
                String str2 = this.f46041w;
                this.f46038t = 1;
                objM48203b = C12594d.m48203b(j10, str, str2, this);
                if (objM48203b == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objM48203b = ((C13946n) obj).getValue();
            }
            a aVar = this.f46042x;
            Throwable thM52694e = C13946n.m52694e(objM48203b);
            if (thM52694e != null && (thM52694e instanceof C12595e) && aVar != null) {
                C12595e c12595e = (C12595e) thM52694e;
                aVar.mo48209a(c12595e.getResultType(), Intrinsics.m30301c("moderated", c12595e.getResultType()));
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m48205a(long userId) {
        C12593c.f46009a.m48201f(new b(userId, null));
    }

    /* JADX INFO: renamed from: b */
    public static final void m48206b(long userId) {
        C12593c.f46009a.m48201f(new c(userId, null));
    }

    /* JADX INFO: renamed from: c */
    public static final void m48207c(long conversationId, @Nullable String conversationGuid) {
        C12593c.f46009a.m48201f(new d(conversationId, conversationGuid, null));
    }

    /* JADX INFO: renamed from: d */
    public static final void m48208d(long conversationId, @Nullable String conversationGuid, @NotNull String message, @Nullable a onFailed) {
        Intrinsics.checkNotNullParameter(message, "message");
        C12593c.f46009a.m48200c(conversationGuid == null ? String.valueOf(conversationId) : conversationGuid, new e(conversationId, conversationGuid, message, onFailed, null));
    }
}
