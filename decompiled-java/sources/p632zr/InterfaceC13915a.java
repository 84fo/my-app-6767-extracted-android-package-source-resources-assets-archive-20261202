package p632zr;

import android.graphics.Typeface;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014R,\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0\u00150\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, m29992d2 = {"Lzr/a;", BuildConfig.FLAVOR, "Landroid/os/Bundle;", "outState", BuildConfig.FLAVOR, "e", "(Landroid/os/Bundle;)V", "inState", "b", BuildConfig.FLAVOR, "fontUrl", "Lkotlin/Function1;", "Landroid/graphics/Typeface;", "onSuccess", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "Lzr/g;", "remoteFonts", "c", "(Ljava/util/List;)V", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;", "d", "()Ljava/util/Map;", "fontDownloaderMapping", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC13915a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f50503a;

    /* JADX INFO: renamed from: zr.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lzr/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lzr/a;", "instance", BuildConfig.FLAVOR, "b", "(Lzr/a;)V", "Lzr/a;", "_instance", "a", "()Lzr/a;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f50503a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public static InterfaceC13915a _instance;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13915a m52627a() {
            InterfaceC13915a interfaceC13915a = _instance;
            Intrinsics.checkNotNull(interfaceC13915a);
            return interfaceC13915a;
        }

        /* JADX INFO: renamed from: b */
        public final void m52628b(@NotNull InterfaceC13915a instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            _instance = instance;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo52622a(@NotNull String fontUrl, @NotNull Function1<? super Typeface, Unit> onSuccess);

    /* JADX INFO: renamed from: b */
    void mo52623b(@Nullable Bundle inState);

    /* JADX INFO: renamed from: c */
    void mo52624c(@Nullable List<C13921g> remoteFonts);

    @NotNull
    /* JADX INFO: renamed from: d */
    Map<String, Map<StyleElements.FontWeight, String>> mo52625d();

    /* JADX INFO: renamed from: e */
    void mo52626e(@NotNull Bundle outState);
}
