package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import p019av.InterfaceC0965d2;
import p042c6.AbstractC1479b;
import p042c6.C1489l;
import p042c6.C1490m;
import p042c6.InterfaceC1486i;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.WorkGenerationalId;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p583y5.C13110k;
import p613z5.C13677f1;
import p613z5.InterfaceC13672e;

/* JADX INFO: renamed from: androidx.work.impl.foreground.a */
/* JADX INFO: loaded from: classes.dex */
public class C0848a implements InterfaceC1486i, InterfaceC13672e {

    /* JADX INFO: renamed from: k */
    public static final String f3902k = AbstractC13134w.m50185i("SystemFgDispatcher");

    /* JADX INFO: renamed from: a */
    public Context f3903a;

    /* JADX INFO: renamed from: b */
    public C13677f1 f3904b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6426b f3905c;

    /* JADX INFO: renamed from: d */
    public final Object f3906d = new Object();

    /* JADX INFO: renamed from: e */
    public WorkGenerationalId f3907e;

    /* JADX INFO: renamed from: f */
    public final Map<WorkGenerationalId, C13110k> f3908f;

    /* JADX INFO: renamed from: g */
    public final Map<WorkGenerationalId, C5670j0> f3909g;

    /* JADX INFO: renamed from: h */
    public final Map<WorkGenerationalId, InterfaceC0965d2> f3910h;

    /* JADX INFO: renamed from: i */
    public final C1489l f3911i;

    /* JADX INFO: renamed from: j */
    public b f3912j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f3913a;

        public a(String str) {
            this.f3913a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5670j0 c5670j0M52218g = C0848a.this.f3904b.m52139r().m52218g(this.f3913a);
            if (c5670j0M52218g == null || !c5670j0M52218g.m25580m()) {
                return;
            }
            synchronized (C0848a.this.f3906d) {
                C0848a.this.f3909g.put(C5686o1.m25692a(c5670j0M52218g), c5670j0M52218g);
                C0848a c0848a = C0848a.this;
                C0848a.this.f3910h.put(C5686o1.m25692a(c5670j0M52218g), C1490m.m8147e(c0848a.f3911i, c5670j0M52218g, c0848a.f3905c.mo27542b(), C0848a.this));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo5119b(int i10, Notification notification);

        /* JADX INFO: renamed from: c */
        void mo5120c(int i10);

        /* JADX INFO: renamed from: d */
        void mo5121d(int i10, int i11, Notification notification);

        /* JADX INFO: renamed from: e */
        void mo5122e(int i10);
    }

    public C0848a(Context context) {
        this.f3903a = context;
        C13677f1 c13677f1M52133p = C13677f1.m52133p(context);
        this.f3904b = c13677f1M52133p;
        this.f3905c = c13677f1M52133p.m52143v();
        this.f3907e = null;
        this.f3908f = new LinkedHashMap();
        this.f3910h = new HashMap();
        this.f3909g = new HashMap();
        this.f3911i = new C1489l(this.f3904b.m52141t());
        this.f3904b.m52139r().m52216e(this);
    }

    /* JADX INFO: renamed from: e */
    public static Intent m5128e(Context context, WorkGenerationalId workGenerationalId, C13110k c13110k) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c13110k.m50127c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13110k.m50125a());
        intent.putExtra("KEY_NOTIFICATION", c13110k.m50126b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Intent m5129f(Context context, WorkGenerationalId workGenerationalId, C13110k c13110k) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", c13110k.m50127c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13110k.m50125a());
        intent.putExtra("KEY_NOTIFICATION", c13110k.m50126b());
        return intent;
    }

    /* JADX INFO: renamed from: g */
    public static Intent m5130g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // p613z5.InterfaceC13672e
    /* JADX INFO: renamed from: a */
    public void mo273a(WorkGenerationalId workGenerationalId, boolean z10) {
        Map.Entry<WorkGenerationalId, C13110k> entry;
        synchronized (this.f3906d) {
            try {
                InterfaceC0965d2 interfaceC0965d2Remove = this.f3909g.remove(workGenerationalId) != null ? this.f3910h.remove(workGenerationalId) : null;
                if (interfaceC0965d2Remove != null) {
                    interfaceC0965d2Remove.mo5615c(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C13110k c13110kRemove = this.f3908f.remove(workGenerationalId);
        if (workGenerationalId.equals(this.f3907e)) {
            if (this.f3908f.size() > 0) {
                Iterator<Map.Entry<WorkGenerationalId, C13110k>> it = this.f3908f.entrySet().iterator();
                Map.Entry<WorkGenerationalId, C13110k> next = it.next();
                while (true) {
                    entry = next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f3907e = entry.getKey();
                if (this.f3912j != null) {
                    C13110k value = entry.getValue();
                    this.f3912j.mo5121d(value.m50127c(), value.m50125a(), value.m50126b());
                    this.f3912j.mo5122e(value.m50127c());
                }
            } else {
                this.f3907e = null;
            }
        }
        b bVar = this.f3912j;
        if (c13110kRemove == null || bVar == null) {
            return;
        }
        AbstractC13134w.m50183e().mo50186a(f3902k, "Removing Notification (id: " + c13110kRemove.m50127c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + c13110kRemove.m50125a());
        bVar.mo5122e(c13110kRemove.m50127c());
    }

    @Override // p042c6.InterfaceC1486i
    /* JADX INFO: renamed from: c */
    public void mo275c(C5670j0 c5670j0, AbstractC1479b abstractC1479b) {
        if (abstractC1479b instanceof AbstractC1479b.ConstraintsNotMet) {
            String str = c5670j0.id;
            AbstractC13134w.m50183e().mo50186a(f3902k, "Constraints unmet for WorkSpec " + str);
            this.f3904b.m52147z(C5686o1.m25692a(c5670j0), ((AbstractC1479b.ConstraintsNotMet) abstractC1479b).getReason());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5131h(Intent intent) {
        AbstractC13134w.m50183e().mo50190f(f3902k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f3904b.m52134k(UUID.fromString(stringExtra));
    }

    /* JADX INFO: renamed from: i */
    public final void m5132i(Intent intent) {
        if (this.f3912j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iM50125a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC13134w.m50183e().mo50186a(f3902k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C13110k c13110k = new C13110k(intExtra, notification, intExtra2);
        this.f3908f.put(workGenerationalId, c13110k);
        C13110k c13110k2 = this.f3908f.get(this.f3907e);
        if (c13110k2 == null) {
            this.f3907e = workGenerationalId;
        } else {
            this.f3912j.mo5119b(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator<Map.Entry<WorkGenerationalId, C13110k>> it = this.f3908f.entrySet().iterator();
                while (it.hasNext()) {
                    iM50125a |= it.next().getValue().m50125a();
                }
                c13110k = new C13110k(c13110k2.m50127c(), c13110k2.m50126b(), iM50125a);
            } else {
                c13110k = c13110k2;
            }
        }
        this.f3912j.mo5121d(c13110k.m50127c(), c13110k.m50125a(), c13110k.m50126b());
    }

    /* JADX INFO: renamed from: j */
    public final void m5133j(Intent intent) {
        AbstractC13134w.m50183e().mo50190f(f3902k, "Started foreground service " + intent);
        this.f3905c.m27544d(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    /* JADX INFO: renamed from: k */
    public void m5134k(Intent intent, int i10) {
        AbstractC13134w.m50183e().mo50190f(f3902k, "Stopping foreground service");
        b bVar = this.f3912j;
        if (bVar != null) {
            bVar.mo5120c(i10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m5135l() {
        this.f3912j = null;
        synchronized (this.f3906d) {
            try {
                Iterator<InterfaceC0965d2> it = this.f3910h.values().iterator();
                while (it.hasNext()) {
                    it.next().mo5615c(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3904b.m52139r().m52223m(this);
    }

    /* JADX INFO: renamed from: m */
    public void m5136m(Intent intent, int i10) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m5133j(intent);
            m5132i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m5132i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m5131h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m5134k(intent, i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m5137n(int i10, int i11) {
        AbstractC13134w.m50183e().mo50190f(f3902k, "Foreground service timed out, FGS type: " + i11);
        for (Map.Entry<WorkGenerationalId, C13110k> entry : this.f3908f.entrySet()) {
            if (entry.getValue().m50125a() == i11) {
                this.f3904b.m52147z(entry.getKey(), -128);
            }
        }
        b bVar = this.f3912j;
        if (bVar != null) {
            bVar.mo5120c(i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m5138o(b bVar) {
        if (this.f3912j != null) {
            AbstractC13134w.m50183e().mo50188c(f3902k, "A callback already exists.");
        } else {
            this.f3912j = bVar;
        }
    }
}
