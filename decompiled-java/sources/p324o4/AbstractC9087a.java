package p324o4;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p467u2.C11590m;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9087a<D> extends C9088b<D> {

    /* JADX INFO: renamed from: i */
    public Executor f34582i;

    /* JADX INFO: renamed from: j */
    public volatile AbstractC9087a<D>.a f34583j;

    /* JADX INFO: renamed from: k */
    public volatile AbstractC9087a<D>.a f34584k;

    /* JADX INFO: renamed from: l */
    public long f34585l;

    /* JADX INFO: renamed from: m */
    public long f34586m;

    /* JADX INFO: renamed from: n */
    public Handler f34587n;

    /* JADX INFO: renamed from: o4.a$a */
    public final class a extends AbstractC9089c<D> implements Runnable {

        /* JADX INFO: renamed from: f */
        public boolean f34588f;

        public a() {
        }

        @Override // p324o4.AbstractC9089c
        /* JADX INFO: renamed from: b */
        public D mo37158b() {
            try {
                return (D) AbstractC9087a.this.m37151E();
            } catch (C11590m e10) {
                if (m37184f()) {
                    return null;
                }
                throw e10;
            }
        }

        @Override // p324o4.AbstractC9089c
        /* JADX INFO: renamed from: g */
        public void mo37159g(D d10) {
            AbstractC9087a.this.m37156y(this, d10);
        }

        @Override // p324o4.AbstractC9089c
        /* JADX INFO: renamed from: h */
        public void mo37160h(D d10) {
            AbstractC9087a.this.m37157z(this, d10);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f34588f = false;
            AbstractC9087a.this.m37148A();
        }
    }

    public AbstractC9087a(@NonNull Context context) {
        super(context);
        this.f34586m = -10000L;
    }

    /* JADX INFO: renamed from: A */
    public void m37148A() {
        if (this.f34584k != null || this.f34583j == null) {
            return;
        }
        if (this.f34583j.f34588f) {
            this.f34583j.f34588f = false;
            this.f34587n.removeCallbacks(this.f34583j);
        }
        if (this.f34585l > 0 && SystemClock.uptimeMillis() < this.f34586m + this.f34585l) {
            this.f34583j.f34588f = true;
            this.f34587n.postAtTime(this.f34583j, this.f34586m + this.f34585l);
        } else {
            if (this.f34582i == null) {
                this.f34582i = m37149B();
            }
            this.f34583j.m37182c(this.f34582i);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: B */
    public Executor m37149B() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    /* JADX INFO: renamed from: C */
    public abstract D mo20482C();

    /* JADX INFO: renamed from: D */
    public void m37150D(D d10) {
    }

    /* JADX INFO: renamed from: E */
    public D m37151E() {
        return mo20482C();
    }

    @Override // p324o4.C9088b
    @Deprecated
    /* JADX INFO: renamed from: g */
    public void mo37152g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.mo37152g(str, fileDescriptor, printWriter, strArr);
        if (this.f34583j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f34583j);
            printWriter.print(" waiting=");
            printWriter.println(this.f34583j.f34588f);
        }
        if (this.f34584k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f34584k);
            printWriter.print(" waiting=");
            printWriter.println(this.f34584k.f34588f);
        }
        if (this.f34585l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.f34585l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.f34586m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.f34586m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // p324o4.C9088b
    /* JADX INFO: renamed from: l */
    public boolean mo37153l() {
        if (this.f34583j == null) {
            return false;
        }
        if (!m37169j()) {
            m37171m();
        }
        if (this.f34584k != null) {
            if (this.f34583j.f34588f) {
                this.f34583j.f34588f = false;
                this.f34587n.removeCallbacks(this.f34583j);
            }
            this.f34583j = null;
            return false;
        }
        if (this.f34583j.f34588f) {
            this.f34583j.f34588f = false;
            this.f34587n.removeCallbacks(this.f34583j);
            this.f34583j = null;
            return false;
        }
        boolean zM37181a = this.f34583j.m37181a(false);
        if (zM37181a) {
            this.f34584k = this.f34583j;
            m37155x();
        }
        this.f34583j = null;
        return zM37181a;
    }

    @Override // p324o4.C9088b
    /* JADX INFO: renamed from: n */
    public void mo37154n() {
        super.mo37154n();
        m37162b();
        this.f34583j = new a();
        m37148A();
    }

    /* JADX INFO: renamed from: x */
    public void m37155x() {
    }

    /* JADX INFO: renamed from: y */
    public void m37156y(AbstractC9087a<D>.a aVar, D d10) {
        m37150D(d10);
        if (this.f34584k == aVar) {
            m37176t();
            this.f34586m = SystemClock.uptimeMillis();
            this.f34584k = null;
            m37165e();
            m37148A();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m37157z(AbstractC9087a<D>.a aVar, D d10) {
        if (this.f34583j != aVar) {
            m37156y(aVar, d10);
            return;
        }
        if (m37168i()) {
            m37150D(d10);
            return;
        }
        m37163c();
        this.f34586m = SystemClock.uptimeMillis();
        this.f34583j = null;
        m37166f(d10);
    }
}
