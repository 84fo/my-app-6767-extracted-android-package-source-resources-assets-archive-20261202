package np;

import com.withpersona.sdk2.inquiry.internal.C3255n;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import gr.C5995b;
import hr.InquirySessionConfig;
import mo.InterfaceC8127a;
import org.jetbrains.annotations.Nullable;
import p253kq.C7334c;
import p427rp.C10795i;
import p485up.InterfaceC11868w;
import p543wt.InterfaceC12702i;
import p632zr.InterfaceC13915a;

/* JADX INFO: renamed from: np.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8937e0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC11868w> f34074a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC8127a> f34075b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C7334c> f34076c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C10795i> f34077d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<InterfaceC13915a> f34078e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<C5995b> f34079f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C3266e> f34080g;

    public C8937e0(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<InterfaceC8127a> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3, InterfaceC12702i<C10795i> interfaceC12702i4, InterfaceC12702i<InterfaceC13915a> interfaceC12702i5, InterfaceC12702i<C5995b> interfaceC12702i6, InterfaceC12702i<C3266e> interfaceC12702i7) {
        this.f34074a = interfaceC12702i;
        this.f34075b = interfaceC12702i2;
        this.f34076c = interfaceC12702i3;
        this.f34077d = interfaceC12702i4;
        this.f34078e = interfaceC12702i5;
        this.f34079f = interfaceC12702i6;
        this.f34080g = interfaceC12702i7;
    }

    /* JADX INFO: renamed from: a */
    public static C8937e0 m36630a(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<InterfaceC8127a> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3, InterfaceC12702i<C10795i> interfaceC12702i4, InterfaceC12702i<InterfaceC13915a> interfaceC12702i5, InterfaceC12702i<C5995b> interfaceC12702i6, InterfaceC12702i<C3266e> interfaceC12702i7) {
        return new C8937e0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7);
    }

    /* JADX INFO: renamed from: c */
    public static C3255n m36631c(String str, @Nullable String str2, String str3, EnumC8933c0 enumC8933c0, InquirySessionConfig inquirySessionConfig, boolean z10, InterfaceC11868w interfaceC11868w, InterfaceC8127a interfaceC8127a, C7334c c7334c, C10795i c10795i, InterfaceC13915a interfaceC13915a, C5995b c5995b, C3266e c3266e) {
        return new C3255n(str, str2, str3, enumC8933c0, inquirySessionConfig, z10, interfaceC11868w, interfaceC8127a, c7334c, c10795i, interfaceC13915a, c5995b, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3255n m36632b(String str, @Nullable String str2, String str3, EnumC8933c0 enumC8933c0, InquirySessionConfig inquirySessionConfig, boolean z10) {
        return m36631c(str, str2, str3, enumC8933c0, inquirySessionConfig, z10, this.f34074a.get(), this.f34075b.get(), this.f34076c.get(), this.f34077d.get(), this.f34078e.get(), this.f34079f.get(), this.f34080g.get());
    }
}
