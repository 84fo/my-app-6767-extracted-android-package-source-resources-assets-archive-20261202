package p422rj;

import android.content.Context;
import android.content.Intent;
import bh.C1303r0;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.notificationreceivers.FriendRequestAcceptedNotificationReceiver;
import p480uj.C11741v;
import p480uj.FriendRequestAcceptedNotification;

/* JADX INFO: renamed from: rj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C10746f extends AbstractC10741b<FriendRequestAcceptedNotification> {
    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: k */
    public String mo42233k(int i10) {
        return i10 == 2 ? "friend_request_accepted" : "friend_request_accepted_cleared";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: l */
    public Class<?> mo42234l() {
        return FriendRequestAcceptedNotificationReceiver.class;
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
        String strM45445j;
        C11741v<T> c11741v = this.f39780a;
        String strM45445j2 = ((FriendRequestAcceptedNotification) c11741v.m45455b(c11741v.m45462i() - 1)).getUsername();
        if (this.f39780a.m45462i() > 1) {
            C11741v<T> c11741v2 = this.f39780a;
            strM45445j = ((FriendRequestAcceptedNotification) c11741v2.m45455b(c11741v2.m45462i() - 2)).getUsername();
        } else {
            strM45445j = BuildConfig.FLAVOR;
        }
        if (this.f39780a.m45462i() == 1) {
            return String.format(context.getResources().getString(C1303r0.f5434Y0), strM45445j2);
        }
        if (this.f39780a.m45462i() == 2) {
            return String.format(context.getResources().getString(C1303r0.f5442b1), strM45445j2, strM45445j);
        }
        if (this.f39780a.m45462i() == 3) {
            return String.format(context.getResources().getString(C1303r0.f5436Z0), strM45445j2, strM45445j);
        }
        if (this.f39780a.m45462i() > 3) {
            return String.format(context.getResources().getString(C1303r0.f5422S0), strM45445j2, strM45445j);
        }
        return null;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: o */
    public int mo42237o() {
        return 1;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: q */
    public String mo42239q() {
        return "FriendRequestAccepted";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: r */
    public long mo42240r() {
        return ((FriendRequestAcceptedNotification) this.f39780a.m45455b(0)).getUserId();
    }

    @Override // p480uj.C11741v.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean mo42258b(FriendRequestAcceptedNotification c11736q, FriendRequestAcceptedNotification c11736q2) {
        return c11736q.getUserId() == c11736q2.getUserId();
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Intent mo42243u(Intent intent, FriendRequestAcceptedNotification c11736q) {
        if (this.f39780a.m45462i() <= 1) {
            intent.putExtra("EXTRA_NOTIFICATION_USER_ID", c11736q.getUserId());
            intent.putExtra("EXTRA_STACKED_NOTIFICATION", false);
            return intent;
        }
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", "FriendRequestAccepted");
        intent.putExtra("EXTRA_CATEGORY", "FriendRequestAccepted");
        intent.putExtra("EXTRA_STACKED_NOTIFICATION", true);
        return intent;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Intent mo42244v(Intent intent, FriendRequestAcceptedNotification c11736q) {
        return intent;
    }
}
