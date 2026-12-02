package aq;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: aq.a0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096A¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Laq/a0;", "Ldv/g0;", BuildConfig.FLAVOR, "<init>", "()V", InquiryField.BooleanField.TYPE, "b", "(Z)Z", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0891a0 implements InterfaceC3919g0<Boolean> {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC3909b0<Boolean> f4209c = C3923i0.m19973b(0, 1, EnumC3461a.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3909b0<Boolean> f4210a = f4209c;

    /* JADX INFO: renamed from: b */
    public final boolean m5362b(boolean z10) {
        return f4209c.mo19922a(Boolean.valueOf(z10));
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super Boolean> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.f4210a.collect(interfaceC3922i, interfaceC4681b);
    }
}
