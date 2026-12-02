package to;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import java.util.Set;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: to.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C11431f implements InterfaceC12697d<C11430e> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Set<InterfaceC11429d>> f42045a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f42046b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C0703l0> f42047c;

    public C11431f(InterfaceC12702i<Set<InterfaceC11429d>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C0703l0> interfaceC12702i3) {
        this.f42045a = interfaceC12702i;
        this.f42046b = interfaceC12702i2;
        this.f42047c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C11431f m44605a(InterfaceC12702i<Set<InterfaceC11429d>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C0703l0> interfaceC12702i3) {
        return new C11431f(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C11430e m44606c(Set<InterfaceC11429d> set, Context context, C0703l0 c0703l0) {
        return new C11430e(set, context, c0703l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11430e get() {
        return m44606c(this.f42045a.get(), this.f42046b.get(), this.f42047c.get());
    }
}
