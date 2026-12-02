package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.material.snackbar.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2719a {

    /* JADX INFO: renamed from: e */
    public static C2719a f10601e;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Object f10602a = new Object();

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Handler f10603b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c */
    public c f10604c;

    /* JADX INFO: renamed from: d */
    public c f10605d;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            C2719a.this.m13427d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo13395a(int i10);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final WeakReference<b> f10607a;

        /* JADX INFO: renamed from: b */
        public int f10608b;

        /* JADX INFO: renamed from: c */
        public boolean f10609c;

        public c(int i10, b bVar) {
            this.f10607a = new WeakReference<>(bVar);
            this.f10608b = i10;
        }

        /* JADX INFO: renamed from: a */
        public boolean m13438a(b bVar) {
            return bVar != null && this.f10607a.get() == bVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2719a m13424c() {
        if (f10601e == null) {
            f10601e = new C2719a();
        }
        return f10601e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13425a(@NonNull c cVar, int i10) {
        b bVar = cVar.f10607a.get();
        if (bVar == null) {
            return false;
        }
        this.f10603b.removeCallbacksAndMessages(cVar);
        bVar.mo13395a(i10);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m13426b(b bVar, int i10) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    m13425a(this.f10604c, i10);
                } else if (m13430g(bVar)) {
                    m13425a(this.f10605d, i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13427d(@NonNull c cVar) {
        synchronized (this.f10602a) {
            try {
                if (this.f10604c == cVar || this.f10605d == cVar) {
                    m13425a(cVar, 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m13428e(b bVar) {
        boolean z10;
        synchronized (this.f10602a) {
            try {
                z10 = m13429f(bVar) || m13430g(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13429f(b bVar) {
        c cVar = this.f10604c;
        return cVar != null && cVar.m13438a(bVar);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m13430g(b bVar) {
        c cVar = this.f10605d;
        return cVar != null && cVar.m13438a(bVar);
    }

    /* JADX INFO: renamed from: h */
    public void m13431h(b bVar) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    this.f10604c = null;
                    if (this.f10605d != null) {
                        m13437n();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13432i(b bVar) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    m13435l(this.f10604c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m13433j(b bVar) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    c cVar = this.f10604c;
                    if (!cVar.f10609c) {
                        cVar.f10609c = true;
                        this.f10603b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m13434k(b bVar) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    c cVar = this.f10604c;
                    if (cVar.f10609c) {
                        cVar.f10609c = false;
                        m13435l(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m13435l(@NonNull c cVar) {
        int i10 = cVar.f10608b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.f10603b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f10603b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    /* JADX INFO: renamed from: m */
    public void m13436m(int i10, b bVar) {
        synchronized (this.f10602a) {
            try {
                if (m13429f(bVar)) {
                    c cVar = this.f10604c;
                    cVar.f10608b = i10;
                    this.f10603b.removeCallbacksAndMessages(cVar);
                    m13435l(this.f10604c);
                    return;
                }
                if (m13430g(bVar)) {
                    this.f10605d.f10608b = i10;
                } else {
                    this.f10605d = new c(i10, bVar);
                }
                c cVar2 = this.f10604c;
                if (cVar2 == null || !m13425a(cVar2, 4)) {
                    this.f10604c = null;
                    m13437n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m13437n() {
        c cVar = this.f10605d;
        if (cVar != null) {
            this.f10604c = cVar;
            this.f10605d = null;
            b bVar = cVar.f10607a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.f10604c = null;
            }
        }
    }
}
