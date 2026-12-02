package p428rq;

import androidx.p637lifecycle.C0703l0;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.InterfaceC1021p0;
import p396qq.InterfaceC10352a;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: rq.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C10800c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C0703l0> f39994a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC10352a> f39995b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC1021p0> f39996c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<AbstractC1003l0> f39997d;

    public C10800c(InterfaceC12702i<C0703l0> interfaceC12702i, InterfaceC12702i<InterfaceC10352a> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3, InterfaceC12702i<AbstractC1003l0> interfaceC12702i4) {
        this.f39994a = interfaceC12702i;
        this.f39995b = interfaceC12702i2;
        this.f39996c = interfaceC12702i3;
        this.f39997d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C10800c m42487a(InterfaceC12702i<C0703l0> interfaceC12702i, InterfaceC12702i<InterfaceC10352a> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3, InterfaceC12702i<AbstractC1003l0> interfaceC12702i4) {
        return new C10800c(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C10799b m42488c(C0703l0 c0703l0, InterfaceC10352a interfaceC10352a, InterfaceC1021p0 interfaceC1021p0, AbstractC1003l0 abstractC1003l0, String str, String str2, String str3, @Nullable List<PoseInfo> list, @Nullable Long l10) {
        return new C10799b(c0703l0, interfaceC10352a, interfaceC1021p0, abstractC1003l0, str, str2, str3, list, l10);
    }

    /* JADX INFO: renamed from: b */
    public C10799b m42489b(String str, String str2, String str3, @Nullable List<PoseInfo> list, @Nullable Long l10) {
        return m42488c(this.f39994a.get(), this.f39995b.get(), this.f39996c.get(), this.f39997d.get(), str, str2, str3, list, l10);
    }
}
