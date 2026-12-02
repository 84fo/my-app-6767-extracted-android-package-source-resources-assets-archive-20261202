package np;

import com.withpersona.sdk2.inquiry.internal.C3234c;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import p485up.InquiryAttributes;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8934d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34072a;

    public C8934d(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34072a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8934d m36626a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8934d(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3234c m36627c(InquiryAttributes inquiryAttributes, C3266e c3266e) {
        return new C3234c(inquiryAttributes, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3234c m36628b(InquiryAttributes inquiryAttributes) {
        return m36627c(inquiryAttributes, this.f34072a.get());
    }
}
