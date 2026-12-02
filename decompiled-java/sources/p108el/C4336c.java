package p108el;

import android.os.Handler;
import android.os.Looper;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import p445sw.C11158y;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11138e;

/* JADX INFO: renamed from: el.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4336c extends InterfaceC11138e.a {

    /* JADX INFO: renamed from: a */
    public Executor f17803a;

    /* JADX INFO: renamed from: el.c$a */
    public class a implements InterfaceC11138e<Object, InterfaceC11137d<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Type f17804a;

        public a(Type type) {
            this.f17804a = type;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: a */
        public Type mo21269a() {
            return this.f17804a;
        }

        @Override // p445sw.InterfaceC11138e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC11137d<Object> mo21270b(InterfaceC11137d<Object> interfaceC11137d) {
            return new C4335b(C4336c.this.f17803a, interfaceC11137d);
        }
    }

    /* JADX INFO: renamed from: el.c$b */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f17806a;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f17806a.post(runnable);
        }

        public b() {
            this.f17806a = new Handler(Looper.getMainLooper());
        }
    }

    public C4336c(Executor executor) {
        this.f17803a = executor;
    }

    /* JADX INFO: renamed from: e */
    public static C4336c m21267e() {
        return new C4336c(new b());
    }

    @Override // p445sw.InterfaceC11138e.a
    /* JADX INFO: renamed from: a */
    public InterfaceC11138e<?, ?> mo21268a(Type type, Annotation[] annotationArr, C11158y c11158y) {
        if (InterfaceC11138e.a.m43846c(type) != InterfaceC11137d.class) {
            return null;
        }
        return new a(InterfaceC11138e.a.m43845b(0, (ParameterizedType) type));
    }
}
