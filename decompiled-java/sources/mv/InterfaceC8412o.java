package mv;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Lmv/o;", BuildConfig.FLAVOR, "Lmv/z;", "url", BuildConfig.FLAVOR, "Lmv/n;", "cookies", BuildConfig.FLAVOR, "a", "(Lmv/z;Ljava/util/List;)V", "b", "(Lmv/z;)Ljava/util/List;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8412o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f32160a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC8412o f32159b = new Companion.C14170a();

    /* JADX INFO: renamed from: mv.o$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, m29992d2 = {"Lmv/o$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/o;", "NO_COOKIES", "Lmv/o;", "a", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f32160a = new Companion();

        /* JADX INFO: renamed from: mv.o$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lmv/o$a$a;", "Lmv/o;", "<init>", "()V", "Lmv/z;", "url", BuildConfig.FLAVOR, "Lmv/n;", "cookies", BuildConfig.FLAVOR, "a", "(Lmv/z;Ljava/util/List;)V", "b", "(Lmv/z;)Ljava/util/List;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14170a implements InterfaceC8412o {
            @Override // mv.InterfaceC8412o
            /* JADX INFO: renamed from: a */
            public void mo19807a(@NotNull C8423z url, @NotNull List<C8411n> cookies) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(cookies, "cookies");
            }

            @Override // mv.InterfaceC8412o
            @NotNull
            /* JADX INFO: renamed from: b */
            public List<C8411n> mo19808b(@NotNull C8423z url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return C7220p.m30215k();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo19807a(@NotNull C8423z url, @NotNull List<C8411n> cookies);

    @NotNull
    /* JADX INFO: renamed from: b */
    List<C8411n> mo19808b(@NotNull C8423z url);
}
