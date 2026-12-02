package p478uh;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p504vh.NotificationId;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: uh.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, m29992d2 = {"Luh/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lvh/b;", "notificationIds", BuildConfig.FLAVOR, "b", "([Lvh/b;Leu/b;)Ljava/lang/Object;", "e", BuildConfig.FLAVOR, "maxRowsCount", "a", "(ILeu/b;)Ljava/lang/Object;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11697i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f42866a;

    /* JADX INFO: renamed from: uh.i$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Luh/i$a;", BuildConfig.FLAVOR, "<init>", "()V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f42866a = new Companion();
    }

    /* JADX INFO: renamed from: uh.i$b */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.NotificationIdDao$safeInsertNotificationIds$2", m26366f = "NotificationIdDao.kt", m26367l = {23}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42867t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ NotificationId[] f42869v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(NotificationId[] notificationIdArr, InterfaceC4681b<? super b> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42869v = notificationIdArr;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return InterfaceC11697i.this.new b(this.f42869v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42867t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11697i interfaceC11697i = InterfaceC11697i.this;
                NotificationId[] notificationIdArr = this.f42869v;
                NotificationId[] notificationIdArr2 = (NotificationId[]) Arrays.copyOf(notificationIdArr, notificationIdArr.length);
                this.f42867t = 1;
                if (interfaceC11697i.mo45334b(notificationIdArr2, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ Object m45332d(InterfaceC11697i interfaceC11697i, NotificationId[] notificationIdArr, InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C11696h.m45330b("NotificationIdDao", interfaceC11697i.new b(notificationIdArr, null), interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    Object mo45333a(int i10, @NotNull InterfaceC4681b<? super Integer> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: b */
    Object mo45334b(@NotNull NotificationId[] notificationIdArr, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: c */
    Object mo45335c(@NotNull String str, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: e */
    default Object mo45336e(@NotNull NotificationId[] notificationIdArr, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return m45332d(this, notificationIdArr, interfaceC4681b);
    }
}
