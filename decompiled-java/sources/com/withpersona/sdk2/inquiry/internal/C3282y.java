package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import com.withpersona.sdk2.inquiry.FieldMapping;
import hr.InquirySessionConfig;
import java.util.List;
import np.C8961q0;
import org.jetbrains.annotations.Nullable;
import p485up.InterfaceC11868w;
import p543wt.InterfaceC12702i;
import so.InterfaceC11070a;
import to.C11430e;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C3282y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC11868w> f14314a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC11070a> f14315b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C8961q0> f14316c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C11430e> f14317d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<Context> f14318e;

    public C3282y(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<InterfaceC11070a> interfaceC12702i2, InterfaceC12702i<C8961q0> interfaceC12702i3, InterfaceC12702i<C11430e> interfaceC12702i4, InterfaceC12702i<Context> interfaceC12702i5) {
        this.f14314a = interfaceC12702i;
        this.f14315b = interfaceC12702i2;
        this.f14316c = interfaceC12702i3;
        this.f14317d = interfaceC12702i4;
        this.f14318e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C3282y m17549a(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<InterfaceC11070a> interfaceC12702i2, InterfaceC12702i<C8961q0> interfaceC12702i3, InterfaceC12702i<C11430e> interfaceC12702i4, InterfaceC12702i<Context> interfaceC12702i5) {
        return new C3282y(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C3281x m17550c(String str, @Nullable String str2, String str3, @Nullable String str4, List<FieldMapping> list, InquirySessionConfig inquirySessionConfig, C3281x.TransitionData transitionData, InterfaceC11868w interfaceC11868w, InterfaceC11070a interfaceC11070a, C8961q0 c8961q0, C11430e c11430e, Context context) {
        return new C3281x(str, str2, str3, str4, list, inquirySessionConfig, transitionData, interfaceC11868w, interfaceC11070a, c8961q0, c11430e, context);
    }

    /* JADX INFO: renamed from: b */
    public C3281x m17551b(String str, @Nullable String str2, String str3, @Nullable String str4, List<FieldMapping> list, InquirySessionConfig inquirySessionConfig, C3281x.TransitionData transitionData) {
        return m17550c(str, str2, str3, str4, list, inquirySessionConfig, transitionData, this.f14314a.get(), this.f14315b.get(), this.f14316c.get(), this.f14317d.get(), this.f14318e.get());
    }
}
