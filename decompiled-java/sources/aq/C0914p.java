package aq;

import android.net.Uri;
import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C0914p implements InterfaceC12697d<AbstractC5477d<Uri>> {

    /* JADX INFO: renamed from: a */
    public final C0906i f4235a;

    public C0914p(C0906i c0906i) {
        this.f4235a = c0906i;
    }

    /* JADX INFO: renamed from: a */
    public static C0914p m5408a(C0906i c0906i) {
        return new C0914p(c0906i);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<Uri> m5409c(C0906i c0906i) {
        return (AbstractC5477d) C12701h.m48415e(c0906i.m5391c());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<Uri> get() {
        return m5409c(this.f4235a);
    }
}
