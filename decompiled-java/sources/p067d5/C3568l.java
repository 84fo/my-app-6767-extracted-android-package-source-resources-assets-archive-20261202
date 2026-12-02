package p067d5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d5.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m29992d2 = {"Lg5/d;", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "a", "(Lg5/d;Ljava/lang/String;)I", "b", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/util/SQLiteStatementUtil")
public final /* synthetic */ class C3568l {
    /* JADX INFO: renamed from: a */
    public static final int m19027a(@NotNull InterfaceC5641d interfaceC5641d, @NotNull String name) {
        Intrinsics.checkNotNullParameter(interfaceC5641d, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int iM19023b = C3566j.m19023b(interfaceC5641d, name);
        if (iM19023b >= 0) {
            return iM19023b;
        }
        int iM19023b2 = C3566j.m19023b(interfaceC5641d, '`' + name + '`');
        return iM19023b2 >= 0 ? iM19023b2 : m19028b(interfaceC5641d, name);
    }

    /* JADX INFO: renamed from: b */
    public static final int m19028b(InterfaceC5641d interfaceC5641d, String str) {
        return -1;
    }
}
