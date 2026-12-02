package p241k8;

import p098e8.C4099d;
import p098e8.InterfaceC4097b;

/* JADX INFO: renamed from: k8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7001g implements InterfaceC4097b<String> {

    /* JADX INFO: renamed from: k8.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C7001g f27637a = new C7001g();
    }

    /* JADX INFO: renamed from: a */
    public static C7001g m29443a() {
        return a.f27637a;
    }

    /* JADX INFO: renamed from: b */
    public static String m29444b() {
        return (String) C4099d.m20465c(AbstractC6999f.m29439a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m29444b();
    }
}
