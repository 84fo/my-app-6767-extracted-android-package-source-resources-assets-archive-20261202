package p290m8;

import p098e8.C4099d;
import p098e8.InterfaceC4097b;

/* JADX INFO: renamed from: m8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7902d implements InterfaceC4097b<InterfaceC7899a> {

    /* JADX INFO: renamed from: m8.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C7902d f29885a = new C7902d();
    }

    /* JADX INFO: renamed from: a */
    public static C7902d m32410a() {
        return a.f29885a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC7899a m32411c() {
        return (InterfaceC7899a) C4099d.m20465c(AbstractC7900b.m32405b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC7899a get() {
        return m32411c();
    }
}
