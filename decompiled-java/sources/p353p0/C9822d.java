package p353p0;

import android.os.Build;
import android.util.CloseGuard;
import p549x2.C12778g;

/* JADX INFO: renamed from: p0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9822d {

    /* JADX INFO: renamed from: a */
    public final b f36971a;

    /* JADX INFO: renamed from: p0.d$a */
    public static final class a implements b {

        /* JADX INFO: renamed from: a */
        public final CloseGuard f36972a = new CloseGuard();

        @Override // p353p0.C9822d.b
        /* JADX INFO: renamed from: a */
        public void mo39273a(String str) {
            this.f36972a.open(str);
        }

        @Override // p353p0.C9822d.b
        /* JADX INFO: renamed from: b */
        public void mo39274b() {
            this.f36972a.warnIfOpen();
        }

        @Override // p353p0.C9822d.b
        public void close() {
            this.f36972a.close();
        }
    }

    /* JADX INFO: renamed from: p0.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo39273a(String str);

        /* JADX INFO: renamed from: b */
        void mo39274b();

        void close();
    }

    /* JADX INFO: renamed from: p0.d$c */
    public static final class c implements b {
        @Override // p353p0.C9822d.b
        /* JADX INFO: renamed from: a */
        public void mo39273a(String str) {
            C12778g.m48588h(str, "CloseMethodName must not be null.");
        }

        @Override // p353p0.C9822d.b
        /* JADX INFO: renamed from: b */
        public void mo39274b() {
        }

        @Override // p353p0.C9822d.b
        public void close() {
        }
    }

    public C9822d(b bVar) {
        this.f36971a = bVar;
    }

    /* JADX INFO: renamed from: b */
    public static C9822d m39269b() {
        return Build.VERSION.SDK_INT >= 30 ? new C9822d(new a()) : new C9822d(new c());
    }

    /* JADX INFO: renamed from: a */
    public void m39270a() {
        this.f36971a.close();
    }

    /* JADX INFO: renamed from: c */
    public void m39271c(String str) {
        this.f36971a.mo39273a(str);
    }

    /* JADX INFO: renamed from: d */
    public void m39272d() {
        this.f36971a.mo39274b();
    }
}
