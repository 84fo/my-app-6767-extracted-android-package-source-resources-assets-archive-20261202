package p445sw;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: sw.g */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class C11140g extends InterfaceC11138e.a {

    /* JADX INFO: renamed from: sw.g$a */
    @IgnoreJRERequirement
    public static final class a<R> implements InterfaceC11138e<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a */
        public final Type f41224a;

        /* JADX INFO: renamed from: sw.g$a$a, reason: collision with other inner class name */
        @IgnoreJRERequirement
        public class C14222a implements InterfaceC11139f<R> {

            /* JADX INFO: renamed from: a */
            public final CompletableFuture<R> f41225a;

            public C14222a(CompletableFuture<R> completableFuture) {
                this.f41225a = completableFuture;
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: a */
            public void mo654a(InterfaceC11137d<R> interfaceC11137d, Throwable th2) {
                this.f41225a.completeExceptionally(th2);
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: b */
            public void mo655b(InterfaceC11137d<R> interfaceC11137d, C11157x<R> c11157x) {
                if (c11157x.m43927g()) {
                    this.f41225a.complete(c11157x.m43923a());
                } else {
                    this.f41225a.completeExceptionally(new C11146m(c11157x));
                }
            }
        }

        public a(Type type) {
            this.f41224a = type;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: a */
        public Type mo21269a() {
            return this.f41224a;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> mo21270b(InterfaceC11137d<R> interfaceC11137d) {
            b bVar = new b(interfaceC11137d);
            interfaceC11137d.mo21261L(new C14222a(bVar));
            return bVar;
        }
    }

    /* JADX INFO: renamed from: sw.g$b */
    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC11137d<?> f41227a;

        public b(InterfaceC11137d<?> interfaceC11137d) {
            this.f41227a = interfaceC11137d;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            if (z10) {
                this.f41227a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* JADX INFO: renamed from: sw.g$c */
    @IgnoreJRERequirement
    public static final class c<R> implements InterfaceC11138e<R, CompletableFuture<C11157x<R>>> {

        /* JADX INFO: renamed from: a */
        public final Type f41228a;

        /* JADX INFO: renamed from: sw.g$c$a */
        @IgnoreJRERequirement
        public class a implements InterfaceC11139f<R> {

            /* JADX INFO: renamed from: a */
            public final CompletableFuture<C11157x<R>> f41229a;

            public a(CompletableFuture<C11157x<R>> completableFuture) {
                this.f41229a = completableFuture;
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: a */
            public void mo654a(InterfaceC11137d<R> interfaceC11137d, Throwable th2) {
                this.f41229a.completeExceptionally(th2);
            }

            @Override // p445sw.InterfaceC11139f
            /* JADX INFO: renamed from: b */
            public void mo655b(InterfaceC11137d<R> interfaceC11137d, C11157x<R> c11157x) {
                this.f41229a.complete(c11157x);
            }
        }

        public c(Type type) {
            this.f41228a = type;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: a */
        public Type mo21269a() {
            return this.f41228a;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<C11157x<R>> mo21270b(InterfaceC11137d<R> interfaceC11137d) {
            b bVar = new b(interfaceC11137d);
            interfaceC11137d.mo21261L(new a(bVar));
            return bVar;
        }
    }

    @Override // p445sw.InterfaceC11138e.a
    /* JADX INFO: renamed from: a */
    public InterfaceC11138e<?, ?> mo21268a(Type type, Annotation[] annotationArr, C11158y c11158y) {
        if (InterfaceC11138e.a.m43846c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeM43845b = InterfaceC11138e.a.m43845b(0, (ParameterizedType) type);
        if (InterfaceC11138e.a.m43846c(typeM43845b) != C11157x.class) {
            return new a(typeM43845b);
        }
        if (typeM43845b instanceof ParameterizedType) {
            return new c(InterfaceC11138e.a.m43845b(0, (ParameterizedType) typeM43845b));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
