package p445sw;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import mv.C8397f0;

/* JADX INFO: renamed from: sw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C11142i extends InterfaceC11138e.a {

    /* JADX INFO: renamed from: a */
    public final Executor f41231a;

    /* JADX INFO: renamed from: sw.i$a */
    public class a implements InterfaceC11138e<Object, InterfaceC11137d<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Type f41232a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Executor f41233b;

        public a(Type type, Executor executor) {
            this.f41232a = type;
            this.f41233b = executor;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: a */
        public Type mo21269a() {
            return this.f41232a;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC11137d<Object> mo21270b(InterfaceC11137d<Object> interfaceC11137d) {
            Executor executor = this.f41233b;
            return executor == null ? interfaceC11137d : new b(executor, interfaceC11137d);
        }
    }

    /* JADX INFO: renamed from: sw.i$b */
    public static final class b<T> implements InterfaceC11137d<T> {

        /* JADX INFO: renamed from: a */
        public final Executor f41235a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC11137d<T> f41236b;

        /* JADX INFO: renamed from: sw.i$b$a */
        public class a implements InterfaceC11139f<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC11139f f41237a;

            public a(InterfaceC11139f interfaceC11139f) {
                this.f41237a = interfaceC11139f;
            }

            /* JADX INFO: renamed from: d */
            public static /* synthetic */ void m43854d(a aVar, InterfaceC11139f interfaceC11139f, C11157x c11157x) {
                if (b.this.f41236b.mo21264m()) {
                    interfaceC11139f.mo654a(b.this, new IOException("Canceled"));
                } else {
                    interfaceC11139f.mo655b(b.this, c11157x);
                }
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: a */
            public void mo654a(InterfaceC11137d<T> interfaceC11137d, final Throwable th2) {
                Executor executor = b.this.f41235a;
                final InterfaceC11139f interfaceC11139f = this.f41237a;
                executor.execute(new Runnable() { // from class: sw.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC11139f.mo654a(C11142i.b.this, th2);
                    }
                });
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: b */
            public void mo655b(InterfaceC11137d<T> interfaceC11137d, final C11157x<T> c11157x) {
                Executor executor = b.this.f41235a;
                final InterfaceC11139f interfaceC11139f = this.f41237a;
                executor.execute(new Runnable() { // from class: sw.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        C11142i.b.a.m43854d(this.f41239a, interfaceC11139f, c11157x);
                    }
                });
            }
        }

        public b(Executor executor, InterfaceC11137d<T> interfaceC11137d) {
            this.f41235a = executor;
            this.f41236b = interfaceC11137d;
        }

        @Override // p445sw.InterfaceC11137d
        /* JADX INFO: renamed from: L */
        public void mo21261L(InterfaceC11139f<T> interfaceC11139f) {
            Objects.requireNonNull(interfaceC11139f, "callback == null");
            this.f41236b.mo21261L(new a(interfaceC11139f));
        }

        @Override // p445sw.InterfaceC11137d
        public void cancel() {
            this.f41236b.cancel();
        }

        @Override // p445sw.InterfaceC11137d
        /* JADX INFO: renamed from: h */
        public C8397f0 mo21262h() {
            return this.f41236b.mo21262h();
        }

        @Override // p445sw.InterfaceC11137d
        /* JADX INFO: renamed from: j */
        public C11157x<T> mo21263j() {
            return this.f41236b.mo21263j();
        }

        @Override // p445sw.InterfaceC11137d
        /* JADX INFO: renamed from: m */
        public boolean mo21264m() {
            return this.f41236b.mo21264m();
        }

        @Override // p445sw.InterfaceC11137d
        public InterfaceC11137d<T> clone() {
            return new b(this.f41235a, this.f41236b.clone());
        }
    }

    public C11142i(Executor executor) {
        this.f41231a = executor;
    }

    @Override // p445sw.InterfaceC11138e.a
    /* JADX INFO: renamed from: a */
    public InterfaceC11138e<?, ?> mo21268a(Type type, Annotation[] annotationArr, C11158y c11158y) {
        if (InterfaceC11138e.a.m43846c(type) != InterfaceC11137d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(C11136c0.m43830g(0, (ParameterizedType) type), C11136c0.m43835l(annotationArr, InterfaceC11132a0.class) ? null : this.f41231a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
