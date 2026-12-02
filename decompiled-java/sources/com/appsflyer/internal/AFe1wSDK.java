package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1wSDK {

    @NotNull
    private final ExecutorService AFKeystoreWrapper;

    @NotNull
    private final Timer AFLogger;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Set<AFe1zSDK> f7674d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final NavigableSet<AFe1ySDK<?>> f7675e;

    @NotNull
    private final Set<AFe1zSDK> force;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final NavigableSet<AFe1ySDK<?>> f7676i;

    @NotNull
    private Executor registerClient;

    @NotNull
    public final List<AFe1vSDK> unregisterClient;

    /* JADX INFO: renamed from: v */
    @NotNull
    private final List<AFe1ySDK<?>> f7677v;

    /* JADX INFO: renamed from: w */
    @NotNull
    private final Set<AFe1ySDK<?>> f7678w;

    public /* synthetic */ class AFa1uSDK {
        public static final /* synthetic */ int[] AFKeystoreWrapper;

        static {
            int[] iArr = new int[AFa1ySDK.values().length];
            try {
                iArr[AFa1ySDK.Duplicate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFa1ySDK.Skipped.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFa1ySDK.Admitted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            AFKeystoreWrapper = iArr;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.appsflyer.internal.AFe1wSDK$AFa1ySDK[], still in use, count: 1, list:
      (r0v1 com.appsflyer.internal.AFe1wSDK$AFa1ySDK[]) from 0x0024: INVOKE (r0v1 com.appsflyer.internal.AFe1wSDK$AFa1ySDK[]) STATIC call: hu.b.a(java.lang.Enum[]):hu.a A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):hu.a<E extends java.lang.Enum<E>> (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, m29992d2 = {"Lcom/appsflyer/internal/AFe1wSDK$AFa1ySDK;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "AFKeystoreWrapper", "registerClient", "d"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class AFa1ySDK {
        Admitted,
        Duplicate,
        Skipped;

        static {
            C6362b.m27375a(aFa1ySDKArr);
        }

        private AFa1ySDK() {
            super(str, i);
        }

        public static AFa1ySDK valueOf(String str) {
            return (AFa1ySDK) Enum.valueOf(AFa1ySDK.class, str);
        }

        public static AFa1ySDK[] values() {
            return (AFa1ySDK[]) AFLogger.clone();
        }
    }

    public AFe1wSDK(@NotNull ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(executorService, "");
        this.AFKeystoreWrapper = executorService;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
        this.registerClient = executorServiceNewSingleThreadExecutor;
        this.AFLogger = new Timer(true);
        this.unregisterClient = new CopyOnWriteArrayList();
        this.f7674d = new CopyOnWriteArraySet();
        Set<AFe1zSDK> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "");
        this.force = setNewSetFromMap;
        this.f7676i = new ConcurrentSkipListSet();
        this.f7675e = new ConcurrentSkipListSet();
        this.f7677v = new ArrayList();
        Set<AFe1ySDK<?>> setNewSetFromMap2 = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap2, "");
        this.f7678w = setNewSetFromMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFKeystoreWrapper(AFe1wSDK aFe1wSDK, AFe1ySDK aFe1ySDK) {
        Iterator<AFe1vSDK> it = aFe1wSDK.unregisterClient.iterator();
        while (it.hasNext()) {
            it.next().registerClient(aFe1ySDK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFLogger(final AFe1wSDK aFe1wSDK) {
        synchronized (aFe1wSDK.f7676i) {
            final AFe1ySDK<?> aFe1ySDKPollFirst = aFe1wSDK.f7676i.pollFirst();
            if (aFe1ySDKPollFirst == null) {
                return;
            }
            aFe1wSDK.f7678w.add(aFe1ySDKPollFirst);
            long jMo9522d = aFe1ySDKPollFirst.mo9522d();
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "");
            AFe1sSDK aFe1sSDK = new AFe1sSDK(threadCurrentThread);
            if (jMo9522d > 0) {
                aFe1wSDK.AFLogger.schedule(aFe1sSDK, jMo9522d);
            }
            aFe1wSDK.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.k0
                @Override // java.lang.Runnable
                public final void run() {
                    AFe1wSDK.AFKeystoreWrapper(this.f7860a, aFe1ySDKPollFirst);
                }
            });
            if (!aFe1wSDK.f7676i.isEmpty()) {
                aFe1wSDK.AFKeystoreWrapper.submit(new RunnableC1750i0(aFe1wSDK));
            }
            try {
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "starting task execution: " + aFe1ySDKPollFirst, false, 4, null);
                final AFd1cSDK aFd1cSDKM9543v = aFe1ySDKPollFirst.call();
                aFe1sSDK.cancel();
                aFe1wSDK.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AFe1wSDK.unregisterClient(aFe1ySDKPollFirst, aFd1cSDKM9543v, aFe1wSDK);
                    }
                });
            } catch (InterruptedIOException unused) {
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "task was interrupted: " + aFe1ySDKPollFirst, false, 4, null);
                final AFd1cSDK aFd1cSDK = AFd1cSDK.TIMEOUT;
                aFe1ySDKPollFirst.e = aFd1cSDK;
                aFe1wSDK.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AFe1wSDK.unregisterClient(aFe1ySDKPollFirst, aFd1cSDK, aFe1wSDK);
                    }
                });
            } catch (InterruptedException unused2) {
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "task was interrupted: " + aFe1ySDKPollFirst, false, 4, null);
                final AFd1cSDK aFd1cSDK2 = AFd1cSDK.TIMEOUT;
                aFe1ySDKPollFirst.e = aFd1cSDK2;
                aFe1wSDK.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AFe1wSDK.unregisterClient(aFe1ySDKPollFirst, aFd1cSDK2, aFe1wSDK);
                    }
                });
            } catch (Throwable unused3) {
                aFe1sSDK.cancel();
                final AFd1cSDK aFd1cSDK3 = AFd1cSDK.FAILURE;
                aFe1wSDK.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AFe1wSDK.unregisterClient(aFe1ySDKPollFirst, aFd1cSDK3, aFe1wSDK);
                    }
                });
            }
        }
    }

    private final AFa1ySDK registerClient(AFe1ySDK<?> aFe1ySDK) {
        boolean zAdd;
        AFa1ySDK aFa1ySDK;
        synchronized (this.f7676i) {
            if (this.f7678w.contains(aFe1ySDK)) {
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "tried to add already running task: " + aFe1ySDK, false, 4, null);
                return AFa1ySDK.Duplicate;
            }
            if (!this.f7676i.contains(aFe1ySDK) && !this.f7675e.contains(aFe1ySDK)) {
                for (AFe1zSDK aFe1zSDK : aFe1ySDK.AFKeystoreWrapper) {
                    if (this.force.contains(aFe1zSDK)) {
                        Intrinsics.checkNotNullParameter(aFe1zSDK, "");
                        aFe1ySDK.AFLogger.add(aFe1zSDK);
                    }
                }
                if (this.f7674d.containsAll(aFe1ySDK.AFLogger)) {
                    zAdd = this.f7676i.add(aFe1ySDK);
                } else {
                    zAdd = this.f7675e.add(aFe1ySDK);
                    if (zAdd) {
                        AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "new task was blocked: " + aFe1ySDK, false, 4, null);
                        aFe1ySDK.mo9534w();
                    }
                }
                if (zAdd) {
                    this.f7676i.addAll(this.f7677v);
                    this.f7677v.clear();
                    aFa1ySDK = AFa1ySDK.Admitted;
                } else {
                    AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "task not added, it's already in the queue: " + aFe1ySDK, false, 4, null);
                    aFa1ySDK = AFa1ySDK.Skipped;
                }
                return aFa1ySDK;
            }
            AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "tried to add already scheduled task: " + aFe1ySDK, false, 4, null);
            return AFa1ySDK.Duplicate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterClient(AFe1wSDK aFe1wSDK, AFe1ySDK aFe1ySDK) {
        int i10 = AFa1uSDK.AFKeystoreWrapper[aFe1wSDK.registerClient(aFe1ySDK).ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                AFLoggerBase.w$default(AFLogger.INSTANCE, LogTag.QUEUE, "QUEUE: tried to add already pending task: " + aFe1ySDK, false, 4, null);
                return;
            }
            if (i10 != 3) {
                throw new C13944l();
            }
            aFe1wSDK.force.add(aFe1ySDK.unregisterClient);
            AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "new task added: " + aFe1ySDK, false, 4, null);
            Iterator<AFe1vSDK> it = aFe1wSDK.unregisterClient.iterator();
            while (it.hasNext()) {
                it.next().mo9495d(aFe1ySDK);
            }
            aFe1wSDK.AFKeystoreWrapper.submit(new RunnableC1750i0(aFe1wSDK));
            synchronized (aFe1wSDK.f7676i) {
                try {
                    for (int size = (aFe1wSDK.f7676i.size() + aFe1wSDK.f7675e.size()) - 40; size > 0; size--) {
                        boolean zIsEmpty = aFe1wSDK.f7675e.isEmpty();
                        boolean zIsEmpty2 = aFe1wSDK.f7676i.isEmpty();
                        if (!zIsEmpty2 && !zIsEmpty) {
                            AFe1ySDK<?> aFe1ySDKFirst = aFe1wSDK.f7676i.first();
                            AFe1ySDK<?> aFe1ySDKFirst2 = aFe1wSDK.f7675e.first();
                            Intrinsics.checkNotNull(aFe1ySDKFirst2);
                            if (aFe1ySDKFirst.compareTo(aFe1ySDKFirst2) > 0) {
                                aFe1wSDK.m9539d(aFe1wSDK.f7676i);
                            } else {
                                aFe1wSDK.m9539d(aFe1wSDK.f7675e);
                            }
                        } else if (!zIsEmpty2) {
                            aFe1wSDK.m9539d(aFe1wSDK.f7676i);
                        } else if (!zIsEmpty) {
                            aFe1wSDK.m9539d(aFe1wSDK.f7675e);
                        }
                    }
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9540d(@NotNull final AFe1ySDK<?> aFe1ySDK) {
        Intrinsics.checkNotNullParameter(aFe1ySDK, "");
        this.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.j0
            @Override // java.lang.Runnable
            public final void run() {
                AFe1wSDK.unregisterClient(this.f7855a, aFe1ySDK);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final void m9539d(NavigableSet<AFe1ySDK<?>> navigableSet) {
        AFe1ySDK<?> aFe1ySDKPollFirst = navigableSet.pollFirst();
        if (aFe1ySDKPollFirst == null) {
            return;
        }
        this.f7674d.add(aFe1ySDKPollFirst.unregisterClient);
        Iterator<AFe1vSDK> it = this.unregisterClient.iterator();
        while (it.hasNext()) {
            it.next().unregisterClient(aFe1ySDKPollFirst);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterClient(AFe1ySDK aFe1ySDK, AFd1cSDK aFd1cSDK, AFe1wSDK aFe1wSDK) {
        AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.QUEUE, "execution finished for " + aFe1ySDK + ", result: " + aFd1cSDK, false, 4, null);
        aFe1wSDK.f7678w.remove(aFe1ySDK);
        Iterator<AFe1vSDK> it = aFe1wSDK.unregisterClient.iterator();
        while (it.hasNext()) {
            it.next().AFKeystoreWrapper(aFe1ySDK, aFd1cSDK);
        }
        if (aFd1cSDK == AFd1cSDK.SUCCESS) {
            aFe1wSDK.f7674d.add(aFe1ySDK.unregisterClient);
            aFe1wSDK.unregisterClient();
            return;
        }
        if (aFe1ySDK.AFLogger()) {
            Intrinsics.checkNotNullParameter(aFe1ySDK, "");
            if ((aFe1ySDK instanceof AFf1sSDK) && ((AFf1sSDK) aFe1ySDK).unregisterClient == AFd1bSDK.ARS_VALIDATE) {
                return;
            }
            synchronized (aFe1wSDK.f7676i) {
                try {
                    aFe1wSDK.f7677v.add(aFe1ySDK);
                    Iterator<AFe1vSDK> it2 = aFe1wSDK.unregisterClient.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo9495d(aFe1ySDK);
                    }
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        aFe1wSDK.f7674d.add(aFe1ySDK.unregisterClient);
        aFe1wSDK.unregisterClient();
    }

    private final void unregisterClient() {
        synchronized (this.f7676i) {
            try {
                Iterator<AFe1ySDK<?>> it = this.f7675e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "");
                boolean z10 = false;
                while (it.hasNext()) {
                    AFe1ySDK<?> next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (this.f7674d.containsAll(next.AFLogger)) {
                        it.remove();
                        this.f7676i.add(next);
                        z10 = true;
                    }
                }
                if (z10) {
                    this.AFKeystoreWrapper.submit(new RunnableC1750i0(this));
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
