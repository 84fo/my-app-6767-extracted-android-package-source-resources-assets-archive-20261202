package p491uw;

import hn.AbstractC6234h;
import hn.C6249w;
import hn.InterfaceC6238l;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import p445sw.C11158y;
import p445sw.InterfaceC11141h;

/* JADX INFO: renamed from: uw.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C11946a extends InterfaceC11141h.a {

    /* JADX INFO: renamed from: a */
    public final C6249w f43853a;

    /* JADX INFO: renamed from: b */
    public final boolean f43854b;

    /* JADX INFO: renamed from: c */
    public final boolean f43855c;

    /* JADX INFO: renamed from: d */
    public final boolean f43856d;

    /* JADX INFO: renamed from: e */
    public final boolean f43857e;

    public C11946a(C6249w c6249w, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f43853a = c6249w;
        this.f43854b = z10;
        this.f43855c = z11;
        this.f43856d = z12;
        this.f43857e = z13;
    }

    /* JADX INFO: renamed from: f */
    public static C11946a m46347f(C6249w c6249w) {
        if (c6249w != null) {
            return new C11946a(c6249w, false, false, false, false);
        }
        throw new NullPointerException("moshi == null");
    }

    /* JADX INFO: renamed from: g */
    public static Set<? extends Annotation> m46348g(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(InterfaceC6238l.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.EMPTY_SET;
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: c */
    public InterfaceC11141h<?, AbstractC8399g0> mo43812c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C11158y c11158y) {
        AbstractC6234h abstractC6234hM27073e = this.f43853a.m27073e(type, m46348g(annotationArr));
        if (this.f43854b) {
            abstractC6234hM27073e = abstractC6234hM27073e.lenient();
        }
        if (this.f43855c) {
            abstractC6234hM27073e = abstractC6234hM27073e.failOnUnknown();
        }
        if (this.f43856d) {
            abstractC6234hM27073e = abstractC6234hM27073e.serializeNulls();
        }
        return new C11947b(abstractC6234hM27073e, this.f43857e);
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: d */
    public InterfaceC11141h<AbstractC8403i0, ?> mo43813d(Type type, Annotation[] annotationArr, C11158y c11158y) {
        AbstractC6234h abstractC6234hM27073e = this.f43853a.m27073e(type, m46348g(annotationArr));
        if (this.f43854b) {
            abstractC6234hM27073e = abstractC6234hM27073e.lenient();
        }
        if (this.f43855c) {
            abstractC6234hM27073e = abstractC6234hM27073e.failOnUnknown();
        }
        if (this.f43856d) {
            abstractC6234hM27073e = abstractC6234hM27073e.serializeNulls();
        }
        return new C11948c(abstractC6234hM27073e);
    }
}
