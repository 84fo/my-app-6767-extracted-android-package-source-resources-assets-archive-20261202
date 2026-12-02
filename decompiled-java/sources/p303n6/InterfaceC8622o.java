package p303n6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.InterfaceC4726g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m29992d2 = {"Ln6/o;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mimeType", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "e", "(Ljava/lang/String;Lew/g;)Z", "a", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8622o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f33029a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC8622o f33026b = new InterfaceC8622o() { // from class: n6.l
        @Override // p303n6.InterfaceC8622o
        /* JADX INFO: renamed from: e */
        public final boolean mo35530e(String str, InterfaceC4726g interfaceC4726g) {
            return InterfaceC8622o.m35533c(str, interfaceC4726g);
        }
    };

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC8622o f33027c = new InterfaceC8622o() { // from class: n6.m
        @Override // p303n6.InterfaceC8622o
        /* JADX INFO: renamed from: e */
        public final boolean mo35530e(String str, InterfaceC4726g interfaceC4726g) {
            return InterfaceC8622o.m35532b(str, interfaceC4726g);
        }
    };

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final InterfaceC8622o f33028d = new InterfaceC8622o() { // from class: n6.n
        @Override // p303n6.InterfaceC8622o
        /* JADX INFO: renamed from: e */
        public final boolean mo35530e(String str, InterfaceC4726g interfaceC4726g) {
            return InterfaceC8622o.m35531a(str, interfaceC4726g);
        }
    };

    /* JADX INFO: renamed from: n6.o$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\u0001¨\u0006\t"}, m29992d2 = {"Ln6/o$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ln6/o;", "IGNORE", "Ln6/o;", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f33029a = new Companion();
    }

    /* JADX INFO: renamed from: a */
    static boolean m35531a(String str, InterfaceC4726g interfaceC4726g) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    static boolean m35532b(String str, InterfaceC4726g interfaceC4726g) {
        if (str != null) {
            return Intrinsics.m30301c(str, "image/jpeg") || Intrinsics.m30301c(str, "image/webp") || Intrinsics.m30301c(str, "image/heic") || Intrinsics.m30301c(str, "image/heif");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static boolean m35533c(String str, InterfaceC4726g interfaceC4726g) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    boolean mo35530e(@Nullable String mimeType, @NotNull InterfaceC4726g source);
}
