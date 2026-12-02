package p543wt;

import tt.InterfaceC11562a;

/* JADX INFO: renamed from: wt.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C12698e<T> implements InterfaceC12697d<T>, InterfaceC11562a<T> {

    /* JADX INFO: renamed from: b */
    public static final C12698e<Object> f46247b = new C12698e<>(null);

    /* JADX INFO: renamed from: a */
    public final T f46248a;

    public C12698e(T t8) {
        this.f46248a = t8;
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC12697d<T> m48403a(T t8) {
        return new C12698e(C12701h.m48413c(t8, "instance cannot be null"));
    }

    @Override // yt.InterfaceC13406a
    public T get() {
        return this.f46248a;
    }
}
