package no;

import android.content.Context;
import er.C4468c;
import p143g.AbstractC5477d;
import p143g.C5483j;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: no.b3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8827b3 implements InterfaceC12697d<C8923y2.b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<String[]>> f33616a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<AbstractC5477d<C5483j>> f33617b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<Context> f33618c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C4468c> f33619d;

    public C8827b3(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<AbstractC5477d<C5483j>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3, InterfaceC12702i<C4468c> interfaceC12702i4) {
        this.f33616a = interfaceC12702i;
        this.f33617b = interfaceC12702i2;
        this.f33618c = interfaceC12702i3;
        this.f33619d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C8827b3 m36218a(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<AbstractC5477d<C5483j>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3, InterfaceC12702i<C4468c> interfaceC12702i4) {
        return new C8827b3(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C8923y2.b m36219c(AbstractC5477d<String[]> abstractC5477d, AbstractC5477d<C5483j> abstractC5477d2, Context context, C4468c c4468c) {
        return new C8923y2.b(abstractC5477d, abstractC5477d2, context, c4468c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8923y2.b get() {
        return m36219c(this.f33616a.get(), this.f33617b.get(), this.f33618c.get(), this.f33619d.get());
    }
}
