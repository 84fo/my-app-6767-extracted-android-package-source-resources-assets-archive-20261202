package p201ip;

import android.content.Context;
import ir.C6664b;
import p483un.C11801c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: ip.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C6635k implements InterfaceC12697d<C6634j> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f25477a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11008a0.a> f25478b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11801c.a> f25479c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6664b> f25480d;

    public C6635k(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4) {
        this.f25477a = interfaceC12702i;
        this.f25478b = interfaceC12702i2;
        this.f25479c = interfaceC12702i3;
        this.f25480d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C6635k m28056a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4) {
        return new C6635k(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C6634j m28057c(Context context, C11008a0.a aVar, C11801c.a aVar2, C6664b c6664b) {
        return new C6634j(context, aVar, aVar2, c6664b);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6634j get() {
        return m28057c(this.f25477a.get(), this.f25478b.get(), this.f25479c.get(), this.f25480d.get());
    }
}
