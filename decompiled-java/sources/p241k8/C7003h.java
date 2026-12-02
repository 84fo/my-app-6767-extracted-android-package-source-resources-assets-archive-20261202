package p241k8;

import android.content.Context;
import p098e8.C4099d;
import p098e8.InterfaceC4097b;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: k8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7003h implements InterfaceC4097b<String> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f27638a;

    public C7003h(InterfaceC13406a<Context> interfaceC13406a) {
        this.f27638a = interfaceC13406a;
    }

    /* JADX INFO: renamed from: a */
    public static C7003h m29447a(InterfaceC13406a<Context> interfaceC13406a) {
        return new C7003h(interfaceC13406a);
    }

    /* JADX INFO: renamed from: c */
    public static String m29448c(Context context) {
        return (String) C4099d.m20465c(AbstractC6999f.m29440b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m29448c(this.f27638a.get());
    }
}
