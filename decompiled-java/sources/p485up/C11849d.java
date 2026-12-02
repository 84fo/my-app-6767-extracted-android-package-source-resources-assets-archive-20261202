package p485up;

import android.content.Context;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import mo.InterfaceC8127a;
import p253kq.C7334c;
import p427rp.C10795i;
import p443sp.C11071a;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C11849d implements InterfaceC12697d<C3266e> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f43455a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC11868w> f43456b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC11870y> f43457c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C10795i> f43458d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C7334c> f43459e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<InterfaceC8127a> f43460f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C11071a> f43461g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<Boolean> f43462h;

    public C11849d(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC11868w> interfaceC12702i2, InterfaceC12702i<InterfaceC11870y> interfaceC12702i3, InterfaceC12702i<C10795i> interfaceC12702i4, InterfaceC12702i<C7334c> interfaceC12702i5, InterfaceC12702i<InterfaceC8127a> interfaceC12702i6, InterfaceC12702i<C11071a> interfaceC12702i7, InterfaceC12702i<Boolean> interfaceC12702i8) {
        this.f43455a = interfaceC12702i;
        this.f43456b = interfaceC12702i2;
        this.f43457c = interfaceC12702i3;
        this.f43458d = interfaceC12702i4;
        this.f43459e = interfaceC12702i5;
        this.f43460f = interfaceC12702i6;
        this.f43461g = interfaceC12702i7;
        this.f43462h = interfaceC12702i8;
    }

    /* JADX INFO: renamed from: a */
    public static C11849d m45877a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC11868w> interfaceC12702i2, InterfaceC12702i<InterfaceC11870y> interfaceC12702i3, InterfaceC12702i<C10795i> interfaceC12702i4, InterfaceC12702i<C7334c> interfaceC12702i5, InterfaceC12702i<InterfaceC8127a> interfaceC12702i6, InterfaceC12702i<C11071a> interfaceC12702i7, InterfaceC12702i<Boolean> interfaceC12702i8) {
        return new C11849d(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8);
    }

    /* JADX INFO: renamed from: c */
    public static C3266e m45878c(Context context, InterfaceC11868w interfaceC11868w, InterfaceC11870y interfaceC11870y, C10795i c10795i, C7334c c7334c, InterfaceC8127a interfaceC8127a, C11071a c11071a, boolean z10) {
        return new C3266e(context, interfaceC11868w, interfaceC11870y, c10795i, c7334c, interfaceC8127a, c11071a, z10);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3266e get() {
        return m45878c(this.f43455a.get(), this.f43456b.get(), this.f43457c.get(), this.f43458d.get(), this.f43459e.get(), this.f43460f.get(), this.f43461g.get(), this.f43462h.get().booleanValue());
    }
}
