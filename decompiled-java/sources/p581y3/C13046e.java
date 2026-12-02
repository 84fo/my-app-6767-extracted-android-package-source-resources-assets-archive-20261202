package p581y3;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.List;
import lu.C7721k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p468u3.C11612j;
import p468u3.C11619o;
import p468u3.InterfaceC11603e0;
import p468u3.InterfaceC11606g;
import p468u3.InterfaceC11610i;
import p496v3.C11974b;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y3.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JU\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Ly3/e;", BuildConfig.FLAVOR, "<init>", "()V", "Lv3/b;", "Ly3/f;", "corruptionHandler", BuildConfig.FLAVOR, "Lu3/g;", "migrations", "Lav/p0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Lu3/i;", "b", "(Lv3/b;Ljava/util/List;Lav/p0;Lkotlin/jvm/functions/Function0;)Lu3/i;", "Lu3/e0;", "storage", "a", "(Lu3/e0;Lv3/b;Ljava/util/List;Lav/p0;)Lu3/i;", "datastore-preferences-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13046e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13046e f47793a = new C13046e();

    /* JADX INFO: renamed from: y3.e$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {"Ljava/io/File;", "b", "()Ljava/io/File;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function0<File> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0<File> f47794i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends File> function0) {
            super(0);
            this.f47794i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File fileInvoke = this.f47794i.invoke();
            if (Intrinsics.m30301c(C7721k.m31878p(fileInvoke), "preferences_pb")) {
                File absoluteFile = fileInvoke.getAbsoluteFile();
                Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC11610i<AbstractC13047f> m49843a(@NotNull InterfaceC11603e0<AbstractC13047f> storage, @Nullable C11974b<AbstractC13047f> corruptionHandler, @NotNull List<? extends InterfaceC11606g<AbstractC13047f>> migrations, @NotNull InterfaceC1021p0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C13045d(C11612j.f42463a.m45047b(storage, corruptionHandler, migrations, scope));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC11610i<AbstractC13047f> m49844b(@Nullable C11974b<AbstractC13047f> corruptionHandler, @NotNull List<? extends InterfaceC11606g<AbstractC13047f>> migrations, @NotNull InterfaceC1021p0 scope, @NotNull Function0<? extends File> produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return new C13045d(m49843a(new C11619o(C13049h.f47798a, null, new a(produceFile), 2, null), corruptionHandler, migrations, scope));
    }
}
