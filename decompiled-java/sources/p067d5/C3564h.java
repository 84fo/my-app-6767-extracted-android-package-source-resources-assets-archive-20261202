package p067d5;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b5.AbstractC1115b;
import p582y4.AbstractC13084u;
import p582y4.C13056c;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d5.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Ly4/c;", BuildConfig.FLAVOR, "fromVersion", "toVersion", BuildConfig.FLAVOR, "d", "(Ly4/c;II)Z", "Ly4/u$e;", "startVersion", "endVersion", "a", "(Ly4/u$e;II)Z", "start", "end", BuildConfig.FLAVOR, "Lb5/b;", "b", "(Ly4/u$e;II)Ljava/util/List;", BuildConfig.FLAVOR, "result", "upgrade", "c", "(Ly4/u$e;Ljava/util/List;ZII)Ljava/util/List;", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3564h {
    /* JADX INFO: renamed from: a */
    public static final boolean m19016a(@NotNull AbstractC13084u.e eVar, int i10, int i11) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Map<Integer, Map<Integer, AbstractC1115b>> mapM50044e = eVar.m50044e();
        if (!mapM50044e.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        Map<Integer, AbstractC1115b> mapM30117j = mapM50044e.get(Integer.valueOf(i10));
        if (mapM30117j == null) {
            mapM30117j = C7211k0.m30117j();
        }
        return mapM30117j.containsKey(Integer.valueOf(i11));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final List<AbstractC1115b> m19017b(@NotNull AbstractC13084u.e eVar, int i10, int i11) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (i10 == i11) {
            return C7220p.m30215k();
        }
        return m19018c(eVar, new ArrayList(), i11 > i10, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final List<AbstractC1115b> m19018c(AbstractC13084u.e eVar, List<AbstractC1115b> list, boolean z10, int i10, int i11) {
        int iIntValue;
        boolean z11;
        while (true) {
            if (z10) {
                if (i10 >= i11) {
                    return list;
                }
            } else if (i10 <= i11) {
                return list;
            }
            Pair<Map<Integer, AbstractC1115b>, Iterable<Integer>> pairM50045f = z10 ? eVar.m50045f(i10) : eVar.m50046g(i10);
            if (pairM50045f == null) {
                return null;
            }
            Map<Integer, AbstractC1115b> mapM29998a = pairM50045f.m29998a();
            Iterator<Integer> it = pairM50045f.m29999b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = i10;
                    z11 = false;
                    break;
                }
                iIntValue = it.next().intValue();
                if (!z10) {
                    if (i11 <= iIntValue && iIntValue < i10) {
                        AbstractC1115b abstractC1115b = mapM29998a.get(Integer.valueOf(iIntValue));
                        Intrinsics.checkNotNull(abstractC1115b);
                        list.add(abstractC1115b);
                        z11 = true;
                        break;
                    }
                } else if (i10 + 1 <= iIntValue && iIntValue <= i11) {
                    AbstractC1115b abstractC1115b2 = mapM29998a.get(Integer.valueOf(iIntValue));
                    Intrinsics.checkNotNull(abstractC1115b2);
                    list.add(abstractC1115b2);
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                return null;
            }
            i10 = iIntValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19019d(@NotNull C13056c c13056c, int i10, int i11) {
        Intrinsics.checkNotNullParameter(c13056c, "<this>");
        if (i10 > i11 && c13056c.allowDestructiveMigrationOnDowngrade) {
            return false;
        }
        Set<Integer> setM49904c = c13056c.m49904c();
        return c13056c.requireMigration && (setM49904c == null || !setM49904c.contains(Integer.valueOf(i10)));
    }
}
