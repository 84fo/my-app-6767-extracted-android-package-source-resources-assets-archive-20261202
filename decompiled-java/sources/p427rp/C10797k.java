package p427rp;

import androidx.p637lifecycle.C0703l0;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.C3246i;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import java.util.List;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: rp.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C10797k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C0703l0> f39946a;

    public C10797k(InterfaceC12702i<C0703l0> interfaceC12702i) {
        this.f39946a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C10797k m42461a(InterfaceC12702i<C0703l0> interfaceC12702i) {
        return new C10797k(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3246i m42462c(List<? extends NextStep> list, String str, C0703l0 c0703l0) {
        return new C3246i(list, str, c0703l0);
    }

    /* JADX INFO: renamed from: b */
    public C3246i m42463b(List<? extends NextStep> list, String str) {
        return m42462c(list, str, this.f39946a.get());
    }
}
