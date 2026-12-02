package p422rj;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import bh.C1288m0;
import bh.C1303r0;
import com.roblox.client.pushnotification.notificationreceivers.FriendRequestReceivedNotificationReceiver;
import p235k2.C6956k;
import p480uj.C11741v;
import p480uj.FriendRequestReceivedNotification;

/* JADX INFO: renamed from: rj.g */
/* JADX INFO: loaded from: classes2.dex */
public class C10747g extends AbstractC10741b<FriendRequestReceivedNotification> {
    /* JADX INFO: renamed from: A */
    public final PendingIntent m42279A(FriendRequestReceivedNotification c11740u, Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) FriendRequestReceivedNotificationReceiver.class);
        intent.setAction(str);
        intent.putExtra("EXTRA_NOTIFICATION_USER_ID", c11740u.getUserId());
        intent.putExtra("EXTRA_NOTIFICATION_ID", c11740u.getNotificationId());
        return PendingIntent.getBroadcast(context, 0, intent, 301989888);
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Intent mo42243u(Intent intent, FriendRequestReceivedNotification c11740u) {
        if (this.f39780a.m45462i() > 1) {
            intent.putExtra("EXTRA_CATEGORY", "FriendRequestReceived");
            intent.putExtra("EXTRA_STACKED_NOTIFICATION", true);
            return intent;
        }
        intent.putExtra("EXTRA_NOTIFICATION_USER_ID", c11740u.getUserId());
        intent.putExtra("EXTRA_STACKED_NOTIFICATION", false);
        return intent;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Intent mo42244v(Intent intent, FriendRequestReceivedNotification c11740u) {
        return intent;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: k */
    public String mo42233k(int i10) {
        return i10 == 2 ? "friend_request_received" : "friend_request_received_cleared";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: l */
    public Class<?> mo42234l() {
        return FriendRequestReceivedNotificationReceiver.class;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: n */
    public String mo42236n(Context context) {
        if (this.f39780a.m45462i() == 1) {
            String string = context.getResources().getString(C1303r0.f5448d1);
            C11741v<T> c11741v = this.f39780a;
            return String.format(string, m42283y((FriendRequestReceivedNotification) c11741v.m45455b(c11741v.m45462i() - 1)));
        }
        if (this.f39780a.m45462i() == 2) {
            String string2 = context.getResources().getString(C1303r0.f5445c1);
            C11741v<T> c11741v2 = this.f39780a;
            String strM42283y = m42283y((FriendRequestReceivedNotification) c11741v2.m45455b(c11741v2.m45462i() - 1));
            C11741v<T> c11741v3 = this.f39780a;
            return String.format(string2, strM42283y, m42283y((FriendRequestReceivedNotification) c11741v3.m45455b(c11741v3.m45462i() - 2)));
        }
        if (this.f39780a.m45462i() == 3) {
            String string3 = context.getResources().getString(C1303r0.f5439a1);
            C11741v<T> c11741v4 = this.f39780a;
            String strM42283y2 = m42283y((FriendRequestReceivedNotification) c11741v4.m45455b(c11741v4.m45462i() - 1));
            C11741v<T> c11741v5 = this.f39780a;
            return String.format(string3, strM42283y2, m42283y((FriendRequestReceivedNotification) c11741v5.m45455b(c11741v5.m45462i() - 2)));
        }
        if (this.f39780a.m45462i() <= 3) {
            return null;
        }
        String string4 = context.getResources().getString(C1303r0.f5424T0);
        C11741v<T> c11741v6 = this.f39780a;
        String strM42283y3 = m42283y((FriendRequestReceivedNotification) c11741v6.m45455b(c11741v6.m45462i() - 1));
        C11741v<T> c11741v7 = this.f39780a;
        return String.format(string4, strM42283y3, m42283y((FriendRequestReceivedNotification) c11741v7.m45455b(c11741v7.m45462i() - 2)));
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: o */
    public int mo42237o() {
        return 0;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: q */
    public String mo42239q() {
        return "FriendRequestReceived";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: r */
    public long mo42240r() {
        return ((FriendRequestReceivedNotification) this.f39780a.m45455b(0)).getUserId();
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: w */
    public void mo42245w(Context context, C6956k.f fVar) {
        if (this.f39780a.m45458e()) {
            return;
        }
        if (this.f39780a.m45462i() == 1) {
            m42282x(context, fVar, (FriendRequestReceivedNotification) this.f39780a.m45455b(0));
        }
        ((NotificationManager) context.getSystemService("notification")).notify(0, fVar.m29200d());
    }

    /* JADX INFO: renamed from: x */
    public final C6956k.f m42282x(Context context, C6956k.f fVar, FriendRequestReceivedNotification c11740u) {
        fVar.m29197a(C1288m0.f5211a, context.getString(C1303r0.f5407M0), m42279A(c11740u, context, "friend_request_received_accepted"));
        fVar.m29197a(C1288m0.f5219i, context.getString(C1303r0.f5410N0), m42279A(c11740u, context, "friend_request_received_ignored"));
        return fVar;
    }

    /* JADX INFO: renamed from: y */
    public final String m42283y(FriendRequestReceivedNotification c11740u) {
        return c11740u.getUsername();
    }

    @Override // p480uj.C11741v.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public boolean mo42258b(FriendRequestReceivedNotification c11740u, FriendRequestReceivedNotification c11740u2) {
        return c11740u.getUserId() == c11740u2.getUserId();
    }
}
