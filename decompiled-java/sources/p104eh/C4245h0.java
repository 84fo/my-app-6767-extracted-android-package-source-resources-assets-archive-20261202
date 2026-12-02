package p104eh;

import android.content.Context;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.p050db.RobloxDatabase;
import dj.C3861g;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p478uh.InterfaceC11697i;
import p504vh.NotificationId;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import th.C11381c;

/* JADX INFO: renamed from: eh.h0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Leh/h0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "Luh/i;", "b", "()Luh/i;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4245h0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4245h0 f17444a = new C4245h0();

    /* JADX INFO: renamed from: eh.h0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.NotificationMonitoring$checkDuplicateNotificationId$1$1", m26366f = "NotificationMonitoring.kt", m26367l = {25, 31, 33}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f17445t;

        /* JADX INFO: renamed from: u */
        public int f17446u;

        /* JADX INFO: renamed from: v */
        public int f17447v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC11697i f17448w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f17449x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC11697i interfaceC11697i, String str, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17448w = interfaceC11697i;
            this.f17449x = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f17448w, this.f17449x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
        
            if (r9 == r0) goto L25;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long j10;
            long j11;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17447v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC11697i interfaceC11697i = this.f17448w;
                String str = this.f17449x;
                this.f17445t = jCurrentTimeMillis;
                this.f17447v = 1;
                obj = interfaceC11697i.mo45335c(str, this);
                if (obj != objM24843e) {
                    j10 = jCurrentTimeMillis;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                j10 = this.f17445t;
                C13947o.m52701b(obj);
            } else if (i10 == 2) {
                j11 = this.f17445t;
                C13947o.m52701b(obj);
                int iMo7345n1 = C1336h.m7066a().mo7345n1();
                InterfaceC11697i interfaceC11697i2 = this.f17448w;
                this.f17445t = j11;
                this.f17446u = iMo7345n1;
                this.f17447v = 3;
                obj = interfaceC11697i2.mo45333a(iMo7345n1, this);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue > 0) {
                C9721q.m38948h("NotificationMonitoring", "Deleted " + iIntValue + " oldest notification ids");
            }
            return Unit.f28062a;
            if (((Boolean) obj).booleanValue()) {
                C9721q.m38948h("NotificationMonitoring", "Duplicate notification id: " + this.f17449x);
                C3861g.m19667b().m19717q("Event-Upload-Received-Duplicate-Notification-Id");
            }
            InterfaceC11697i interfaceC11697i3 = this.f17448w;
            NotificationId[] notificationIdArr = {new NotificationId(this.f17449x, j10)};
            this.f17445t = j10;
            this.f17447v = 2;
            if (interfaceC11697i3.mo45336e(notificationIdArr, this) != objM24843e) {
                j11 = j10;
                int iMo7345n2 = C1336h.m7066a().mo7345n1();
                InterfaceC11697i interfaceC11697i4 = this.f17448w;
                this.f17445t = j11;
                this.f17446u = iMo7345n2;
                this.f17447v = 3;
                obj = interfaceC11697i4.mo45333a(iMo7345n2, this);
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m20878a(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        InterfaceC11697i interfaceC11697iM20879b = f17444a.m20879b();
        if (interfaceC11697iM20879b != null) {
            C0997k.m5804d(C1025q0.m5911a(C0979g1.m5662b()), null, null, new a(interfaceC11697iM20879b, notificationId, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC11697i m20879b() {
        C11381c c11381c = C11381c.f41815a;
        Context contextM15178f = RobloxApplication.m15178f();
        Intrinsics.checkNotNullExpressionValue(contextM15178f, "getAppContext(...)");
        RobloxDatabase robloxDatabaseM44497b = c11381c.m44497b(contextM15178f);
        if (robloxDatabaseM44497b != null) {
            return robloxDatabaseM44497b.mo15453Y();
        }
        return null;
    }
}
