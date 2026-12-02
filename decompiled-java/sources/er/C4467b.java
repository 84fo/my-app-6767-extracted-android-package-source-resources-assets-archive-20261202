package er;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: er.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C4467b implements InterfaceC12697d<C4468c> {

    /* JADX INFO: renamed from: a */
    public final C4466a f18165a;

    public C4467b(C4466a c4466a) {
        this.f18165a = c4466a;
    }

    /* JADX INFO: renamed from: a */
    public static C4467b m21642a(C4466a c4466a) {
        return new C4467b(c4466a);
    }

    /* JADX INFO: renamed from: c */
    public static C4468c m21643c(C4466a c4466a) {
        return (C4468c) C12701h.m48415e(c4466a.getSdkFilesManager());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4468c get() {
        return m21643c(this.f18165a);
    }
}
