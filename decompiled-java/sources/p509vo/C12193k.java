package p509vo;

import android.content.Context;
import er.C4468c;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: vo.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C12193k implements InterfaceC12697d<C12188j> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<String[]>> f44702a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f44703b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C4468c> f44704c;

    public C12193k(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        this.f44702a = interfaceC12702i;
        this.f44703b = interfaceC12702i2;
        this.f44704c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C12193k m47320a(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        return new C12193k(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C12188j m47321c(AbstractC5477d<String[]> abstractC5477d, Context context, C4468c c4468c) {
        return new C12188j(abstractC5477d, context, c4468c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12188j get() {
        return m47321c(this.f44702a.get(), this.f44703b.get(), this.f44704c.get());
    }
}
