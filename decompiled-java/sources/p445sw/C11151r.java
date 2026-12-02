package p445sw;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import mv.AbstractC8403i0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: sw.r */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class C11151r extends InterfaceC11141h.a {

    /* JADX INFO: renamed from: sw.r$a */
    @IgnoreJRERequirement
    public static final class a<T> implements InterfaceC11141h<AbstractC8403i0, Optional<T>> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC11141h<AbstractC8403i0, T> f41289a;

        public a(InterfaceC11141h<AbstractC8403i0, T> interfaceC11141h) {
            this.f41289a = interfaceC11141h;
        }

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional<T> mo43814a(AbstractC8403i0 abstractC8403i0) {
            return Optional.ofNullable(this.f41289a.mo43814a(abstractC8403i0));
        }
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: d */
    public InterfaceC11141h<AbstractC8403i0, ?> mo43813d(Type type, Annotation[] annotationArr, C11158y c11158y) {
        if (InterfaceC11141h.a.m43850b(type) != Optional.class) {
            return null;
        }
        return new a(c11158y.m43937i(InterfaceC11141h.a.m43849a(0, (ParameterizedType) type), annotationArr));
    }
}
