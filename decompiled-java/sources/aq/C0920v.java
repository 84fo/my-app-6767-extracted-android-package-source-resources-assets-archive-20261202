package aq;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 \b2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\nH\u0096A¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Laq/v;", "Ldv/g0;", BuildConfig.FLAVOR, "Landroid/net/Uri;", "<init>", "()V", "uri", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)Z", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0920v implements InterfaceC3919g0<List<? extends Uri>> {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC3909b0<List<Uri>> f4242c = C3923i0.m19973b(0, 1, EnumC3461a.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3909b0<List<Uri>> f4243a = f4242c;

    /* JADX INFO: renamed from: b */
    public final boolean m5419b(@NotNull List<Uri> uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return f4242c.mo19922a(uri);
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super List<? extends Uri>> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.f4243a.collect(interfaceC3922i, interfaceC4681b);
    }
}
