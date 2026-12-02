package p303n6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.InterfaceC4726g;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: n6.t */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lew/b0;", "file", "Lew/k;", "fileSystem", BuildConfig.FLAVOR, "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Ln6/s$a;", "metadata", "Ln6/s;", "b", "(Lew/b0;Lew/k;Ljava/lang/String;Ljava/lang/AutoCloseable;Ln6/s$a;)Ln6/s;", "Lew/g;", Payload.SOURCE, "a", "(Lew/g;Lew/k;Ln6/s$a;)Ln6/s;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8627t {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8626s m35546a(@NotNull InterfaceC4726g interfaceC4726g, @NotNull AbstractC4734k abstractC4734k, @Nullable InterfaceC8626s.a aVar) {
        return new C8629v(interfaceC4726g, abstractC4734k, aVar);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC8626s m35547b(@NotNull C4717b0 c4717b0, @NotNull AbstractC4734k abstractC4734k, @Nullable String str, @Nullable AutoCloseable autoCloseable, @Nullable InterfaceC8626s.a aVar) {
        return new C8625r(c4717b0, abstractC4734k, str, autoCloseable, aVar);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC8626s m35548c(InterfaceC4726g interfaceC4726g, AbstractC4734k abstractC4734k, InterfaceC8626s.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return m35546a(interfaceC4726g, abstractC4734k, aVar);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC8626s m35549d(C4717b0 c4717b0, AbstractC4734k abstractC4734k, String str, AutoCloseable autoCloseable, InterfaceC8626s.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            autoCloseable = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        return m35547b(c4717b0, abstractC4734k, str, autoCloseable, aVar);
    }
}
