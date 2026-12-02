package p108el;

import java.io.IOException;
import java.util.concurrent.Executor;
import mv.C8397f0;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11139f;

/* JADX INFO: renamed from: el.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4335b<T> implements InterfaceC11137d<T> {

    /* JADX INFO: renamed from: a */
    public final Executor f17794a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC11137d<T> f17795b;

    /* JADX INFO: renamed from: el.b$a */
    public class a implements InterfaceC11139f<T> {

        /* JADX INFO: renamed from: a */
        public InterfaceC11139f<T> f17796a;

        /* JADX INFO: renamed from: b */
        public boolean f17797b;

        /* JADX INFO: renamed from: el.b$a$a, reason: collision with other inner class name */
        public class RunnableC14058a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11157x f17799a;

            public RunnableC14058a(C11157x c11157x) {
                this.f17799a = c11157x;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C4335b.this.f17795b.mo21264m()) {
                    a.this.f17796a.mo654a(C4335b.this, new IOException("Canceled"));
                } else {
                    a.this.f17796a.mo655b(C4335b.this, this.f17799a);
                }
            }
        }

        /* JADX INFO: renamed from: el.b$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Throwable f17801a;

            public b(Throwable th2) {
                this.f17801a = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f17796a.mo654a(C4335b.this, this.f17801a);
            }
        }

        public a(C4335b c4335b, InterfaceC11139f<T> interfaceC11139f) {
            this(interfaceC11139f, false);
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<T> interfaceC11137d, Throwable th2) {
            C4335b.this.f17794a.execute(new b(th2));
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<T> interfaceC11137d, C11157x<T> c11157x) {
            if (c11157x.m43924b() != 403 || c11157x.m43926f().m34572a("X-CSRF-TOKEN") == null || this.f17797b) {
                C4335b.this.f17794a.execute(new RunnableC14058a(c11157x));
            } else {
                C4335b.this.f17795b.clone().mo21261L(new a(this.f17796a, true));
            }
        }

        public a(InterfaceC11139f<T> interfaceC11139f, boolean z10) {
            this.f17796a = interfaceC11139f;
            this.f17797b = z10;
        }
    }

    public C4335b(Executor executor, InterfaceC11137d<T> interfaceC11137d) {
        this.f17794a = executor;
        this.f17795b = interfaceC11137d;
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: L */
    public void mo21261L(InterfaceC11139f<T> interfaceC11139f) {
        if (interfaceC11139f == null) {
            throw new NullPointerException("callback == null");
        }
        this.f17795b.mo21261L(new a(this, interfaceC11139f));
    }

    @Override // p445sw.InterfaceC11137d
    public void cancel() {
        this.f17795b.cancel();
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: h */
    public C8397f0 mo21262h() {
        return this.f17795b.mo21262h();
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: j */
    public C11157x<T> mo21263j() {
        C11157x<T> c11157xMo21263j = this.f17795b.mo21263j();
        return (c11157xMo21263j.m43924b() != 403 || c11157xMo21263j.m43926f().m34572a("X-CSRF-TOKEN") == null) ? c11157xMo21263j : this.f17795b.clone().mo21263j();
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: m */
    public boolean mo21264m() {
        return this.f17795b.mo21264m();
    }

    @Override // p445sw.InterfaceC11137d
    public InterfaceC11137d<T> clone() {
        return new C4335b(this.f17794a, this.f17795b.clone());
    }
}
