package p241k8;

import p098e8.C4099d;
import p098e8.InterfaceC4097b;

/* JADX INFO: renamed from: k8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7007j implements InterfaceC4097b<AbstractC6997e> {

    /* JADX INFO: renamed from: k8.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C7007j f27643a = new C7007j();
    }

    /* JADX INFO: renamed from: a */
    public static C7007j m29454a() {
        return a.f27643a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6997e m29455c() {
        return (AbstractC6997e) C4099d.m20465c(AbstractC6999f.m29442d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC6997e get() {
        return m29455c();
    }
}
