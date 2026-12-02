package p214j9;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p073db.C3694a;
import p457tb.C11292k;
import p457tb.C11296m;
import p457tb.InterfaceC11276c;
import p457tb.InterfaceC11290j;
import p519w1.C12405j;

/* JADX INFO: renamed from: j9.c */
/* JADX INFO: loaded from: classes.dex */
public class C6780c {

    /* JADX INFO: renamed from: h */
    public static int f26184h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f26185i;

    /* JADX INFO: renamed from: j */
    public static final Executor f26186j = new Executor() { // from class: j9.g0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k */
    public static final Pattern f26187k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b */
    public final Context f26189b;

    /* JADX INFO: renamed from: c */
    public final C6785e0 f26190c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f26191d;

    /* JADX INFO: renamed from: f */
    public Messenger f26193f;

    /* JADX INFO: renamed from: g */
    public C6795l f26194g;

    /* JADX INFO: renamed from: a */
    public final C12405j f26188a = new C12405j();

    /* JADX INFO: renamed from: e */
    public final Messenger f26192e = new Messenger(new HandlerC6792i(this, Looper.getMainLooper()));

    public C6780c(@NonNull Context context) {
        this.f26189b = context;
        this.f26190c = new C6785e0(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f26191d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Task m28726e(Bundle bundle) {
        return m28730m(bundle) ? C11296m.m44272f(null) : C11296m.m44272f(bundle);
    }

    /* JADX INFO: renamed from: g */
    public static /* bridge */ /* synthetic */ void m28727g(C6780c c6780c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new C6794k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof C6795l) {
                        c6780c.f26194g = (C6795l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c6780c.f26193f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f26187k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c6780c.m28738l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (c6780c.f26188a) {
                        for (int i10 = 0; i10 < c6780c.f26188a.getSize(); i10++) {
                            try {
                                c6780c.m28738l((String) c6780c.f26188a.m47904f(i10), intent2.getExtras());
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                c6780c.m28738l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX INFO: renamed from: j */
    public static synchronized String m28728j() {
        int i10;
        i10 = f26184h;
        f26184h = i10 + 1;
        return Integer.toString(i10);
    }

    /* JADX INFO: renamed from: k */
    public static synchronized void m28729k(Context context, Intent intent) {
        try {
            if (f26185i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f26185i = PendingIntent.getBroadcast(context, 0, intent2, C3694a.f15788a);
            }
            intent.putExtra(Payload.TYPE_APP, f26185i);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m28730m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Task<C6776a> m28731a() {
        return this.f26190c.m28746a() >= 241100000 ? C6783d0.m28740b(this.f26189b).m28743d(5, Bundle.EMPTY).mo12264h(f26186j, new InterfaceC11276c() { // from class: j9.f
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task) {
                Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new C6776a(intent);
                }
                return null;
            }
        }) : C11296m.m44271e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Task<Void> m28732b(@NonNull C6776a c6776a) {
        if (this.f26190c.m28746a() < 233700000) {
            return C11296m.m44271e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", c6776a.m28717B3());
        Integer numM28718C3 = c6776a.m28718C3();
        if (numM28718C3 != null) {
            bundle.putInt("google.product_id", numM28718C3.intValue());
        }
        return C6783d0.m28740b(this.f26189b).m28742c(3, bundle);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Task<Bundle> m28733c(@NonNull final Bundle bundle) {
        if (this.f26190c.m28746a() < 12000000) {
            return this.f26190c.m28747b() != 0 ? m28737i(bundle).mo12265i(f26186j, new InterfaceC11276c() { // from class: j9.h0
                @Override // p457tb.InterfaceC11276c
                public final Object then(Task task) {
                    return this.f26211a.m28735f(bundle, task);
                }
            }) : C11296m.m44271e(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return C6783d0.m28740b(this.f26189b).m28743d(1, bundle).mo12264h(f26186j, new InterfaceC11276c() { // from class: j9.e
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task) throws IOException {
                if (task.isSuccessful()) {
                    return (Bundle) task.getResult();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
            }
        });
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public Task<Void> m28734d(boolean z10) {
        if (this.f26190c.m28746a() < 241100000) {
            return C11296m.m44271e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        return C6783d0.m28740b(this.f26189b).m28742c(4, bundle);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Task m28735f(Bundle bundle, Task task) {
        return (task.isSuccessful() && m28730m((Bundle) task.getResult())) ? m28737i(bundle).mo12270n(f26186j, new InterfaceC11290j() { // from class: j9.f0
            @Override // p457tb.InterfaceC11290j
            public final Task then(Object obj) {
                return C6780c.m28726e((Bundle) obj);
            }
        }) : task;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m28736h(String str, ScheduledFuture scheduledFuture, Task task) {
        synchronized (this.f26188a) {
            this.f26188a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX INFO: renamed from: i */
    public final Task m28737i(Bundle bundle) {
        final String strM28728j = m28728j();
        final C11292k c11292k = new C11292k();
        synchronized (this.f26188a) {
            this.f26188a.put(strM28728j, c11292k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f26190c.m28747b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        m28729k(this.f26189b, intent);
        intent.putExtra("kid", "|ID|" + strM28728j + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f26192e);
        if (this.f26193f != null || this.f26194g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f26193f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f26194g.m28749f(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f26190c.m28747b() == 2) {
                    this.f26189b.sendBroadcast(intent);
                } else {
                    this.f26189b.startService(intent);
                }
            }
        } else if (this.f26190c.m28747b() == 2) {
            this.f26189b.sendBroadcast(intent);
        } else {
            this.f26189b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f26191d.schedule(new Runnable() { // from class: j9.g
            @Override // java.lang.Runnable
            public final void run() {
                if (c11292k.m44265d(new IOException(Payload.RESPONSE_TIMEOUT))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c11292k.m44262a().mo12259c(f26186j, new OnCompleteListener() { // from class: j9.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f26208a.m28736h(strM28728j, scheduledFutureSchedule, task);
            }
        });
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: l */
    public final void m28738l(String str, Bundle bundle) {
        synchronized (this.f26188a) {
            try {
                C11292k c11292k = (C11292k) this.f26188a.remove(str);
                if (c11292k != null) {
                    c11292k.m44264c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
