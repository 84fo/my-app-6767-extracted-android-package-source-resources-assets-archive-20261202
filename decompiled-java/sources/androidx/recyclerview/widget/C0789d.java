package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p551x4.InterfaceC12791b;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0789d<T> {

    /* JADX INFO: renamed from: h */
    public static final Executor f3487h = new c();

    /* JADX INFO: renamed from: a */
    public final InterfaceC12791b f3488a;

    /* JADX INFO: renamed from: b */
    public final C0788c<T> f3489b;

    /* JADX INFO: renamed from: c */
    public Executor f3490c;

    /* JADX INFO: renamed from: d */
    public final List<b<T>> f3491d;

    /* JADX INFO: renamed from: e */
    public List<T> f3492e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public List<T> f3493f;

    /* JADX INFO: renamed from: g */
    public int f3494g;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f3495a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f3496b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f3497c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Runnable f3498d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        public class C13989a extends C0792g.b {
            public C13989a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C0792g.b
            /* JADX INFO: renamed from: a */
            public boolean mo4612a(int i10, int i11) {
                Object obj = a.this.f3495a.get(i10);
                Object obj2 = a.this.f3496b.get(i11);
                if (obj != null && obj2 != null) {
                    return C0789d.this.f3489b.m4604b().mo4678a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C0792g.b
            /* JADX INFO: renamed from: b */
            public boolean mo4613b(int i10, int i11) {
                Object obj = a.this.f3495a.get(i10);
                Object obj2 = a.this.f3496b.get(i11);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return C0789d.this.f3489b.m4604b().mo4679b(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C0792g.b
            /* JADX INFO: renamed from: c */
            public Object mo4614c(int i10, int i11) {
                Object obj = a.this.f3495a.get(i10);
                Object obj2 = a.this.f3496b.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return C0789d.this.f3489b.m4604b().mo4680c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.C0792g.b
            /* JADX INFO: renamed from: d */
            public int mo4615d() {
                return a.this.f3496b.size();
            }

            @Override // androidx.recyclerview.widget.C0792g.b
            /* JADX INFO: renamed from: e */
            public int mo4616e() {
                return a.this.f3495a.size();
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0792g.e f3501a;

            public b(C0792g.e eVar) {
                this.f3501a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                C0789d c0789d = C0789d.this;
                if (c0789d.f3494g == aVar.f3497c) {
                    c0789d.m4608b(aVar.f3496b, this.f3501a, aVar.f3498d);
                }
            }
        }

        public a(List list, List list2, int i10, Runnable runnable) {
            this.f3495a = list;
            this.f3496b = list2;
            this.f3497c = i10;
            this.f3498d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0789d.this.f3490c.execute(new b(C0792g.m4661b(new C13989a())));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void m4617a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$c */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f3503a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f3503a.post(runnable);
        }
    }

    public C0789d(@NonNull RecyclerView.AbstractC0761h abstractC0761h, @NonNull C0792g.f<T> fVar) {
        this(new C0787b(abstractC0761h), new C0788c.a(fVar).m4606a());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<T> m4607a() {
        return this.f3493f;
    }

    /* JADX INFO: renamed from: b */
    public void m4608b(@NonNull List<T> list, @NonNull C0792g.e eVar, Runnable runnable) {
        List<T> list2 = this.f3493f;
        this.f3492e = list;
        this.f3493f = Collections.unmodifiableList(list);
        eVar.m4674c(this.f3488a);
        m4609c(list2, runnable);
    }

    /* JADX INFO: renamed from: c */
    public final void m4609c(@NonNull List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f3491d.iterator();
        while (it.hasNext()) {
            it.next().m4617a(list, this.f3493f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4610d(List<T> list) {
        m4611e(list, null);
    }

    /* JADX INFO: renamed from: e */
    public void m4611e(List<T> list, Runnable runnable) {
        int i10 = this.f3494g + 1;
        this.f3494g = i10;
        List<T> list2 = this.f3492e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f3493f;
        if (list == null) {
            int size = list2.size();
            this.f3492e = null;
            this.f3493f = Collections.EMPTY_LIST;
            this.f3488a.mo4600b(0, size);
            m4609c(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f3489b.m4603a().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f3492e = list;
        this.f3493f = Collections.unmodifiableList(list);
        this.f3488a.mo4599a(0, list.size());
        m4609c(list3, runnable);
    }

    public C0789d(@NonNull InterfaceC12791b interfaceC12791b, @NonNull C0788c<T> c0788c) {
        this.f3491d = new CopyOnWriteArrayList();
        this.f3493f = Collections.EMPTY_LIST;
        this.f3488a = interfaceC12791b;
        this.f3489b = c0788c;
        if (c0788c.m4605c() != null) {
            this.f3490c = c0788c.m4605c();
        } else {
            this.f3490c = f3487h;
        }
    }
}
