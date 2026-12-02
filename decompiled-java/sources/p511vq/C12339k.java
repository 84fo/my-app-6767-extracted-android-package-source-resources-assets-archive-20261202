package p511vq;

import android.content.Context;
import ir.C6664b;
import p483un.C11801c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;
import to.C11430e;

/* JADX INFO: renamed from: vq.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C12339k implements InterfaceC12697d<C12338j> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f45432a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11008a0.a> f45433b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11801c.a> f45434c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6664b> f45435d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C11430e> f45436e;

    public C12339k(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<C11430e> interfaceC12702i5) {
        this.f45432a = interfaceC12702i;
        this.f45433b = interfaceC12702i2;
        this.f45434c = interfaceC12702i3;
        this.f45435d = interfaceC12702i4;
        this.f45436e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C12339k m47741a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<C11430e> interfaceC12702i5) {
        return new C12339k(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C12338j m47742c(Context context, C11008a0.a aVar, C11801c.a aVar2, C6664b c6664b, C11430e c11430e) {
        return new C12338j(context, aVar, aVar2, c6664b, c11430e);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12338j get() {
        return m47742c(this.f45432a.get(), this.f45433b.get(), this.f45434c.get(), this.f45435d.get(), this.f45436e.get());
    }
}
