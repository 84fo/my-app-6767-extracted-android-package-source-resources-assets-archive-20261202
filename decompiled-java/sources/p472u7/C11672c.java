package p472u7;

import p212j7.AbstractC6735a;

/* JADX INFO: renamed from: u7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11672c<T> {

    /* JADX INFO: renamed from: a */
    public final C11671b<T> f42798a;

    /* JADX INFO: renamed from: b */
    public AbstractC6735a<?, ?> f42799b;

    /* JADX INFO: renamed from: c */
    public T f42800c;

    public C11672c() {
        this.f42798a = new C11671b<>();
        this.f42800c = null;
    }

    /* JADX INFO: renamed from: a */
    public T mo9159a(C11671b<T> c11671b) {
        return this.f42800c;
    }

    /* JADX INFO: renamed from: b */
    public final T m45248b(float f10, float f11, T t8, T t10, float f12, float f13, float f14) {
        return mo9159a(this.f42798a.m45247h(f10, f11, t8, t10, f12, f13, f14));
    }

    /* JADX INFO: renamed from: c */
    public final void m45249c(AbstractC6735a<?, ?> abstractC6735a) {
        this.f42799b = abstractC6735a;
    }

    public C11672c(T t8) {
        this.f42798a = new C11671b<>();
        this.f42800c = t8;
    }
}
