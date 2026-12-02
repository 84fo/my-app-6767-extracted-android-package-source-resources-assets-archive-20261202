package p067d5;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d5.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lg5/d;", "stmt", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "b", "(Lg5/d;Ljava/lang/String;)I", "a", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/util/SQLiteStatementUtil")
public final /* synthetic */ class C3567k {
    /* JADX INFO: renamed from: a */
    public static final int m19025a(@NotNull InterfaceC5641d interfaceC5641d, @NotNull String name) {
        Intrinsics.checkNotNullParameter(interfaceC5641d, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (interfaceC5641d instanceof C3563g) {
            return ((C3563g) interfaceC5641d).getColumnIndex(name);
        }
        int columnCount = interfaceC5641d.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (Intrinsics.m30301c(name, interfaceC5641d.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m19026b(@NotNull InterfaceC5641d stmt, @NotNull String name) {
        Intrinsics.checkNotNullParameter(stmt, "stmt");
        Intrinsics.checkNotNullParameter(name, "name");
        int iM19022a = C3566j.m19022a(stmt, name);
        if (iM19022a >= 0) {
            return iM19022a;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(stmt.getColumnName(i10));
        }
        throw new IllegalArgumentException("Column '" + name + "' does not exist. Available columns: [" + CollectionsKt.m30042m0(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }
}
