package p044c8;

import java.util.concurrent.Executor;
import p098e8.C4099d;
import p098e8.InterfaceC4097b;

/* JADX INFO: renamed from: c8.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1505k implements InterfaceC4097b<Executor> {

    /* JADX INFO: renamed from: c8.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C1505k f6384a = new C1505k();
    }

    /* JADX INFO: renamed from: a */
    public static C1505k m8211a() {
        return a.f6384a;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m8212b() {
        return (Executor) C4099d.m20465c(AbstractC1504j.m8210a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m8212b();
    }
}
