package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p046cb.HandlerC1530j;
import p268l9.AbstractC7487h;
import p268l9.AbstractC7490k;
import p268l9.InterfaceC7492m;
import p268l9.InterfaceC7495p;
import p268l9.InterfaceC7496q;
import p291m9.C7935j1;
import p291m9.C7968u1;
import p291m9.C7971v1;
import p291m9.C7974w1;
import p329o9.C9177s;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends InterfaceC7495p> extends AbstractC7490k<R> {

    /* JADX INFO: renamed from: n */
    public static final ThreadLocal f7986n = new C7968u1();

    /* JADX INFO: renamed from: a */
    public final Object f7987a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final HandlerC1805a f7988b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final WeakReference f7989c;

    /* JADX INFO: renamed from: d */
    public final CountDownLatch f7990d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f7991e;

    /* JADX INFO: renamed from: f */
    public InterfaceC7496q f7992f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference f7993g;

    /* JADX INFO: renamed from: h */
    public InterfaceC7495p f7994h;

    /* JADX INFO: renamed from: i */
    public Status f7995i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f7996j;

    /* JADX INFO: renamed from: k */
    public boolean f7997k;

    /* JADX INFO: renamed from: l */
    public boolean f7998l;

    /* JADX INFO: renamed from: m */
    public boolean f7999m;

    @KeepName
    private C7974w1 resultGuardian;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    public static class HandlerC1805a<R extends InterfaceC7495p> extends HandlerC1530j {
        public HandlerC1805a(@NonNull Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final void m9762a(@NonNull InterfaceC7496q interfaceC7496q, @NonNull InterfaceC7495p interfaceC7495p) {
            ThreadLocal threadLocal = BasePendingResult.f7986n;
            sendMessage(obtainMessage(1, new Pair((InterfaceC7496q) C9177s.m37507l(interfaceC7496q), interfaceC7495p)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((BasePendingResult) message.obj).m9756f(Status.f7978n);
                    return;
                }
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i10, new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            InterfaceC7496q interfaceC7496q = (InterfaceC7496q) pair.first;
            InterfaceC7495p interfaceC7495p = (InterfaceC7495p) pair.second;
            try {
                interfaceC7496q.m31235a(interfaceC7495p);
            } catch (RuntimeException e10) {
                BasePendingResult.m9752m(interfaceC7495p);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.f7987a = new Object();
        this.f7990d = new CountDownLatch(1);
        this.f7991e = new ArrayList();
        this.f7993g = new AtomicReference();
        this.f7999m = false;
        this.f7988b = new HandlerC1805a(Looper.getMainLooper());
        this.f7989c = new WeakReference(null);
    }

    /* JADX INFO: renamed from: m */
    public static void m9752m(InterfaceC7495p interfaceC7495p) {
        if (interfaceC7495p instanceof InterfaceC7492m) {
            try {
                ((InterfaceC7492m) interfaceC7495p).mo31233a();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(interfaceC7495p)), e10);
            }
        }
    }

    @Override // p268l9.AbstractC7490k
    /* JADX INFO: renamed from: c */
    public final void mo9753c(@NonNull AbstractC7490k.a aVar) {
        C9177s.m37497b(aVar != null, "Callback cannot be null.");
        synchronized (this.f7987a) {
            try {
                if (m9757g()) {
                    aVar.mo31230a(this.f7995i);
                } else {
                    this.f7991e.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p268l9.AbstractC7490k
    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: d */
    public final R mo9754d(long j10, @NonNull TimeUnit timeUnit) {
        if (j10 > 0) {
            C9177s.m37506k("await must not be called on the UI thread when time is greater than zero.");
        }
        C9177s.m37512q(!this.f7996j, "Result has already been consumed.");
        C9177s.m37512q(true, "Cannot await if then() has been called.");
        try {
            if (!this.f7990d.await(j10, timeUnit)) {
                m9756f(Status.f7978n);
            }
        } catch (InterruptedException unused) {
            m9756f(Status.f7976l);
        }
        C9177s.m37512q(m9757g(), "Result is not ready.");
        return (R) m9759i();
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public abstract R mo9755e(@NonNull Status status);

    @Deprecated
    /* JADX INFO: renamed from: f */
    public final void m9756f(@NonNull Status status) {
        synchronized (this.f7987a) {
            try {
                if (!m9757g()) {
                    m9758h(mo9755e(status));
                    this.f7998l = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9757g() {
        return this.f7990d.getCount() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m9758h(@NonNull R r10) {
        synchronized (this.f7987a) {
            try {
                if (this.f7998l || this.f7997k) {
                    m9752m(r10);
                    return;
                }
                m9757g();
                C9177s.m37512q(!m9757g(), "Results have already been set");
                C9177s.m37512q(!this.f7996j, "Result has already been consumed");
                m9760j(r10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC7495p m9759i() {
        InterfaceC7495p interfaceC7495p;
        synchronized (this.f7987a) {
            C9177s.m37512q(!this.f7996j, "Result has already been consumed.");
            C9177s.m37512q(m9757g(), "Result is not ready.");
            interfaceC7495p = this.f7994h;
            this.f7994h = null;
            this.f7992f = null;
            this.f7996j = true;
        }
        if (((C7935j1) this.f7993g.getAndSet(null)) == null) {
            return (InterfaceC7495p) C9177s.m37507l(interfaceC7495p);
        }
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m9760j(InterfaceC7495p interfaceC7495p) {
        this.f7994h = interfaceC7495p;
        this.f7995i = interfaceC7495p.mo9750n();
        this.f7990d.countDown();
        C7971v1 c7971v1 = null;
        if (this.f7997k) {
            this.f7992f = null;
        } else {
            InterfaceC7496q interfaceC7496q = this.f7992f;
            if (interfaceC7496q != null) {
                this.f7988b.removeMessages(2);
                this.f7988b.m9762a(interfaceC7496q, m9759i());
            } else if (this.f7994h instanceof InterfaceC7492m) {
                this.resultGuardian = new C7974w1(this, c7971v1);
            }
        }
        ArrayList arrayList = this.f7991e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC7490k.a) arrayList.get(i10)).mo31230a(this.f7995i);
        }
        this.f7991e.clear();
    }

    /* JADX INFO: renamed from: l */
    public final void m9761l() {
        boolean z10 = true;
        if (!this.f7999m && !((Boolean) f7986n.get()).booleanValue()) {
            z10 = false;
        }
        this.f7999m = z10;
    }

    public BasePendingResult(AbstractC7487h abstractC7487h) {
        this.f7987a = new Object();
        this.f7990d = new CountDownLatch(1);
        this.f7991e = new ArrayList();
        this.f7993g = new AtomicReference();
        this.f7999m = false;
        this.f7988b = new HandlerC1805a(abstractC7487h != null ? abstractC7487h.mo31227c() : Looper.getMainLooper());
        this.f7989c = new WeakReference(abstractC7487h);
    }
}
