package p422rj;

import android.content.Context;
import android.content.Intent;
import bh.C1303r0;
import com.roblox.client.pushnotification.notificationreceivers.PrivateMessageReceivedNotificationReceiver;
import p480uj.C11741v;
import p480uj.PrivateMessageNotification;

/* JADX INFO: renamed from: rj.l */
/* JADX INFO: loaded from: classes2.dex */
public class C10752l extends AbstractC10741b<PrivateMessageNotification> {
    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: k */
    public String mo42233k(int i10) {
        return i10 == 2 ? "private_message_received" : "private_message_received_cleared";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: l */
    public Class<?> mo42234l() {
        return PrivateMessageReceivedNotificationReceiver.class;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: n */
    public String mo42236n(Context context) {
        return this.f39780a.m45462i() == 1 ? String.format(context.getResources().getString(C1303r0.f5432X0), m42235m().getAuthorUserName()) : String.format(context.getResources().getString(C1303r0.f5426U0), String.valueOf(this.f39780a.m45462i()));
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: o */
    public int mo42237o() {
        return 2;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: q */
    public String mo42239q() {
        return "PrivateMessageReceived";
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
    /* JADX INFO: renamed from: r */
    public long mo42240r() {
        C11741v<T> c11741v = this.f39780a;
        return ((PrivateMessageNotification) c11741v.m45455b(c11741v.m45462i() - 1)).getAuthorUserId();
    }

    @Override // p480uj.C11741v.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean mo42258b(PrivateMessageNotification c11714c0, PrivateMessageNotification c11714c1) {
        return c11714c0.getMessageId() == c11714c1.getMessageId();
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Intent mo42243u(Intent intent, PrivateMessageNotification c11714c0) {
        if (this.f39780a.m45462i() > 1) {
            intent.putExtra("EXTRA_CATEGORY", "PrivateMessageReceived");
            intent.putExtra("EXTRA_STACKED_NOTIFICATION", true);
            return intent;
        }
        intent.putExtra("EXTRA_CONVERSATION_ID", c11714c0.getMessageId());
        intent.putExtra("EXTRA_STACKED_NOTIFICATION", false);
        return intent;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Intent mo42244v(Intent intent, PrivateMessageNotification c11714c0) {
        return intent;
    }
}
