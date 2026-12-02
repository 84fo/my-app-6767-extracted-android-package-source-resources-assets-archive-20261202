package p445sw;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: sw.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11134b0 implements InterfaceC11132a0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC11132a0 f41215a = new C11134b0();

    /* JADX INFO: renamed from: a */
    public static Annotation[] m43821a(Annotation[] annotationArr) {
        if (C11136c0.m43835l(annotationArr, InterfaceC11132a0.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f41215a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return InterfaceC11132a0.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof InterfaceC11132a0;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + InterfaceC11132a0.class.getName() + "()";
    }
}
