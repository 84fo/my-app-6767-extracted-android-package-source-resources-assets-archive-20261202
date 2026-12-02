package p214j9;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p073db.C3698e;
import p457tb.C11296m;
import p526w9.ThreadFactoryC12519b;

/* JADX INFO: renamed from: j9.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6778b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static SoftReference f26182a;

    /* JADX INFO: renamed from: b */
    public static SoftReference f26183b;

    @NonNull
    /* JADX INFO: renamed from: a */
    public Executor m28723a() {
        ExecutorService executorServiceUnconfigurableExecutorService;
        synchronized (AbstractC6778b.class) {
            try {
                SoftReference softReference = f26182a;
                executorServiceUnconfigurableExecutorService = softReference != null ? (ExecutorService) softReference.get() : null;
                if (executorServiceUnconfigurableExecutorService == null) {
                    C3698e.m19224a();
                    executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new ThreadFactoryC12519b("firebase-iid-executor")));
                    f26182a = new SoftReference(executorServiceUnconfigurableExecutorService);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return executorServiceUnconfigurableExecutorService;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo14765b(@NonNull Context context, @NonNull C6776a c6776a);

    /* JADX INFO: renamed from: c */
    public void mo14766c(@NonNull Context context, @NonNull Bundle bundle) {
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m28724d(Intent intent, final Context context, boolean z10, BroadcastReceiver.PendingResult pendingResult) {
        Executor executorUnconfigurableExecutorService;
        int iM28725e;
        try {
            Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
            Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
            if (intent2 != null) {
                iM28725e = m28725e(context, intent2);
            } else if (intent.getExtras() == null) {
                iM28725e = 500;
            } else {
                final C6776a c6776a = new C6776a(intent);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                synchronized (AbstractC6778b.class) {
                    try {
                        SoftReference softReference = f26183b;
                        executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                        if (executorUnconfigurableExecutorService == null) {
                            C3698e.m19224a();
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC12519b("pscm-ack-executor"));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                            f26183b = new SoftReference(executorUnconfigurableExecutorService);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                executorUnconfigurableExecutorService.execute(new Runnable() { // from class: j9.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        Task taskM28742c;
                        C6776a c6776a2 = c6776a;
                        if (TextUtils.isEmpty(c6776a2.m28717B3())) {
                            taskM28742c = C11296m.m44272f(null);
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putString("google.message_id", c6776a2.m28717B3());
                            Integer numM28718C3 = c6776a2.m28718C3();
                            if (numM28718C3 != null) {
                                bundle.putInt("google.product_id", numM28718C3.intValue());
                            }
                            Context context2 = context;
                            bundle.putBoolean("supports_message_handled", true);
                            taskM28742c = C6783d0.m28740b(context2).m28742c(2, bundle);
                        }
                        final CountDownLatch countDownLatch2 = countDownLatch;
                        taskM28742c.mo12259c(new Executor() { // from class: j9.m
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new OnCompleteListener() { // from class: j9.n
                            @Override // com.google.android.gms.tasks.OnCompleteListener
                            public final void onComplete(Task task) {
                                countDownLatch2.countDown();
                            }
                        });
                    }
                });
                int iMo14765b = mo14765b(context, c6776a);
                try {
                    if (!countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS)) {
                        Log.w("CloudMessagingReceiver", "Message ack timed out");
                    }
                } catch (InterruptedException e10) {
                    Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e10.toString()));
                }
                iM28725e = iMo14765b;
            }
            if (z10 && pendingResult != null) {
                pendingResult.setResultCode(iM28725e);
            }
            if (pendingResult != null) {
                pendingResult.finish();
            }
        } catch (Throwable th3) {
            if (pendingResult != null) {
                pendingResult.finish();
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m28725e(@NonNull Context context, @NonNull Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new Bundle();
        }
        if (Objects.equals(intent.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            mo14766c(context, extras);
            return -1;
        }
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull final Context context, @NonNull final Intent intent) {
        if (intent == null) {
            return;
        }
        final boolean zIsOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        m28723a().execute(new Runnable() { // from class: j9.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f26220a.m28724d(intent, context, zIsOrderedBroadcast, pendingResultGoAsync);
            }
        });
    }
}
