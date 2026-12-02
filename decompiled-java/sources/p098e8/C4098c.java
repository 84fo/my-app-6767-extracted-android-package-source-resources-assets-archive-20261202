package p098e8;

/* JADX INFO: renamed from: e8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4098c<T> implements InterfaceC4097b<T> {

    /* JADX INFO: renamed from: b */
    public static final C4098c<Object> f17102b = new C4098c<>(null);

    /* JADX INFO: renamed from: a */
    public final T f17103a;

    public C4098c(T t8) {
        this.f17103a = t8;
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC4097b<T> m20462a(T t8) {
        return new C4098c(C4099d.m20465c(t8, "instance cannot be null"));
    }

    @Override // yt.InterfaceC13406a
    public T get() {
        return this.f17103a;
    }
}
