package p422rj;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import bh.C1288m0;
import bh.C1303r0;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.StartedForEnum;
import java.util.function.Consumer;
import p235k2.C6956k;
import p480uj.C11741v;
import p480uj.InterfaceC11728j0;

/* JADX INFO: renamed from: rj.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10741b<T extends InterfaceC11728j0> implements InterfaceC10750j<T>, C11741v.a<T> {

    /* JADX INFO: renamed from: a */
    public C11741v<T> f39780a = new C11741v<>(this);

    @Override // p422rj.InterfaceC10750j
    /* JADX INFO: renamed from: a */
    public void mo42225a(Context context, String str) {
        this.f39780a.m45460g(str);
        if (this.f39780a.m45458e()) {
            m42229g(context, mo42237o());
        } else {
            m42228f(context, false);
        }
    }

    @Override // p422rj.InterfaceC10750j
    /* JADX INFO: renamed from: c */
    public void mo42226c(Context context, T t8) {
        this.f39780a.m45459f(t8);
        m42228f(context, m42242t());
    }

    @Override // p422rj.InterfaceC10750j
    public void clear() {
        this.f39780a.m45454a();
    }

    @Override // p422rj.InterfaceC10750j
    /* JADX INFO: renamed from: d */
    public void mo42227d(Context context, long j10) {
        this.f39780a.m45461h(j10);
        if (this.f39780a.m45458e()) {
            m42229g(context, mo42237o());
        } else {
            m42228f(context, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m42228f(final Context context, final boolean z10) {
        if (context == null || this.f39780a.m45458e()) {
            return;
        }
        C10742b0.f39781a.m42248c(context, mo42240r(), new Consumer() { // from class: rj.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f39775a.m42241s(context, z10, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m42229g(Context context, int i10) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public C6956k.f mo42230h(Context context, boolean z10, Bitmap bitmap) {
        C6956k.f fVar = new C6956k.f(context, "channel_general");
        fVar.m29207l(m42231i(context, m42235m()));
        fVar.m29211p(m42232j(context, m42235m()));
        fVar.m29189C(C1288m0.f5220j);
        fVar.m29208m(mo42236n(context));
        fVar.m29202g(true);
        fVar.m29209n(mo42238p(context));
        fVar.m29219x(this.f39780a.m45462i());
        fVar.m29216u(bitmap);
        if (z10) {
            fVar.m29190D(RingtoneManager.getDefaultUri(2));
        } else {
            fVar.m29190D(null);
        }
        fVar.m29191E(new C6956k.d().m29184h(mo42236n(context)));
        return fVar;
    }

    /* JADX INFO: renamed from: i */
    public final PendingIntent m42231i(Context context, T t8) {
        Intent intent = new Intent(mo42233k(2));
        intent.setClass(context, ActivitySplash.class);
        intent.putExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION);
        Intent intentMo42243u = mo42243u(intent, t8);
        intentMo42243u.putExtra("EXTRA_NOTIFICATION_ID", t8.getNotificationId());
        intentMo42243u.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 2);
        intentMo42243u.putExtra("EXTRA_NOTIFICATION_TYPE", mo42239q());
        return PendingIntent.getActivity(context, mo42237o(), intentMo42243u, 301989888);
    }

    /* JADX INFO: renamed from: j */
    public PendingIntent m42232j(Context context, T t8) {
        Intent intent = new Intent(mo42233k(1));
        intent.setClass(context, mo42234l());
        Intent intentMo42244v = mo42244v(intent, t8);
        intentMo42244v.putExtra("EXTRA_NOTIFICATION_TYPE", mo42239q());
        intentMo42244v.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 1);
        intentMo42244v.putExtra("EXTRA_NOTIFICATION_ID", t8.getNotificationId());
        return PendingIntent.getBroadcast(context, mo42237o(), intentMo42244v, 301989888);
    }

    /* JADX INFO: renamed from: k */
    public abstract String mo42233k(int i10);

    /* JADX INFO: renamed from: l */
    public abstract Class<?> mo42234l();

    /* JADX INFO: renamed from: m */
    public T m42235m() {
        if (this.f39780a.m45458e()) {
            return null;
        }
        C11741v<T> c11741v = this.f39780a;
        return (T) c11741v.m45455b(c11741v.m45462i() - 1);
    }

    /* JADX INFO: renamed from: n */
    public abstract String mo42236n(Context context);

    /* JADX INFO: renamed from: o */
    public abstract int mo42237o();

    /* JADX INFO: renamed from: p */
    public String mo42238p(Context context) {
        return context.getString(C1303r0.f5412O);
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo42239q();

    /* JADX INFO: renamed from: r */
    public abstract long mo42240r();

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m42241s(Context context, boolean z10, Bitmap bitmap) {
        if (this.f39780a.m45458e()) {
            return;
        }
        mo42245w(context, mo42230h(context, z10, bitmap));
    }

    /* JADX INFO: renamed from: t */
    public boolean m42242t() {
        return this.f39780a.m45462i() != 0 && this.f39780a.m45462i() <= 2;
    }

    /* JADX INFO: renamed from: u */
    public abstract Intent mo42243u(Intent intent, T t8);

    /* JADX INFO: renamed from: v */
    public abstract Intent mo42244v(Intent intent, T t8);

    /* JADX INFO: renamed from: w */
    public void mo42245w(Context context, C6956k.f fVar) {
        ((NotificationManager) context.getSystemService("notification")).notify(mo42237o(), fVar.m29200d());
    }
}
