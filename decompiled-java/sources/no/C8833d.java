package no;

import android.content.Context;
import android.net.Uri;
import er.C4468c;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: no.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8833d implements InterfaceC12697d<C8828c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<Uri>> f33665a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f33666b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C4468c> f33667c;

    public C8833d(InterfaceC12702i<AbstractC5477d<Uri>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        this.f33665a = interfaceC12702i;
        this.f33666b = interfaceC12702i2;
        this.f33667c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C8833d m36224a(InterfaceC12702i<AbstractC5477d<Uri>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        return new C8833d(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C8828c m36225c(AbstractC5477d<Uri> abstractC5477d, Context context, C4468c c4468c) {
        return new C8828c(abstractC5477d, context, c4468c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8828c get() {
        return m36225c(this.f33665a.get(), this.f33666b.get(), this.f33667c.get());
    }
}
