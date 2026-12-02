package dj;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import p340ok.C9721q;

/* JADX INFO: renamed from: dj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3859e {

    /* JADX INFO: renamed from: a */
    public boolean f16201a;

    /* JADX INFO: renamed from: b */
    public final Handler f16202b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<e> f16203c;

    /* JADX INFO: renamed from: dj.e$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ e f16204a;

        public a(e eVar) {
            this.f16204a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3859e.this.f16203c.contains(this.f16204a)) {
                return;
            }
            C3859e.this.f16203c.add(this.f16204a);
        }
    }

    /* JADX INFO: renamed from: dj.e$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ e f16206a;

        public b(e eVar) {
            this.f16206a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (C3859e.this.f16203c.remove(this.f16206a)) {
            }
        }
    }

    /* JADX INFO: renamed from: dj.e$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f16208a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bundle f16209b;

        public c(int i10, Bundle bundle) {
            this.f16208a = i10;
            this.f16209b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = C3859e.this.f16203c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                e eVar = (e) obj;
                C9721q.m38948h("NotificationManager", "observer= " + eVar.getClass() + ". notificationId= " + this.f16208a + ".");
                eVar.mo15097R(this.f16208a, this.f16209b);
            }
        }
    }

    /* JADX INFO: renamed from: dj.e$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static final C3859e f16211a = new C3859e();
    }

    /* JADX INFO: renamed from: dj.e$e */
    public interface e {
        /* JADX INFO: renamed from: R */
        void mo15097R(int i10, Bundle bundle);
    }

    /* JADX INFO: renamed from: c */
    public static C3859e m19659c() {
        return d.f16211a;
    }

    /* JADX INFO: renamed from: b */
    public void m19660b(e eVar) {
        if (!this.f16201a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        this.f16202b.post(new a(eVar));
    }

    /* JADX INFO: renamed from: d */
    public void m19661d(Context context) {
        C9721q.m38948h("NotificationManager", "init:");
        this.f16201a = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m19662e(int i10, Bundle bundle) {
        this.f16202b.post(new c(i10, bundle));
    }

    /* JADX INFO: renamed from: f */
    public void m19663f(int i10, Bundle bundle) {
        if (!this.f16201a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        m19662e(i10, bundle);
    }

    /* JADX INFO: renamed from: g */
    public void m19664g(e eVar) {
        if (!this.f16201a) {
            throw new IllegalStateException("NotificationManager was not initialized");
        }
        this.f16202b.post(new b(eVar));
    }

    public C3859e() {
        this.f16202b = new Handler(Looper.getMainLooper());
        this.f16203c = new ArrayList<>();
    }
}
