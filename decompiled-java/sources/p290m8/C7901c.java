package p290m8;

import p098e8.C4099d;
import p098e8.InterfaceC4097b;

/* JADX INFO: renamed from: m8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7901c implements InterfaceC4097b<InterfaceC7899a> {

    /* JADX INFO: renamed from: m8.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C7901c f29884a = new C7901c();
    }

    /* JADX INFO: renamed from: a */
    public static C7901c m32406a() {
        return a.f29884a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7899a m32407b() {
        return (InterfaceC7899a) C4099d.m20465c(AbstractC7900b.m32404a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC7899a get() {
        return m32407b();
    }
}
