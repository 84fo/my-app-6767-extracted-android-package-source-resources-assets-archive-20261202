package np;

import com.withpersona.sdk2.inquiry.internal.C3278u;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import hr.InquirySessionConfig;
import org.jetbrains.annotations.Nullable;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.p0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8959p0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34187a;

    public C8959p0(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34187a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8959p0 m36689a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8959p0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3278u m36690c(String str, @Nullable String str2, String str3, String str4, InquirySessionConfig inquirySessionConfig, C3266e c3266e) {
        return new C3278u(str, str2, str3, str4, inquirySessionConfig, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3278u m36691b(String str, @Nullable String str2, String str3, String str4, InquirySessionConfig inquirySessionConfig) {
        return m36690c(str, str2, str3, str4, inquirySessionConfig, this.f34187a.get());
    }
}
