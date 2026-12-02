package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.FieldMapping;
import hr.InquirySessionConfig;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C3283z implements C3281x.a {

    /* JADX INFO: renamed from: a */
    public final C3282y f14319a;

    public C3283z(C3282y c3282y) {
        this.f14319a = c3282y;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3281x.a> m17552b(C3282y c3282y) {
        return C12698e.m48403a(new C3283z(c3282y));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3281x.a
    /* JADX INFO: renamed from: a */
    public C3281x mo17538a(String str, @Nullable String str2, String str3, @Nullable String str4, List<FieldMapping> list, InquirySessionConfig inquirySessionConfig, C3281x.TransitionData transitionData) {
        return this.f14319a.m17551b(str, str2, str3, str4, list, inquirySessionConfig, transitionData);
    }
}
