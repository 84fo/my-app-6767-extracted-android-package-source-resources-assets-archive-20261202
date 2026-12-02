package p192i8;

import p098e8.C4099d;
import p098e8.InterfaceC4097b;
import p213j8.AbstractC6757f;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: i8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6455g implements InterfaceC4097b<AbstractC6757f> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<InterfaceC7899a> f25045a;

    public C6455g(InterfaceC13406a<InterfaceC7899a> interfaceC13406a) {
        this.f25045a = interfaceC13406a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6757f m27602a(InterfaceC7899a interfaceC7899a) {
        return (AbstractC6757f) C4099d.m20465c(AbstractC6454f.m27601a(interfaceC7899a), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b */
    public static C6455g m27603b(InterfaceC13406a<InterfaceC7899a> interfaceC13406a) {
        return new C6455g(interfaceC13406a);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC6757f get() {
        return m27602a(this.f25045a.get());
    }
}
