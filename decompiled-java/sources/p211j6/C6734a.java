package p211j6;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.InterfaceC5687p;
import p150g6.InterfaceC5692q1;
import p150g6.InterfaceC5712y;
import p150g6.SystemIdInfo;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lg6/y;", "workNameDao", "Lg6/q1;", "workTagDao", "Lg6/p;", "systemIdInfoDao", BuildConfig.FLAVOR, "Lg6/j0;", "workSpecs", BuildConfig.FLAVOR, "d", "(Lg6/y;Lg6/q1;Lg6/p;Ljava/util/List;)Ljava/lang/String;", "workSpec", "name", BuildConfig.FLAVOR, "systemId", "tags", "c", "(Lg6/j0;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6734a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f26036a;

    static {
        String strM50185i = AbstractC13134w.m50185i("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f26036a = strM50185i;
    }

    /* JADX INFO: renamed from: c */
    public static final String m28600c(C5670j0 c5670j0, String str, Integer num, String str2) {
        return '\n' + c5670j0.id + "\t " + c5670j0.workerClassName + "\t " + num + "\t " + c5670j0.state.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: renamed from: d */
    public static final String m28601d(InterfaceC5712y interfaceC5712y, InterfaceC5692q1 interfaceC5692q1, InterfaceC5687p interfaceC5687p, List<C5670j0> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        for (C5670j0 c5670j0 : list) {
            SystemIdInfo systemIdInfoM25693a = interfaceC5687p.m25693a(C5686o1.m25692a(c5670j0));
            sb2.append(m28600c(c5670j0, CollectionsKt.m30042m0(interfaceC5712y.mo25538b(c5670j0.id), ",", null, null, 0, null, null, 62, null), systemIdInfoM25693a != null ? Integer.valueOf(systemIdInfoM25693a.systemId) : null, CollectionsKt.m30042m0(interfaceC5692q1.mo25700a(c5670j0.id), ",", null, null, 0, null, null, 62, null)));
        }
        return sb2.toString();
    }
}
