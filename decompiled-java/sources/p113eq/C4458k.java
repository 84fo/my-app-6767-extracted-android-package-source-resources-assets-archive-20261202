package p113eq;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: eq.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C4458k implements InterfaceC12697d<AbstractC5477d<PassportNfcReaderConfig>> {

    /* JADX INFO: renamed from: a */
    public final C4455h f18087a;

    public C4458k(C4455h c4455h) {
        this.f18087a = c4455h;
    }

    /* JADX INFO: renamed from: a */
    public static C4458k m21599a(C4455h c4455h) {
        return new C4458k(c4455h);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<PassportNfcReaderConfig> m21600c(C4455h c4455h) {
        return (AbstractC5477d) C12701h.m48415e(c4455h.m21595a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<PassportNfcReaderConfig> get() {
        return m21600c(this.f18087a);
    }
}
