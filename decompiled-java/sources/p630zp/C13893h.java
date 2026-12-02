package p630zp;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: zp.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C13893h implements InterfaceC12697d<AbstractC5477d<JpMyNumberNfcReaderConfig>> {

    /* JADX INFO: renamed from: a */
    public final C13890e f50418a;

    public C13893h(C13890e c13890e) {
        this.f50418a = c13890e;
    }

    /* JADX INFO: renamed from: a */
    public static C13893h m52520a(C13890e c13890e) {
        return new C13893h(c13890e);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<JpMyNumberNfcReaderConfig> m52521c(C13890e c13890e) {
        return (AbstractC5477d) C12701h.m48415e(c13890e.m52516a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<JpMyNumberNfcReaderConfig> get() {
        return m52521c(this.f50418a);
    }
}
