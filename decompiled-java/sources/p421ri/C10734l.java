package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import bh.C1326z;
import bn.AbstractC1357k;
import bn.EnumC1361o;

/* JADX INFO: renamed from: ri.l */
/* JADX INFO: loaded from: classes2.dex */
public class C10734l extends C0202b {

    /* JADX INFO: renamed from: c */
    public static final String f39770c = "ri.l";

    /* JADX INFO: renamed from: ri.l$a */
    public class a implements C0202b.a {

        /* JADX INFO: renamed from: a */
        public final Context f39771a;

        public a(Context context) {
            this.f39771a = context.getApplicationContext();
        }

        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            Log.v(C10734l.f39770c, "RBHybridModulePush PushPermissionTrigger.execute() " + abstractC0201a.m665f());
            if (Build.VERSION.SDK_INT >= 33) {
                AbstractC1357k abstractC1357kM6955k = C1326z.m6945h().m6955k();
                EnumC1361o enumC1361o = EnumC1361o.POST_NOTIFICATIONS;
                if (!abstractC1357kM6955k.m7503T(enumC1361o)) {
                    C1326z.m6945h().m6955k().m7498O(new String[]{enumC1361o.toString()});
                    return;
                }
            }
            m42214b(this.f39771a);
        }

        /* JADX INFO: renamed from: b */
        public void m42214b(Context context) {
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            if (Build.VERSION.SDK_INT >= 28) {
                intent.addFlags(268435456);
            }
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            context.startActivity(intent);
        }
    }

    public C10734l(Context context) {
        super("Push");
        m673d("pushPermissionTrigger", new a(context));
    }
}
