package com.roblox.client.pushnotification.notificationreceivers;

import android.content.Context;
import android.content.Intent;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p422rj.C10743c;
import p422rj.C10749i;
import p422rj.C10761u;
import p505vj.AbstractC12111a;
import p533wi.C12593c;
import p533wi.C12594d;
import p533wi.C12595e;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\r\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u000fJ#\u0010\u0013\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010\u001d\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b \u0010!JG\u0010#\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010*\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Lcom/roblox/client/pushnotification/notificationreceivers/ChatMessageNotificationReceiver;", "Lvj/a;", "Lkotlin/Function0;", "Lrj/u;", "pushNotificationStoreProvider", "Lrj/i;", "newNotificationHandlerProvider", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "j", "i", "bundle", "k", "(Landroid/content/Intent;Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", BuildConfig.FLAVOR, "conversationGuid", BuildConfig.FLAVOR, "conversationId", BuildConfig.FLAVOR, "replyMessage", "categoryName", "conversationTitle", "s", "(Ljava/lang/String;JLjava/lang/CharSequence;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "messageId", "r", "(JLjava/lang/String;Ljava/lang/String;)V", "message", "t", "(Ljava/lang/String;JLjava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "b", "Lkotlin/jvm/functions/Function0;", "c", "q", "()Lrj/u;", "pushNotificationStore", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ChatMessageNotificationReceiver extends AbstractC12111a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<C10761u> pushNotificationStoreProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<C10749i> newNotificationHandlerProvider;

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver$markChatNotificationAsRead$1", m26366f = "ChatMessageNotificationReceiver.kt", m26367l = {93}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3005a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12005t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f12006u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f12007v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3005a(long j10, String str, InterfaceC4681b<? super C3005a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12006u = j10;
            this.f12007v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3005a(this.f12006u, this.f12007v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3005a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12005t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f12006u;
                String str = this.f12007v;
                this.f12005t = 1;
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

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver$b */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver$sendMessageCoroutine$1", m26366f = "ChatMessageNotificationReceiver.kt", m26367l = {107}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3006b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ String f12008A;

        /* JADX INFO: renamed from: t */
        public int f12009t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f12010u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f12011v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f12012w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ ChatMessageNotificationReceiver f12013x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Context f12014y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ String f12015z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3006b(long j10, String str, String str2, ChatMessageNotificationReceiver chatMessageNotificationReceiver, Context context, String str3, String str4, InterfaceC4681b<? super C3006b> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f12010u = j10;
            this.f12011v = str;
            this.f12012w = str2;
            this.f12013x = chatMessageNotificationReceiver;
            this.f12014y = context;
            this.f12015z = str3;
            this.f12008A = str4;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new C3006b(this.f12010u, this.f12011v, this.f12012w, this.f12013x, this.f12014y, this.f12015z, this.f12008A, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM48203b;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12009t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f12010u;
                String str = this.f12011v;
                String str2 = this.f12012w;
                this.f12009t = 1;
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
            ChatMessageNotificationReceiver chatMessageNotificationReceiver = this.f12013x;
            Context context = this.f12014y;
            String str3 = this.f12015z;
            String strValueOf = this.f12011v;
            long j11 = this.f12010u;
            String str4 = this.f12008A;
            Throwable thM52694e = C13946n.m52694e(objM48203b);
            if (thM52694e != null && (thM52694e instanceof C12595e)) {
                boolean zM30301c = Intrinsics.m30301c("moderated", ((C12595e) thM52694e).getResultType());
                C10749i c10749i = (C10749i) chatMessageNotificationReceiver.newNotificationHandlerProvider.invoke();
                if (strValueOf == null) {
                    strValueOf = String.valueOf(j11);
                }
                c10749i.m42290f(context, str3, strValueOf, str4, zM30301c);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3006b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatMessageNotificationReceiver() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: n */
    public static final C10761u m15779n() {
        return C10761u.m42345c();
    }

    /* JADX INFO: renamed from: o */
    public static final C10749i m15780o() {
        return new C10749i();
    }

    @Override // p505vj.AbstractC12111a
    /* JADX INFO: renamed from: i */
    public void mo15782i(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        m15785q().m42353i(intent.getStringExtra("EXTRA_CATEGORY"));
        m46713g(context, intent);
        AbstractC12111a.m46707e(this, "clicked", context, intent, true, "ChatNewMessage", null, null, 96, null);
    }

    @Override // p505vj.AbstractC12111a
    /* JADX INFO: renamed from: j */
    public void mo15783j(@Nullable Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        m15785q().m42353i(intent.getStringExtra("EXTRA_CATEGORY"));
        AbstractC12111a.m46707e(this, "dismissed", context, intent, false, "ChatNewMessage", null, null, 96, null);
    }

    @Override // p505vj.AbstractC12111a
    @NotNull
    /* JADX INFO: renamed from: k */
    public Intent mo15784k(@NotNull Intent intent, @NotNull Context context, @NotNull Intent bundle) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", "ChatNewMessage");
        intent.putExtra("EXTRA_CONVERSATION_ID", bundle.getLongExtra("EXTRA_CONVERSATION_ID", -1L));
        return intent;
    }

    @Override // p505vj.AbstractC12111a, bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @Nullable Intent intent) {
        String action;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        if (!Intrinsics.m30301c(action, "chat_message_replied")) {
            action = null;
        }
        if (action == null) {
            return;
        }
        C9721q.m38949i("rbx.push", "CMNR.onReceive() INTENT_ACTION_CHAT_MESSAGE_REPLIED");
        long longExtra = intent.getLongExtra("EXTRA_CONVERSATION_ID", -1L);
        String stringExtra = intent.getStringExtra("EXTRA_CONVERSATION_ID");
        String stringExtra2 = intent.getStringExtra("EXTRA_MESSAGE_ID");
        m46709b(context, intent.getStringExtra("tag"), stringExtra2 != null ? Integer.parseInt(stringExtra2) : 3);
        CharSequence charSequenceM42250B = C10743c.m42250B(intent);
        if (charSequenceM42250B == null) {
            return;
        }
        String stringExtra3 = intent.getStringExtra("EXTRA_CATEGORY");
        String stringExtra4 = intent.getStringExtra("EXTRA_CONVERSATION_TITLE");
        String stringExtra5 = intent.getStringExtra("EXTRA_MESSAGE_ID");
        m15787s(stringExtra, longExtra, charSequenceM42250B, context, stringExtra3, stringExtra4);
        m15785q().m42353i(stringExtra3);
        m15786r(longExtra, stringExtra, stringExtra5);
        AbstractC12111a.m46707e(this, "chat message replied", context, intent, true, "ChatNewMessage", null, null, 96, null);
    }

    /* JADX INFO: renamed from: q */
    public final C10761u m15785q() {
        return this.pushNotificationStoreProvider.invoke();
    }

    /* JADX INFO: renamed from: r */
    public final void m15786r(long conversationId, String conversationGuid, String messageId) {
        C9721q.m38949i("rbx.push", "In markChatNotificationAsRead(), conversationId: " + conversationId + " ,messageId: " + messageId);
        C12593c.f46009a.m48201f(new C3005a(conversationId, conversationGuid, null));
    }

    /* JADX INFO: renamed from: s */
    public final void m15787s(String conversationGuid, long conversationId, CharSequence replyMessage, Context context, String categoryName, String conversationTitle) {
        m15788t(conversationGuid, conversationId, replyMessage.toString(), context, categoryName, conversationTitle);
    }

    /* JADX INFO: renamed from: t */
    public final void m15788t(String conversationGuid, long conversationId, String message, Context context, String categoryName, String conversationTitle) {
        C12593c.f46009a.m48200c(conversationGuid == null ? String.valueOf(conversationId) : conversationGuid, new C3006b(conversationId, conversationGuid, message, this, context, categoryName, conversationTitle, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatMessageNotificationReceiver(@NotNull Function0<? extends C10761u> pushNotificationStoreProvider, @NotNull Function0<? extends C10749i> newNotificationHandlerProvider) {
        Intrinsics.checkNotNullParameter(pushNotificationStoreProvider, "pushNotificationStoreProvider");
        Intrinsics.checkNotNullParameter(newNotificationHandlerProvider, "newNotificationHandlerProvider");
        this.pushNotificationStoreProvider = pushNotificationStoreProvider;
        this.newNotificationHandlerProvider = newNotificationHandlerProvider;
    }

    public /* synthetic */ ChatMessageNotificationReceiver(Function0 function0, Function0 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Function0() { // from class: vj.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatMessageNotificationReceiver.m15779n();
            }
        } : function0, (i10 & 2) != 0 ? new Function0() { // from class: vj.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatMessageNotificationReceiver.m15780o();
            }
        } : function1);
    }
}
