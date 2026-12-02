package lu;

import java.io.File;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.p252io.FileWalkDirection;

/* JADX INFO: renamed from: lu.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Ljava/io/File;", "Lkotlin/io/FileWalkDirection;", "direction", "Llu/g;", "m", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)Llu/g;", "n", "(Ljava/io/File;)Llu/g;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/io/FilesKt")
public class C7720j extends C7719i {
    @NotNull
    /* JADX INFO: renamed from: m */
    public static final C7717g m31875m(@NotNull File file, @NotNull FileWalkDirection direction) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new C7717g(file, direction);
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final C7717g m31876n(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return m31875m(file, FileWalkDirection.BOTTOM_UP);
    }
}
