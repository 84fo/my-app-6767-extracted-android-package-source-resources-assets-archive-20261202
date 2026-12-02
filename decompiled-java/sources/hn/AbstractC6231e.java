package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: hn.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6231e<C extends Collection<T>, T> extends AbstractC6234h<C> {

    /* JADX INFO: renamed from: b */
    public static final AbstractC6234h.e f23745b = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<T> f23746a;

    /* JADX INFO: renamed from: hn.e$a */
    public class a implements AbstractC6234h.e {
        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
            Class<?> clsM26928g = C6227a0.m26928g(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsM26928g == List.class || clsM26928g == Collection.class) {
                return AbstractC6231e.m26941b(type, c6249w).nullSafe();
            }
            if (clsM26928g == Set.class) {
                return AbstractC6231e.m26942d(type, c6249w).nullSafe();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: hn.e$b */
    public class b extends AbstractC6231e<Collection<T>, T> {
        public b(AbstractC6234h abstractC6234h) {
            super(abstractC6234h, null);
        }

        @Override // hn.AbstractC6231e
        /* JADX INFO: renamed from: c */
        public Collection<T> mo26944c() {
            return new ArrayList();
        }

        @Override // hn.AbstractC6234h
        public /* bridge */ /* synthetic */ Object fromJson(AbstractC6239m abstractC6239m) {
            return super.m26943a(abstractC6239m);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // hn.AbstractC6234h
        public /* bridge */ /* synthetic */ void toJson(AbstractC6246t abstractC6246t, Object obj) {
            super.m26945e(abstractC6246t, (Collection) obj);
        }
    }

    /* JADX INFO: renamed from: hn.e$c */
    public class c extends AbstractC6231e<Set<T>, T> {
        public c(AbstractC6234h abstractC6234h) {
            super(abstractC6234h, null);
        }

        @Override // hn.AbstractC6231e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Set<T> mo26944c() {
            return new LinkedHashSet();
        }

        @Override // hn.AbstractC6234h
        public /* bridge */ /* synthetic */ Object fromJson(AbstractC6239m abstractC6239m) {
            return super.m26943a(abstractC6239m);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // hn.AbstractC6234h
        public /* bridge */ /* synthetic */ void toJson(AbstractC6246t abstractC6246t, Object obj) {
            super.m26945e(abstractC6246t, (Collection) obj);
        }
    }

    public /* synthetic */ AbstractC6231e(AbstractC6234h abstractC6234h, a aVar) {
        this(abstractC6234h);
    }

    /* JADX INFO: renamed from: b */
    public static <T> AbstractC6234h<Collection<T>> m26941b(Type type, C6249w c6249w) {
        return new b(c6249w.m27072d(C6227a0.m26924c(type, Collection.class)));
    }

    /* JADX INFO: renamed from: d */
    public static <T> AbstractC6234h<Set<T>> m26942d(Type type, C6249w c6249w) {
        return new c(c6249w.m27072d(C6227a0.m26924c(type, Collection.class)));
    }

    /* JADX INFO: renamed from: a */
    public C m26943a(AbstractC6239m abstractC6239m) {
        C c10 = (C) mo26944c();
        abstractC6239m.mo26958a();
        while (abstractC6239m.mo26963f()) {
            c10.add(this.f23746a.fromJson(abstractC6239m));
        }
        abstractC6239m.mo26960c();
        return c10;
    }

    /* JADX INFO: renamed from: c */
    public abstract C mo26944c();

    /* JADX INFO: renamed from: e */
    public void m26945e(AbstractC6246t abstractC6246t, C c10) {
        abstractC6246t.mo27004a();
        Iterator it = c10.iterator();
        while (it.hasNext()) {
            this.f23746a.toJson(abstractC6246t, (T) it.next());
        }
        abstractC6246t.mo27008e();
    }

    public String toString() {
        return this.f23746a + ".collection()";
    }

    public AbstractC6231e(AbstractC6234h<T> abstractC6234h) {
        this.f23746a = abstractC6234h;
    }
}
