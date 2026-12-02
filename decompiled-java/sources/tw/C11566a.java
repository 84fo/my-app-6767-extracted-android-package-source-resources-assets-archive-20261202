package tw;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import p272lg.C7548f;
import p445sw.C11158y;
import p445sw.InterfaceC11141h;
import sg.C10991a;

/* JADX INFO: renamed from: tw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11566a extends InterfaceC11141h.a {

    /* JADX INFO: renamed from: a */
    public final C7548f f42357a;

    /* JADX INFO: renamed from: b */
    public final boolean f42358b;

    public C11566a(C7548f c7548f, boolean z10) {
        this.f42357a = c7548f;
        this.f42358b = z10;
    }

    /* JADX INFO: renamed from: f */
    public static C11566a m44961f() {
        return m44962g(new C7548f());
    }

    /* JADX INFO: renamed from: g */
    public static C11566a m44962g(C7548f c7548f) {
        if (c7548f != null) {
            return new C11566a(c7548f, false);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: c */
    public InterfaceC11141h<?, AbstractC8399g0> mo43812c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C11158y c11158y) {
        return new C11567b(this.f42357a, this.f42357a.m31298m(C10991a.m43299b(type)), this.f42358b);
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: d */
    public InterfaceC11141h<AbstractC8403i0, ?> mo43813d(Type type, Annotation[] annotationArr, C11158y c11158y) {
        return new C11568c(this.f42357a, this.f42357a.m31298m(C10991a.m43299b(type)));
    }
}
