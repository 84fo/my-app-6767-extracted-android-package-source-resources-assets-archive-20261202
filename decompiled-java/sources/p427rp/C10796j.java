package p427rp;

import com.withpersona.sdk2.inquiry.FallbackMode;
import hn.C6249w;
import np.EnumC8942h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: rp.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C10796j implements InterfaceC12697d<C10795i> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<FallbackMode> f39942a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC10787a> f39943b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<EnumC8942h> f39944c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6249w> f39945d;

    public C10796j(InterfaceC12702i<FallbackMode> interfaceC12702i, InterfaceC12702i<InterfaceC10787a> interfaceC12702i2, InterfaceC12702i<EnumC8942h> interfaceC12702i3, InterfaceC12702i<C6249w> interfaceC12702i4) {
        this.f39942a = interfaceC12702i;
        this.f39943b = interfaceC12702i2;
        this.f39944c = interfaceC12702i3;
        this.f39945d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C10796j m42458a(InterfaceC12702i<FallbackMode> interfaceC12702i, InterfaceC12702i<InterfaceC10787a> interfaceC12702i2, InterfaceC12702i<EnumC8942h> interfaceC12702i3, InterfaceC12702i<C6249w> interfaceC12702i4) {
        return new C10796j(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C10795i m42459c(FallbackMode fallbackMode, InterfaceC10787a interfaceC10787a, EnumC8942h enumC8942h, C6249w c6249w) {
        return new C10795i(fallbackMode, interfaceC10787a, enumC8942h, c6249w);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C10795i get() {
        return m42459c(this.f39942a.get(), this.f39943b.get(), this.f39944c.get(), this.f39945d.get());
    }
}
