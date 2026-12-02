package com.roblox.client.pushnotification.notificationreceivers;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.Toast;
import bh.C1288m0;
import bh.C1294o0;
import bh.C1303r0;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver;
import com.roblox.platform.http.interfaces.FriendsInterface;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p235k2.C6956k;
import p261l2.C7418b;
import p340ok.C9721q;
import p341ol.C9736b;
import p445sw.C11149p;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p505vj.AbstractC12111a;
import p505vj.C12117g;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\f*\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010 \u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m29992d2 = {"Lcom/roblox/client/pushnotification/notificationreceivers/FriendRequestReceivedNotificationReceiver;", "Lvj/a;", "Lav/l0;", "ioDispatcher", "mainDispatcher", "Lkotlin/Function0;", "Lcom/roblox/platform/http/interfaces/FriendsInterface;", "friendsInterfaceProvider", "<init>", "(Lav/l0;Lav/l0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "bundle", "k", "(Landroid/content/Intent;Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", "u", "(Landroid/content/Intent;Landroid/content/Context;Leu/b;)Ljava/lang/Object;", "v", "Lkotlin/time/a;", "delayDuration", "z", "(Landroid/content/Context;J)V", BuildConfig.FLAVOR, "userErrorLabelResId", BuildConfig.FLAVOR, "reportingContext", "actionTaken", "w", "(Landroid/content/Context;Landroid/content/Intent;ILjava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "b", "Lav/l0;", "c", "Lkotlin/jvm/functions/Function0;", "Lav/p0;", "d", "Lav/p0;", "broadcastScope", "t", "()Lcom/roblox/platform/http/interfaces/FriendsInterface;", "friendsInterface", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class FriendRequestReceivedNotificationReceiver extends AbstractC12111a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 mainDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<FriendsInterface> friendsInterfaceProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 broadcastScope;

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {87, MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE, 110, 120}, m26368m = "markFriendRequestAsAccepted", m26369v = 1)
    public static final class C3007a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12019A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f12020B;

        /* JADX INFO: renamed from: D */
        public int f12022D;

        /* JADX INFO: renamed from: t */
        public Object f12023t;

        /* JADX INFO: renamed from: u */
        public Object f12024u;

        /* JADX INFO: renamed from: v */
        public Object f12025v;

        /* JADX INFO: renamed from: w */
        public Object f12026w;

        /* JADX INFO: renamed from: x */
        public Object f12027x;

        /* JADX INFO: renamed from: y */
        public long f12028y;

        /* JADX INFO: renamed from: z */
        public int f12029z;

        public C3007a(InterfaceC4681b<? super C3007a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12020B = obj;
            this.f12022D |= Integer.MIN_VALUE;
            return FriendRequestReceivedNotificationReceiver.this.m15802u(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$markFriendRequestAsAccepted$5$1", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3008b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12030t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f12032v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Intent f12033w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3008b(Context context, Intent intent, InterfaceC4681b<? super C3008b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12032v = context;
            this.f12033w = intent;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return FriendRequestReceivedNotificationReceiver.this.new C3008b(this.f12032v, this.f12033w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3008b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12030t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            FriendRequestReceivedNotificationReceiver.this.m46713g(this.f12032v, this.f12033w);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {131, 147, 160}, m26368m = "markFriendRequestAsIgnored", m26369v = 1)
    public static final class C3009c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12034A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f12035B;

        /* JADX INFO: renamed from: D */
        public int f12037D;

        /* JADX INFO: renamed from: t */
        public Object f12038t;

        /* JADX INFO: renamed from: u */
        public Object f12039u;

        /* JADX INFO: renamed from: v */
        public Object f12040v;

        /* JADX INFO: renamed from: w */
        public Object f12041w;

        /* JADX INFO: renamed from: x */
        public Object f12042x;

        /* JADX INFO: renamed from: y */
        public long f12043y;

        /* JADX INFO: renamed from: z */
        public int f12044z;

        public C3009c(InterfaceC4681b<? super C3009c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12035B = obj;
            this.f12037D |= Integer.MIN_VALUE;
            return FriendRequestReceivedNotificationReceiver.this.m15803v(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {210}, m26368m = "notifyAndReportError", m26369v = 1)
    public static final class C3010d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12045A;

        /* JADX INFO: renamed from: t */
        public Object f12046t;

        /* JADX INFO: renamed from: u */
        public Object f12047u;

        /* JADX INFO: renamed from: v */
        public Object f12048v;

        /* JADX INFO: renamed from: w */
        public Object f12049w;

        /* JADX INFO: renamed from: x */
        public int f12050x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f12051y;

        public C3010d(InterfaceC4681b<? super C3010d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12051y = obj;
            this.f12045A |= Integer.MIN_VALUE;
            return FriendRequestReceivedNotificationReceiver.this.m15804w(null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$notifyAndReportError$2", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3011e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12053t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f12054u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f12055v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3011e(Context context, int i10, InterfaceC4681b<? super C3011e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12054u = context;
            this.f12055v = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3011e(this.f12054u, this.f12055v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3011e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12053t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Toast.makeText(this.f12054u, this.f12055v, 0).show();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$onReceive$1", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {57, 58}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3012f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12056t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Intent f12058v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f12059w;

        /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$f$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$onReceive$1$1", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f12060t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ FriendRequestReceivedNotificationReceiver f12061u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Context f12062v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ Intent f12063w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver, Context context, Intent intent, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f12061u = friendRequestReceivedNotificationReceiver;
                this.f12062v = context;
                this.f12063w = intent;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f12061u, this.f12062v, this.f12063w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f12060t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f12061u.m46713g(this.f12062v, this.f12063w);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3012f(Intent intent, Context context, InterfaceC4681b<? super C3012f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12058v = intent;
            this.f12059w = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return FriendRequestReceivedNotificationReceiver.this.new C3012f(this.f12058v, this.f12059w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3012f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        
            if (p019av.C0987i.m5707g(r8, r1, r7) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12056t;
            if (i10 != 0) {
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver = FriendRequestReceivedNotificationReceiver.this;
            Intent intent = this.f12058v;
            Context context = this.f12059w;
            this.f12056t = 1;
            if (friendRequestReceivedNotificationReceiver.m15802u(intent, context, this) != objM24843e) {
            }
            return objM24843e;
            AbstractC1003l0 abstractC1003l0 = FriendRequestReceivedNotificationReceiver.this.mainDispatcher;
            a aVar = new a(FriendRequestReceivedNotificationReceiver.this, this.f12059w, this.f12058v, null);
            this.f12056t = 2;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver$onReceive$3", m26366f = "FriendRequestReceivedNotificationReceiver.kt", m26367l = {74}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3013g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12064t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Intent f12066v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f12067w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3013g(Intent intent, Context context, InterfaceC4681b<? super C3013g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12066v = intent;
            this.f12067w = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return FriendRequestReceivedNotificationReceiver.this.new C3013g(this.f12066v, this.f12067w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3013g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12064t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver = FriendRequestReceivedNotificationReceiver.this;
                Intent intent = this.f12066v;
                Context context = this.f12067w;
                this.f12064t = 1;
                if (friendRequestReceivedNotificationReceiver.m15803v(intent, context, this) == objM24843e) {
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

    public FriendRequestReceivedNotificationReceiver() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m15790A(FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver, Context context, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = C12117g.f44212a;
        }
        friendRequestReceivedNotificationReceiver.m15805z(context, j10);
    }

    /* JADX INFO: renamed from: o */
    public static final FriendsInterface m15794o() {
        return C1672g.m9085d().mo9075b();
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m15799x(BroadcastReceiver.PendingResult pendingResult, Throwable th2) {
        pendingResult.finish();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m15800y(BroadcastReceiver.PendingResult pendingResult, Throwable th2) {
        pendingResult.finish();
        return Unit.f28062a;
    }

    @Override // p505vj.AbstractC12111a
    @NotNull
    /* JADX INFO: renamed from: k */
    public Intent mo15784k(@NotNull Intent intent, @NotNull Context context, @NotNull Intent bundle) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", "FriendRequestReceived");
        intent.putExtra("EXTRA_NOTIFICATION_USER_ID", bundle.getLongExtra("EXTRA_NOTIFICATION_USER_ID", -1L));
        return intent;
    }

    @Override // p505vj.AbstractC12111a, bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -918752603) {
                if (action.equals("friend_request_received_ignored")) {
                    m46714h("FriendRequestReceived", context, intent, "Decline");
                    final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                    C0997k.m5804d(this.broadcastScope, null, null, new C3013g(intent, context, null), 3, null).mo5619o(new Function1() { // from class: vj.e
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FriendRequestReceivedNotificationReceiver.m15800y(pendingResultGoAsync, (Throwable) obj);
                        }
                    });
                    return;
                }
                return;
            }
            if (iHashCode == 946611252 && action.equals("friend_request_received_accepted")) {
                C9721q.m38949i("rbx.push", "FRRNR.onReceive() INTENT_ACTION_RECEIVED_FRIEND_REQUEST_ACCEPTED");
                m46714h("FriendRequestReceived", context, intent, "Accept");
                m46708a(context, 0);
                final BroadcastReceiver.PendingResult pendingResultGoAsync2 = goAsync();
                C0997k.m5804d(this.broadcastScope, null, null, new C3012f(intent, context, null), 3, null).mo5619o(new Function1() { // from class: vj.d
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FriendRequestReceivedNotificationReceiver.m15799x(pendingResultGoAsync2, (Throwable) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final FriendsInterface m15801t() {
        return this.friendsInterfaceProvider.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01b7, code lost:
    
        if (p019av.C0987i.m5707g(r4, r5, r7) == r8) goto L66;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15802u(Intent intent, Context context, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3007a c3007a;
        long longExtra;
        Context context2;
        Object objM52691b;
        Intent intent2;
        Context context3;
        Context context4;
        Intent intent3;
        long j10;
        String str;
        Context context5;
        Intent intent4;
        long j11;
        FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver = this;
        Intent intent5 = intent;
        if (interfaceC4681b instanceof C3007a) {
            c3007a = (C3007a) interfaceC4681b;
            int i10 = c3007a.f12022D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3007a.f12022D = i10 - Integer.MIN_VALUE;
            } else {
                c3007a = friendRequestReceivedNotificationReceiver.new C3007a(interfaceC4681b);
            }
        } else {
            c3007a = friendRequestReceivedNotificationReceiver.new C3007a(interfaceC4681b);
        }
        C3007a c3007a2 = c3007a;
        Object objM43868c = c3007a2.f12020B;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3007a2.f12022D;
        if (i11 == 0) {
            C13947o.m52701b(objM43868c);
            longExtra = intent5.getLongExtra("EXTRA_NOTIFICATION_USER_ID", -1L);
            if (longExtra != -1) {
                return Unit.f28062a;
            }
            InterfaceC11137d<AbstractC8403i0> interfaceC11137dAcceptFriendRequest = friendRequestReceivedNotificationReceiver.m15801t().acceptFriendRequest(longExtra);
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                Intrinsics.checkNotNull(interfaceC11137dAcceptFriendRequest);
                c3007a2.f12023t = intent5;
                context2 = context;
                try {
                    c3007a2.f12024u = context2;
                    c3007a2.f12025v = C6015l.m26378a(interfaceC11137dAcceptFriendRequest);
                    c3007a2.f12028y = longExtra;
                    c3007a2.f12029z = 0;
                    c3007a2.f12022D = 1;
                    objM43868c = C11149p.m43868c(interfaceC11137dAcceptFriendRequest, c3007a2);
                    if (objM43868c != objM24843e) {
                        objM52691b = C13946n.m52691b((C11157x) objM43868c);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                }
            } catch (Throwable th3) {
                th = th3;
                context2 = context;
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
            }
            return objM24843e;
        }
        if (i11 == 1) {
            long j12 = c3007a2.f12028y;
            Context context6 = (Context) c3007a2.f12024u;
            Intent intent6 = (Intent) c3007a2.f12023t;
            try {
                C13947o.m52701b(objM43868c);
                longExtra = j12;
                context2 = context6;
                intent5 = intent6;
                objM52691b = C13946n.m52691b((C11157x) objM43868c);
            } catch (Throwable th4) {
                th = th4;
                longExtra = j12;
                context2 = context6;
                intent5 = intent6;
                C13946n.Companion companion4 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
            }
        } else if (i11 == 2) {
            j11 = c3007a2.f12028y;
            context5 = (Context) c3007a2.f12024u;
            intent4 = (Intent) c3007a2.f12023t;
            C13947o.m52701b(objM43868c);
            longExtra = j11;
            context3 = context5;
            intent2 = intent4;
            friendRequestReceivedNotificationReceiver = this;
            Unit unit = Unit.f28062a;
            AbstractC1003l0 abstractC1003l0 = friendRequestReceivedNotificationReceiver.mainDispatcher;
            C3008b c3008b = friendRequestReceivedNotificationReceiver.new C3008b(context3, intent2, null);
            c3007a2.f12023t = C6015l.m26378a(intent2);
            c3007a2.f12024u = C6015l.m26378a(context3);
            c3007a2.f12025v = unit;
            c3007a2.f12026w = C6015l.m26378a(unit);
            c3007a2.f12027x = null;
            c3007a2.f12028y = longExtra;
            c3007a2.f12029z = 0;
            c3007a2.f12022D = 4;
        } else if (i11 == 3) {
            j10 = c3007a2.f12028y;
            context4 = (Context) c3007a2.f12024u;
            intent3 = (Intent) c3007a2.f12023t;
            C13947o.m52701b(objM43868c);
            longExtra = j10;
            context3 = context4;
            intent2 = intent3;
            Unit unit2 = Unit.f28062a;
            AbstractC1003l0 abstractC1003l1 = friendRequestReceivedNotificationReceiver.mainDispatcher;
            C3008b c3008b2 = friendRequestReceivedNotificationReceiver.new C3008b(context3, intent2, null);
            c3007a2.f12023t = C6015l.m26378a(intent2);
            c3007a2.f12024u = C6015l.m26378a(context3);
            c3007a2.f12025v = unit2;
            c3007a2.f12026w = C6015l.m26378a(unit2);
            c3007a2.f12027x = null;
            c3007a2.f12028y = longExtra;
            c3007a2.f12029z = 0;
            c3007a2.f12022D = 4;
        } else {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM43868c);
        }
        return Unit.f28062a;
        Context context7 = context2;
        intent2 = intent5;
        context3 = context7;
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e == null) {
            C11157x c11157x = (C11157x) objM52691b;
            C9736b c9736b = new C9736b(c11157x);
            if (c9736b.m39034b()) {
                friendRequestReceivedNotificationReceiver = this;
                Unit unit3 = Unit.f28062a;
                AbstractC1003l0 abstractC1003l2 = friendRequestReceivedNotificationReceiver.mainDispatcher;
                C3008b c3008b3 = friendRequestReceivedNotificationReceiver.new C3008b(context3, intent2, null);
                c3007a2.f12023t = C6015l.m26378a(intent2);
                c3007a2.f12024u = C6015l.m26378a(context3);
                c3007a2.f12025v = unit3;
                c3007a2.f12026w = C6015l.m26378a(unit3);
                c3007a2.f12027x = null;
                c3007a2.f12028y = longExtra;
                c3007a2.f12029z = 0;
                c3007a2.f12022D = 4;
            } else {
                int i12 = c9736b.f36551a;
                int i13 = i12 == 401 ? C1303r0.f5458h : C1303r0.f5451e1;
                if (i12 == 401) {
                    str = "unauthenticated";
                } else {
                    str = "code_" + i12 + "error_" + c9736b.m39033a();
                }
                c3007a2.f12023t = intent2;
                c3007a2.f12024u = context3;
                c3007a2.f12025v = C6015l.m26378a(c11157x);
                c3007a2.f12026w = C6015l.m26378a(c9736b);
                c3007a2.f12027x = C6015l.m26378a(str);
                c3007a2.f12028y = longExtra;
                c3007a2.f12029z = 0;
                c3007a2.f12019A = i13;
                c3007a2.f12022D = 2;
                if (friendRequestReceivedNotificationReceiver.m15804w(context3, intent2, i13, str, "Accept", c3007a2) != objM24843e) {
                    context5 = context3;
                    intent4 = intent2;
                    j11 = longExtra;
                    longExtra = j11;
                    context3 = context5;
                    intent2 = intent4;
                    friendRequestReceivedNotificationReceiver = this;
                    Unit unit4 = Unit.f28062a;
                    AbstractC1003l0 abstractC1003l3 = friendRequestReceivedNotificationReceiver.mainDispatcher;
                    C3008b c3008b4 = friendRequestReceivedNotificationReceiver.new C3008b(context3, intent2, null);
                    c3007a2.f12023t = C6015l.m26378a(intent2);
                    c3007a2.f12024u = C6015l.m26378a(context3);
                    c3007a2.f12025v = unit4;
                    c3007a2.f12026w = C6015l.m26378a(unit4);
                    c3007a2.f12027x = null;
                    c3007a2.f12028y = longExtra;
                    c3007a2.f12029z = 0;
                    c3007a2.f12022D = 4;
                }
            }
        } else {
            int i14 = C1303r0.f5451e1;
            c3007a2.f12023t = intent2;
            c3007a2.f12024u = context3;
            c3007a2.f12025v = C6015l.m26378a(thM52694e);
            c3007a2.f12028y = longExtra;
            c3007a2.f12029z = 0;
            c3007a2.f12022D = 3;
            friendRequestReceivedNotificationReceiver = this;
            if (friendRequestReceivedNotificationReceiver.m15804w(context3, intent2, i14, "client_failure", "Accept", c3007a2) != objM24843e) {
                context4 = context3;
                intent3 = intent2;
                j10 = longExtra;
                longExtra = j10;
                context3 = context4;
                intent2 = intent3;
                Unit unit5 = Unit.f28062a;
                AbstractC1003l0 abstractC1003l4 = friendRequestReceivedNotificationReceiver.mainDispatcher;
                C3008b c3008b5 = friendRequestReceivedNotificationReceiver.new C3008b(context3, intent2, null);
                c3007a2.f12023t = C6015l.m26378a(intent2);
                c3007a2.f12024u = C6015l.m26378a(context3);
                c3007a2.f12025v = unit5;
                c3007a2.f12026w = C6015l.m26378a(unit5);
                c3007a2.f12027x = null;
                c3007a2.f12028y = longExtra;
                c3007a2.f12029z = 0;
                c3007a2.f12022D = 4;
            }
        }
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0149, code lost:
    
        if (r1.m15804w(r2, r3, r9, r5, "Decline", r7) == r8) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x016f, code lost:
    
        if (r1.m15804w(r2, r3, r4, "client_failure", "Decline", r7) == r8) goto L53;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15803v(Intent intent, Context context, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3009c c3009c;
        long longExtra;
        Throwable th2;
        Object objM52691b;
        Context context2;
        String str;
        FriendRequestReceivedNotificationReceiver friendRequestReceivedNotificationReceiver = this;
        Intent intent2 = intent;
        Context context3 = context;
        if (interfaceC4681b instanceof C3009c) {
            c3009c = (C3009c) interfaceC4681b;
            int i10 = c3009c.f12037D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3009c.f12037D = i10 - Integer.MIN_VALUE;
            } else {
                c3009c = friendRequestReceivedNotificationReceiver.new C3009c(interfaceC4681b);
            }
        } else {
            c3009c = friendRequestReceivedNotificationReceiver.new C3009c(interfaceC4681b);
        }
        C3009c c3009c2 = c3009c;
        Object objM43868c = c3009c2.f12035B;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3009c2.f12037D;
        if (i11 == 0) {
            C13947o.m52701b(objM43868c);
            longExtra = intent2.getLongExtra("EXTRA_NOTIFICATION_USER_ID", -1L);
            if (longExtra != -1) {
                InterfaceC11137d<AbstractC8403i0> interfaceC11137dDeclineFriendRequest = friendRequestReceivedNotificationReceiver.m15801t().declineFriendRequest(longExtra);
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    Intrinsics.checkNotNull(interfaceC11137dDeclineFriendRequest);
                    c3009c2.f12038t = intent2;
                    c3009c2.f12039u = context3;
                    c3009c2.f12040v = C6015l.m26378a(interfaceC11137dDeclineFriendRequest);
                    c3009c2.f12043y = longExtra;
                    c3009c2.f12044z = 0;
                    c3009c2.f12037D = 1;
                    objM43868c = C11149p.m43868c(interfaceC11137dDeclineFriendRequest, c3009c2);
                    if (objM43868c == objM24843e) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                }
                return objM24843e;
            }
            friendRequestReceivedNotificationReceiver.m46708a(context3, 0);
            return Unit.f28062a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context2 = (Context) c3009c2.f12039u;
                C13947o.m52701b(objM43868c);
                friendRequestReceivedNotificationReceiver.m46708a(context2, 0);
                return Unit.f28062a;
            }
            context2 = (Context) c3009c2.f12039u;
            C13947o.m52701b(objM43868c);
            friendRequestReceivedNotificationReceiver.m46708a(context2, 0);
            return Unit.f28062a;
        }
        long j10 = c3009c2.f12043y;
        Context context4 = (Context) c3009c2.f12039u;
        Intent intent3 = (Intent) c3009c2.f12038t;
        try {
            C13947o.m52701b(objM43868c);
            longExtra = j10;
            context3 = context4;
            intent2 = intent3;
        } catch (Throwable th4) {
            th2 = th4;
            longExtra = j10;
            context3 = context4;
            intent2 = intent3;
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        objM52691b = C13946n.m52691b((C11157x) objM43868c);
        Context context5 = context3;
        Intent intent4 = intent2;
        context2 = context5;
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e == null) {
            C11157x c11157x = (C11157x) objM52691b;
            C9736b c9736b = new C9736b(c11157x);
            if (c9736b.m39034b()) {
                m15790A(friendRequestReceivedNotificationReceiver, context2, 0L, 2, null);
            } else {
                int i12 = c9736b.f36551a;
                int i13 = i12 == 401 ? C1303r0.f5458h : C1303r0.f5451e1;
                if (i12 == 401) {
                    str = "unauthenticated";
                } else {
                    str = "code_" + i12 + "error_" + c9736b.m39033a();
                }
                String str2 = str;
                c3009c2.f12038t = C6015l.m26378a(intent4);
                c3009c2.f12039u = context2;
                c3009c2.f12040v = C6015l.m26378a(c11157x);
                c3009c2.f12041w = C6015l.m26378a(c9736b);
                c3009c2.f12042x = C6015l.m26378a(str2);
                c3009c2.f12043y = longExtra;
                c3009c2.f12044z = 0;
                c3009c2.f12034A = i13;
                c3009c2.f12037D = 2;
                friendRequestReceivedNotificationReceiver = this;
            }
            return Unit.f28062a;
        }
        int i14 = C1303r0.f5451e1;
        c3009c2.f12038t = C6015l.m26378a(intent4);
        c3009c2.f12039u = context2;
        c3009c2.f12040v = C6015l.m26378a(thM52694e);
        c3009c2.f12043y = longExtra;
        c3009c2.f12044z = 0;
        c3009c2.f12037D = 3;
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: w */
    public final Object m15804w(Context context, Intent intent, int i10, String str, String str2, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3010d c3010d;
        Context context2;
        Intent intent2;
        String str3;
        String str4;
        if (interfaceC4681b instanceof C3010d) {
            c3010d = (C3010d) interfaceC4681b;
            int i11 = c3010d.f12045A;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3010d.f12045A = i11 - Integer.MIN_VALUE;
            } else {
                c3010d = new C3010d(interfaceC4681b);
            }
        } else {
            c3010d = new C3010d(interfaceC4681b);
        }
        Object obj = c3010d.f12051y;
        Object objM24843e = C5447c.m24843e();
        int i12 = c3010d.f12045A;
        if (i12 == 0) {
            C13947o.m52701b(obj);
            AbstractC1003l0 abstractC1003l0 = this.mainDispatcher;
            C3011e c3011e = new C3011e(context, i10, null);
            c3010d.f12046t = context;
            c3010d.f12047u = intent;
            c3010d.f12048v = str;
            c3010d.f12049w = str2;
            c3010d.f12050x = i10;
            c3010d.f12045A = 1;
            if (C0987i.m5707g(abstractC1003l0, c3011e, c3010d) == objM24843e) {
                return objM24843e;
            }
            context2 = context;
            intent2 = intent;
            str3 = str;
            str4 = str2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) c3010d.f12049w;
            String str6 = (String) c3010d.f12048v;
            Intent intent3 = (Intent) c3010d.f12047u;
            Context context3 = (Context) c3010d.f12046t;
            C13947o.m52701b(obj);
            str4 = str5;
            str3 = str6;
            context2 = context3;
            intent2 = intent3;
        }
        m46711d(str3, context2, intent2, true, "FriendRequestReceived", "base2", str4);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public final void m15805z(Context context, long delayDuration) {
        C6956k.f fVarM29202g = new C6956k.f(context, "channel_general").m29189C(C1288m0.f5213c).m29206k(new RemoteViews(context.getPackageName(), C1294o0.f5341o)).m29193G(C7321a.m30676w(delayDuration)).m29202g(true);
        Intrinsics.checkNotNullExpressionValue(fVarM29202g, "setAutoCancel(...)");
        NotificationManager notificationManager = (NotificationManager) C7418b.m30991k(context, NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.notify(0, fVarM29202g.m29200d());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FriendRequestReceivedNotificationReceiver(@NotNull AbstractC1003l0 ioDispatcher, @NotNull AbstractC1003l0 mainDispatcher, @NotNull Function0<? extends FriendsInterface> friendsInterfaceProvider) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(friendsInterfaceProvider, "friendsInterfaceProvider");
        this.mainDispatcher = mainDispatcher;
        this.friendsInterfaceProvider = friendsInterfaceProvider;
        this.broadcastScope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(ioDispatcher));
    }

    public /* synthetic */ FriendRequestReceivedNotificationReceiver(AbstractC1003l0 abstractC1003l0, AbstractC1003l0 abstractC1003l1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C0979g1.m5662b() : abstractC1003l0, (i10 & 2) != 0 ? C0979g1.m5663c() : abstractC1003l1, (i10 & 4) != 0 ? new Function0() { // from class: vj.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FriendRequestReceivedNotificationReceiver.m15794o();
            }
        } : function0);
    }
}
