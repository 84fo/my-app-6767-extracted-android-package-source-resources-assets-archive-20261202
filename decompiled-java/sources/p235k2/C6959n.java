package p235k2;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p061d.InterfaceC3488a;

/* JADX INFO: renamed from: k2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C6959n {

    /* JADX INFO: renamed from: d */
    public static String f27522d;

    /* JADX INFO: renamed from: g */
    public static f f27525g;

    /* JADX INFO: renamed from: a */
    public final Context f27526a;

    /* JADX INFO: renamed from: b */
    public final NotificationManager f27527b;

    /* JADX INFO: renamed from: c */
    public static final Object f27521c = new Object();

    /* JADX INFO: renamed from: e */
    public static Set<String> f27523e = new HashSet();

    /* JADX INFO: renamed from: f */
    public static final Object f27524f = new Object();

    /* JADX INFO: renamed from: k2.n$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m29318a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: renamed from: k2.n$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m29319a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        /* JADX INFO: renamed from: b */
        public static void m29320b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        /* JADX INFO: renamed from: c */
        public static void m29321c(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        /* JADX INFO: renamed from: d */
        public static String m29322d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        /* JADX INFO: renamed from: e */
        public static NotificationChannel m29323e(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        /* JADX INFO: renamed from: f */
        public static List<NotificationChannelGroup> m29324f(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        /* JADX INFO: renamed from: g */
        public static List<NotificationChannel> m29325g(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: renamed from: k2.n$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static NotificationChannelGroup m29326a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    /* JADX INFO: renamed from: k2.n$d */
    public static class d implements g {

        /* JADX INFO: renamed from: a */
        public final String f27528a;

        /* JADX INFO: renamed from: b */
        public final int f27529b;

        /* JADX INFO: renamed from: c */
        public final String f27530c;

        /* JADX INFO: renamed from: d */
        public final Notification f27531d;

        public d(String str, int i10, String str2, Notification notification) {
            this.f27528a = str;
            this.f27529b = i10;
            this.f27530c = str2;
            this.f27531d = notification;
        }

        @Override // p235k2.C6959n.g
        /* JADX INFO: renamed from: a */
        public void mo29327a(InterfaceC3488a interfaceC3488a) {
            interfaceC3488a.mo18556g2(this.f27528a, this.f27529b, this.f27530c, this.f27531d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f27528a + ", id:" + this.f27529b + ", tag:" + this.f27530c + "]";
        }
    }

    /* JADX INFO: renamed from: k2.n$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final ComponentName f27532a;

        /* JADX INFO: renamed from: b */
        public final IBinder f27533b;

        public e(ComponentName componentName, IBinder iBinder) {
            this.f27532a = componentName;
            this.f27533b = iBinder;
        }
    }

    /* JADX INFO: renamed from: k2.n$f */
    public static class f implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final Context f27534a;

        /* JADX INFO: renamed from: b */
        public final HandlerThread f27535b;

        /* JADX INFO: renamed from: c */
        public final Handler f27536c;

        /* JADX INFO: renamed from: d */
        public final Map<ComponentName, a> f27537d = new HashMap();

        /* JADX INFO: renamed from: e */
        public Set<String> f27538e = new HashSet();

        /* JADX INFO: renamed from: k2.n$f$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final ComponentName f27539a;

            /* JADX INFO: renamed from: c */
            public InterfaceC3488a f27541c;

            /* JADX INFO: renamed from: b */
            public boolean f27540b = false;

            /* JADX INFO: renamed from: d */
            public ArrayDeque<g> f27542d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e */
            public int f27543e = 0;

            public a(ComponentName componentName) {
                this.f27539a = componentName;
            }
        }

        public f(Context context) {
            this.f27534a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f27535b = handlerThread;
            handlerThread.start();
            this.f27536c = new Handler(handlerThread.getLooper(), this);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m29328a(a aVar) {
            if (aVar.f27540b) {
                return true;
            }
            boolean zBindService = this.f27534a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f27539a), this, 33);
            aVar.f27540b = zBindService;
            if (zBindService) {
                aVar.f27543e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f27539a);
                this.f27534a.unbindService(this);
            }
            return aVar.f27540b;
        }

        /* JADX INFO: renamed from: b */
        public final void m29329b(a aVar) {
            if (aVar.f27540b) {
                this.f27534a.unbindService(this);
                aVar.f27540b = false;
            }
            aVar.f27541c = null;
        }

        /* JADX INFO: renamed from: c */
        public final void m29330c(g gVar) {
            m29337j();
            for (a aVar : this.f27537d.values()) {
                aVar.f27542d.add(gVar);
                m29334g(aVar);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m29331d(ComponentName componentName) {
            a aVar = this.f27537d.get(componentName);
            if (aVar != null) {
                m29334g(aVar);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m29332e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f27537d.get(componentName);
            if (aVar != null) {
                aVar.f27541c = InterfaceC3488a.a.m18557r2(iBinder);
                aVar.f27543e = 0;
                m29334g(aVar);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m29333f(ComponentName componentName) {
            a aVar = this.f27537d.get(componentName);
            if (aVar != null) {
                m29329b(aVar);
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m29334g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f27539a + ", " + aVar.f27542d.size() + " queued tasks");
            }
            if (aVar.f27542d.isEmpty()) {
                return;
            }
            if (!m29328a(aVar) || aVar.f27541c == null) {
                m29336i(aVar);
                return;
            }
            while (true) {
                g gVarPeek = aVar.f27542d.peek();
                if (gVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + gVarPeek);
                    }
                    gVarPeek.mo29327a(aVar.f27541c);
                    aVar.f27542d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f27539a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f27539a, e10);
                }
            }
            if (aVar.f27542d.isEmpty()) {
                return;
            }
            m29336i(aVar);
        }

        /* JADX INFO: renamed from: h */
        public void m29335h(g gVar) {
            this.f27536c.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                m29330c((g) message.obj);
                return true;
            }
            if (i10 == 1) {
                e eVar = (e) message.obj;
                m29332e(eVar.f27532a, eVar.f27533b);
                return true;
            }
            if (i10 == 2) {
                m29333f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            m29331d((ComponentName) message.obj);
            return true;
        }

        /* JADX INFO: renamed from: i */
        public final void m29336i(a aVar) {
            if (this.f27536c.hasMessages(3, aVar.f27539a)) {
                return;
            }
            int i10 = aVar.f27543e;
            int i11 = i10 + 1;
            aVar.f27543e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                this.f27536c.sendMessageDelayed(this.f27536c.obtainMessage(3, aVar.f27539a), i12);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f27542d.size() + " tasks to " + aVar.f27539a + " after " + aVar.f27543e + " retries");
            aVar.f27542d.clear();
        }

        /* JADX INFO: renamed from: j */
        public final void m29337j() {
            Set<String> setM29303h = C6959n.m29303h(this.f27534a);
            if (setM29303h.equals(this.f27538e)) {
                return;
            }
            this.f27538e = setM29303h;
            List<ResolveInfo> listQueryIntentServices = this.f27534a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setM29303h.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f27537d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f27537d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f27537d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    m29329b(next.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f27536c.obtainMessage(1, new e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f27536c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: k2.n$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo29327a(InterfaceC3488a interfaceC3488a);
    }

    public C6959n(Context context) {
        this.f27526a = context;
        this.f27527b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: g */
    public static C6959n m29302g(Context context) {
        return new C6959n(context);
    }

    /* JADX INFO: renamed from: h */
    public static Set<String> m29303h(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f27521c) {
            if (string != null) {
                try {
                    if (!string.equals(f27522d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f27523e = hashSet;
                        f27522d = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            set = f27523e;
        }
        return set;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m29304p(Notification notification) {
        Bundle bundleM29154a = C6956k.m29154a(notification);
        return bundleM29154a != null && bundleM29154a.getBoolean("android.support.useSideChannel");
    }

    /* JADX INFO: renamed from: a */
    public boolean m29305a() {
        return a.m29318a(this.f27527b);
    }

    /* JADX INFO: renamed from: b */
    public void m29306b(int i10) {
        m29307c(null, i10);
    }

    /* JADX INFO: renamed from: c */
    public void m29307c(String str, int i10) {
        this.f27527b.cancel(str, i10);
    }

    /* JADX INFO: renamed from: d */
    public void m29308d(NotificationChannel notificationChannel) {
        b.m29319a(this.f27527b, notificationChannel);
    }

    /* JADX INFO: renamed from: e */
    public void m29309e(NotificationChannelGroup notificationChannelGroup) {
        b.m29320b(this.f27527b, notificationChannelGroup);
    }

    /* JADX INFO: renamed from: f */
    public void m29310f(String str) {
        b.m29321c(this.f27527b, str);
    }

    /* JADX INFO: renamed from: i */
    public NotificationChannel m29311i(String str) {
        return b.m29323e(this.f27527b, str);
    }

    /* JADX INFO: renamed from: j */
    public NotificationChannelGroup m29312j(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.m29326a(this.f27527b, str);
        }
        for (NotificationChannelGroup notificationChannelGroup : m29313k()) {
            if (b.m29322d(notificationChannelGroup).equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public List<NotificationChannelGroup> m29313k() {
        return b.m29324f(this.f27527b);
    }

    /* JADX INFO: renamed from: l */
    public List<NotificationChannel> m29314l() {
        return b.m29325g(this.f27527b);
    }

    /* JADX INFO: renamed from: m */
    public void m29315m(int i10, Notification notification) {
        m29316n(null, i10, notification);
    }

    /* JADX INFO: renamed from: n */
    public void m29316n(String str, int i10, Notification notification) {
        if (!m29304p(notification)) {
            this.f27527b.notify(str, i10, notification);
        } else {
            m29317o(new d(this.f27526a.getPackageName(), i10, str, notification));
            this.f27527b.cancel(str, i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m29317o(g gVar) {
        synchronized (f27524f) {
            try {
                if (f27525g == null) {
                    f27525g = new f(this.f27526a.getApplicationContext());
                }
                f27525g.m29335h(gVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
